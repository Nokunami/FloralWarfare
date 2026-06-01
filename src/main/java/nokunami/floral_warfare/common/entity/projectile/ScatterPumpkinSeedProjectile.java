package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class ScatterPumpkinSeedProjectile extends AbstractLobbingProjectile {

    public ScatterPumpkinSeedProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    public static ScatterPumpkinSeedProjectile instance(LivingEntity shooter, Level level) {
        ScatterPumpkinSeedProjectile projectile = new ScatterPumpkinSeedProjectile(FWEntityTypes.Projectiles.SCATTER_PUMPKAT_SEED.get(), level);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.setOwner(shooter);
        return projectile;
    }

    public void carpetBomb(Entity shooter, float velocity, double xOffset, double yOffset, double damage) {
//        projectileSetup(damage);
////        shootStraightProjectile(shooter, velocity, yOffset);
//        float pX = (float) (shooter.getViewXRot(this.tickCount) + xOffset);
//        float pY = (float) (shooter.getViewYRot(this.tickCount) + yOffset);
//        float pZ = 0;
//        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
//        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        seed.shoot(f, f1, f2, velocity, 1);
//        Vec3 vec3 = seed.getDeltaMovement();
//        seed.setDeltaMovement(seed.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
//        seed.setPos(pos.x(), pos.y(), pos.z());
//        seed.setXRot(pX);
//        seed.setYRot(pY);
//        this.level().addFreshEntity(seed);
    }

    public void projectileSetup(double damage) {
        setBaseDamage(damage);
        setDamageSource(FWDamageTypes.ARMA);
        setImpactSound(FWSounds.KERNEL_IMPACT.get());
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
//        return ProjectileUtil.getEntityHitResult(this.level(), this, startVec, endVec, new AABB(blockPosition()).inflate(1), this::canHitEntity);
        return super.findHitEntity(startVec, endVec);
    }

    @Override
    protected float getWaterInertia() {
        return 1;
    }
}
