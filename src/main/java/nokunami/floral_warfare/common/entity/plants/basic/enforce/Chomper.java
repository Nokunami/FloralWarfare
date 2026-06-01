package nokunami.floral_warfare.common.entity.plants.basic.enforce;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.newChomperChompGoal;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractChomper;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.MobUtil.tamedStat;

public class Chomper extends AbstractChomper {

    public Chomper(EntityType<? extends AbstractChomper> type, Level level) { super(type, level); }

    @Override
    protected void chomperGoals() {
        super.chomperGoals();
        goalSelector.addGoal(0, new newChomperChompGoal<>(this));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 20)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 20, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 20, 25);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.chomper, PacketCooldown.chomper);
    }

    @Override
    public void animationTick() {
        super.animationTick();
        actionAnim1.animateWhen(canPerformActions() && getChompState() == 1 || getChompState() == 2, tickCount);
        actionAnim2.animateWhen(canPerformActions() && getChompState() == 0, tickCount);
        actionAnim3.animateWhen(canPerformActions() && getChompState() == 3, tickCount);
        actionAnim4.animateWhen(canPerformActions() && getChompState() == 4, tickCount);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 40 && !level().isClientSide() && !isRemoved()) {
            super.tickDeath();
        }
    }

    @Override public void playAttackSound() { playSound(FWSounds.CHOMPER_CHOMP.get()); }

    @Override public int getFinishedChewingTime() { return 30; }

    @Override
    public void chomp(Entity entity) {
        if (entity instanceof LivingEntity living) {
//            if (MobUtil.isChompable(living, 1.6, 2)) {
            if (MobUtil.isChompable(this, living, 1.6, 1.35)) {
                heal(living.getMaxHealth() / 2);
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
                if (!(living instanceof Player)) {
                    living.die(level().damageSources().mobAttack(this));
                    living.level().broadcastEntityEvent(living, (byte) 60);
                    living.discard();
                } else {
                    living.die(level().damageSources().mobAttack(this));
                    living.setHealth(0);
                }
                setDefaultChewingTime(200);
                setChewingTime(getDefaultChewingTime());
            } else {
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
            }
        }
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
                .action(30, 10, 15);
    }
}