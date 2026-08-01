package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ChompActionGoal;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractChomper;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;

public class Toadstool extends AbstractChomper {

    public Toadstool(EntityType<? extends AbstractChomper> type, Level level) { super(type, level); }

    @Override
    protected void chomperGoals() {
        super.chomperGoals();
//        goalSelector.addGoal(0, new newChomperChompGoal<>(this));
        goalSelector.addGoal(0, new ChompActionGoal<>(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12)
                .add(Attributes.ATTACK_DAMAGE, 16)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 20);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 20);
    }

    @Override public PlantProperties plantProperties() { return new PlantProperties(); }

    @Override
    public void animationTick() {
        super.animationTick();
//        if (this.getChewingTime() <= 25 && this.isChewing()) actionAnim2.stop();
//        actionAnim3.animateWhen(this.getChewingTime() <= 25, tickCount);
        actionAnim1.animateWhen(canPerformActions() && getChompState() == 1 || getChompState() == 2, tickCount);
        actionAnim2.animateWhen(canPerformActions() && getChompState() == 0, tickCount);
        actionAnim3.animateWhen(canPerformActions() && getChompState() == 3, tickCount);
        actionAnim4.animateWhen(canPerformActions() && getChompState() == 4, tickCount);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 38 && !this.level().isClientSide() && !this.isRemoved()) {
            super.tickDeath();
        }
    }

    @Override public int getFinishedChewingTime() { return 30; }

    @Override
    public void performAction(double damage) {
        var living = getTarget();
        if (living != null) {
            if (MobUtil.isChompable(this, living)) {
                heal(living.getMaxHealth() / 2);
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) damage);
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
                MobUtil.customHurt(living, damageSources().mobAttack(this), (float) damage);
            }
        }
    }

//    @Override
//    public void chomp(Entity entity) {
//        if (entity instanceof LivingEntity living) {
////            if (MobUtil.isChompable(living, 1.6, 2)) {
//            if (MobUtil.isChompable(this, living)) {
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

    @Override public void onChewingFinish() { SunOrb.spawnSun((ServerLevel) level(), this, position(), 2); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(30, 10, 15)
                ;
    }
}