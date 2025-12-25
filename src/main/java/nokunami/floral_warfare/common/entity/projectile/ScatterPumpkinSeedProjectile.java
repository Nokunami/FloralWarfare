package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class ScatterPumpkinSeedProjectile extends BaseLobbingProjectile {

    public ScatterPumpkinSeedProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected ScatterPumpkinSeedProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public ScatterPumpkinSeedProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        this.setOwner(shooter);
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
        return ProjectileUtil.getEntityHitResult(this.level(), this, startVec, endVec, new AABB(blockPosition()).inflate(1), this::canHitEntity);
    }

    @Override
    protected float getWaterInertia() {
        return 1;
    }
}
