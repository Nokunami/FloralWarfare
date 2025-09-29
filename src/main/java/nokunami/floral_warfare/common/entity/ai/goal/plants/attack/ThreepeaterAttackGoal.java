package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.appease.Threepeater;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.EnumSet;

public class ThreepeaterAttackGoal<T extends Threepeater> extends Goal {
    public int attackTime;
    public int minAttackTime;
    public int maxAttackTime;

    public int secondAttackTime;
    public int minSecondAttackTime;
    public int maxSecondAttackTime;

    public int thirdAttackTime;
    public int minThirdAttackTime;
    public int maxThirdAttackTime;

    public final T plant;
    public SoundEvent soundEvent = FWSounds.THROW.get();

    public ThreepeaterAttackGoal(T plant) {
        this(plant, 15, 24, 15, 24, 15, 24);
    }

    public ThreepeaterAttackGoal(T plant, int minAttackTime, int maxAttackTime, int minSecondAttackTime, int maxSecondAttackTime, int minThirdAttackTime, int maxThirdAttackTime) {
        this.setFlags(EnumSet.of(Flag.LOOK));
        this.plant = plant;
        this.minAttackTime = minAttackTime;
        this.maxAttackTime = maxAttackTime;
        this.minSecondAttackTime = minSecondAttackTime;
        this.maxSecondAttackTime = maxSecondAttackTime;
        this.minThirdAttackTime = minThirdAttackTime;
        this.maxThirdAttackTime = maxThirdAttackTime;
    }

    public boolean canUse() {
        LivingEntity firstTarget = plant.getTarget();
        LivingEntity secondTarget = plant.getSecondTarget();
        LivingEntity thirdTarget = plant.getThirdTarget();
        if (plant.canPerformActions()) {
            return firstTarget != null || secondTarget != null || thirdTarget != null;
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity firstTarget = plant.getTarget();
        LivingEntity secondTarget = plant.getSecondTarget();
        LivingEntity thirdTarget = plant.getThirdTarget();
        return !plant.isPlantSleeping() && firstTarget != null || secondTarget != null || thirdTarget != null;
    }

    public void start() {
        double baseValue = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        this.attackTime = (int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(plant.getRandom().nextInt()), minAttackTime, maxAttackTime)/baseValue, 2);
        this.secondAttackTime = (int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(plant.getRandom().nextInt()), minSecondAttackTime, maxSecondAttackTime)/baseValue, 2);
        this.thirdAttackTime = (int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(plant.getRandom().nextInt()), minThirdAttackTime, maxThirdAttackTime)/baseValue, 2);
        plant.setShotAmount(plant.getDefaultShotAmount());
    }

    public void shootPea(AbstractPlant threepeater, int knockback, int pierce) {
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), plant, plant.level());
        pea.setKnockback(knockback);
        pea.setPierceLevel((byte) pierce);
        pea.shootPea(threepeater, plant.getPeaType(), 0.5F, plant.getAttributeValue(Attributes.ATTACK_DAMAGE));
        plant.level().addFreshEntity(pea);
        if (plant.getPeaType() >= 1) this.soundEvent = FWSounds.SHOOT_FIRE_PEA.get();
        if (plant.getPeaType() <= -1) this.soundEvent = FWSounds.SHOOT_SNOW_PEA.get();
        plant.playSound(this.soundEvent, 2.0F, (plant.getRandom().nextFloat() - plant.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    public void tick() {
        double attackSpeed = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        LivingEntity target1 = plant.getTarget();
        LivingEntity target2 = plant.getSecondTarget();
        LivingEntity target3 = plant.getThirdTarget();
        primaryTargeting(target1, attackSpeed);
        secondaryTargeting(target2, attackSpeed);
        tertiaryTargeting(target3, attackSpeed);
    }

    public void primaryTargeting(Entity livingentity, double attackSpeed) {
        if (livingentity != null) {
            --this.attackTime;
            plant.getLookControl().setLookAt(livingentity, 180.0F, 0);
            double d0 = plant.distanceToSqr(livingentity);
            if (d0 < (double)400.0F) {
                if (this.attackTime <= 0) {
                    if (plant.getShotAmount() > 0) {
                        plant.level().broadcastEntityEvent(plant, (byte)4);
                        plant.setShotAmount(plant.getShotAmount() - 1);
                        this.attackTime = (int) Math.max(plant.getShootingInterval()/attackSpeed, 0);
                        shootPea(plant, 0, 0);
                    } else {
                        plant.setShotAmount(plant.getDefaultShotAmount());
                        this.attackTime = (int) Math.max((15 + plant.getRandom().nextInt(5))/attackSpeed, 1);
                    }
                }
            } else {
                plant.setTarget(null);
                plant.setSecondTarget(null);
                plant.setThirdTarget(null);
            }
        }
    }
    public void secondaryTargeting(Entity livingentity, double attackSpeed) {
        if (livingentity != null && plant.leftHead != null) {
            --this.secondAttackTime;
            plant.leftHead.getLookControl().setLookAt(livingentity, 180, 135);
//            plant.leftHead.lookAt(livingentity, 180, 135);
            double d0 = plant.distanceToSqr(livingentity);
            if (d0 < (double)400.0F) {
                if (this.secondAttackTime <= 0) {
                    if (plant.getShotAmount() > 0) {
                        plant.level().broadcastEntityEvent(plant, (byte)4);
                        plant.setShotAmount(plant.getShotAmount() - 1);
                        this.secondAttackTime = (int) Math.max(plant.getShootingInterval()/attackSpeed, 0);
                        if (plant.leftHead != null)
                            shootPea(plant.leftHead, 0, 0);
                    } else {
                        plant.setShotAmount(plant.getDefaultShotAmount());
                        this.secondAttackTime = (int) Math.max((15 + plant.getRandom().nextInt(5))/attackSpeed, 1);
                    }
                }
            } else {
                plant.setTarget(null);
                plant.setSecondTarget(null);
                plant.setThirdTarget(null);
            }
        }
    }
    public void tertiaryTargeting(Entity livingentity, double attackSpeed) {
        if (livingentity != null && plant.rightHead != null) {
            --this.thirdAttackTime;
            plant.getLookControl().setLookAt(livingentity, 180.0F, 135.0F);
            double d0 = plant.distanceToSqr(livingentity);
            if (d0 < (double)400.0F) {
                if (this.thirdAttackTime <= 0) {
                    if (plant.getShotAmount() > 0) {
                        plant.level().broadcastEntityEvent(plant, (byte)4);
                        plant.setShotAmount(plant.getShotAmount() - 1);
                        this.thirdAttackTime = (int) Math.max(plant.getShootingInterval()/attackSpeed, 0);
                        if (plant.rightHead != null)
                            shootPea(plant.rightHead, 0, 0);
                    } else {
                        plant.setShotAmount(plant.getDefaultShotAmount());
                        this.thirdAttackTime = (int) Math.max((15 + plant.getRandom().nextInt(5))/attackSpeed, 1);
                    }
                }
            } else {
                plant.setTarget(null);
                plant.setSecondTarget(null);
                plant.setThirdTarget(null);
            }
        }
    }
}
