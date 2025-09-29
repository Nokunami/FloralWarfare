package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class PumpkinBombProjectile extends BaseLobbingProjectile {

    public PumpkinBombProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected PumpkinBombProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public PumpkinBombProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        this.setOwner(shooter);
    }

    @Override
    public void lobProjectile(Entity shooter, float velocity, double damage, double distanceToShooter) {
        this.projectileSetup(damage);
//        if (distanceToShooter < 4) distanceToShooter = 1;
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = 0;

        if (shooter instanceof AbstractPlant plant) {
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1)) {
                scale = -0.5;
                this.setBlockCollision(false);
            }
        }

        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));
        float pX = shooter.getViewXRot(shooter.tickCount);
//        if (distanceToShooter > 1) pX = (float) (-80 + (4.25 * distanceToShooter));
//        if (distanceToShooter > 1) pX = (float) (-80 + (2 * distanceToShooter));
//        if (distanceToShooter > 18) pX = (float) (-80 + (0.25 * distanceToShooter));

        if (distanceToShooter > 1) pX = shooter.getViewXRot(shooter.tickCount) + (-80 + (3F * (float) (distanceToShooter + distanceToShooter/8)));

        pX = Math.max(pX, -20);
        float pY = shooter.getViewYRot(shooter.tickCount);
        float pZ = 0;

        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        this.shoot(f, f1, f2, velocity, 0);
        Vec3 vec3 = shooter.getDeltaMovement();
        this.setDeltaMovement(this.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        this.setPos(pos.x(), pos.add(0, 1, 0).y(), pos.z());
        this.setXRot(pX);
        this.setYRot(pY);
    }

    public void projectileSetup(double damage) {
        this.setBaseDamage(damage);
        this.setDamageSource(FWDamageTypes.ARMA);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        return super.shouldRenderAtSqrDistance(pDistance);
    }

    @Override
    public void tick() {
        super.tick();
        this.setXRot(90);
        this.setYRot(90);

        /*if (this.tickCount > 50) {
            for (int i = 0; i < 10; i++) {
                float randomX = Mth.randomBetween(this.random, -180, -170);
                float randomY = Mth.randomBetween(this.random, -180, 180);
                this.shotPumpKatSeeds(0.3F, randomX, randomY);
            }
            this.playSound(FWSounds.MELON_IMPACT.get());
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        } else */if (this.isRemoved()) {
            for (int i = 0; i < 10; i++) {
                float randomX = Mth.randomBetween(this.random, -180, -170);
                float randomY = Mth.randomBetween(this.random, -180, 180);
                this.shotPumpKatSeeds(0.6F, randomX, randomY);
            }
            this.playSound(FWSounds.MELON_IMPACT.get());
            this.level().broadcastEntityEvent(this, (byte) 3);
        }
    }

    public void shotPumpKatSeeds(float velocity, double xOffset, double yOffset) {
        PumpkinSeedProjectile seed = new PumpkinSeedProjectile(FWEntityTypes.PUMPKAT_SEED.get(), (LivingEntity) this.getOwner(), this.level());
        Vec3 eyePos = this.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation((float) (this.getXRot() + xOffset), (float) (this.getYRot() + yOffset)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);
        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.5));
        seed.setSplashRadius(0.25);
        seed.setWeight(0.05);
        seed.setSoundEvent(FWSounds.KERNEL_IMPACT.get());

        float pX = (float) (this.getViewXRot(this.tickCount) + xOffset);
        float pY = (float) (this.getViewYRot(this.tickCount) + yOffset);
        float pZ = 0;
        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        seed.shoot(f, f1, f2, velocity, 1);
        Vec3 vec3 = seed.getDeltaMovement();
        seed.setDeltaMovement(seed.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        seed.setPos(pos.x(), pos.y(), pos.z());
        seed.setXRot(pX);
        seed.setYRot(pY);
        this.level().addFreshEntity(seed);
    }

    @Override
    protected float getWaterInertia() {
        return 1;
    }
}
