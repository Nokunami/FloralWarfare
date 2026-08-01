package nokunami.floral_warfare.common.entity.plants.basic.enforce;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractChomper;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;

public class Chomper extends AbstractChomper {

    public Chomper(EntityType<? extends AbstractChomper> type, Level level) { super(type, level); }

    @Override
    protected void chomperGoals() {
        super.chomperGoals();
//        goalSelector.addGoal(0, new ChompActionGoal<>(this));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isBaby()) return EntityDimensions.scalable(0.8F, 0.95F);
        return super.getDimensions(pose);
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
        tamedHealthStat(this, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 25);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .setWithConfig(plantPropertiesConfig().chomper)
//                .packet(PlantSunCost.chomper, PacketCooldown.chomper)
                ;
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
    public void performAction(double damage) {
        var living = getTarget();
        var eat = false;
        var chewTime = 200;
        var expdChewTime = 60;
        if (living != null) {
            if (MobUtil.isChompable(this, living, 1.6, 1.35)) {
                eat = true;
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
                setDefaultChewingTime(chewTime - (expdChewTime * ((float) getExp() / getMaxLevel())));
                setChewingTime(getDefaultChewingTime());
            } else {
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) damage);
            }
            gainExp(eat ? random.nextIntBetweenInclusive(1, 4) : random.nextIntBetweenInclusive(0, 2));
        }
        super.performAction(damage);
    }

//    @Override
//    public void chomp(Entity entity) {
//        if (entity instanceof LivingEntity living) {
//            if (MobUtil.isChompable(this, living, 1.6, 1.35)) {
//                heal(living.getMaxHealth() / 2);
//                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
//                if (!(living instanceof Player)) {
//                    living.die(level().damageSources().mobAttack(this));
//                    living.level().broadcastEntityEvent(living, (byte) 60);
//                    living.discard();
//                } else {
//                    living.die(level().damageSources().mobAttack(this));
//                    living.setHealth(0);
//                }
//                setDefaultChewingTime(200);
//                setChewingTime(getDefaultChewingTime());
//            } else {
//                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) getAttackDamage());
//            }
//        }
//    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(30, 10, 15)
//                .predicate(plant -> getTarget() != null && getTarget().isAlive() && canPerformActions() && getChompState() < 2)
                ;
    }
}