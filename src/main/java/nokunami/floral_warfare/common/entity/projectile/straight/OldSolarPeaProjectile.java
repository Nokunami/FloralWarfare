package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

public class OldSolarPeaProjectile extends AbstractPlantProjectile {

    public OldSolarPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static OldSolarPeaProjectile instance(LivingEntity pShooter, Level level) {
        OldSolarPeaProjectile projectile = new OldSolarPeaProjectile(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        projectile.setDamageSource(FWDamageTypes.ENLIGHTEN);
        return projectile;
    }

    public void shootPea(BasePlant pShooter, int type, float velocity, double damage) {
        setBaseDamage(damage);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.ELECTRIC_SPARK;
        double f = 8;

        if (tickCount >= 3)
            level().addParticle(trail,
                        getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
                        -vec3.x / f, -vec3.y / f, -vec3.z / f);


        if (isNoPhysics() && distanceToSqr(getBackupOwner()) > Mth.square(4)) setNoPhysics(false);

        if (getBackupOwner() != null && getBackupOwner() instanceof Mob mob && mob.getTarget() != null) {
            Entity target = mob.getTarget();
            Vec3 vec3d = new Vec3(target.getX() - getX(), target.getEyeY() - getY(), target.getZ() - getZ());
            setDeltaMovement(getDeltaMovement().scale(0.9).add(vec3d.normalize().scale(0.075)));
            setPos(position().add(getDeltaMovement()));
        } else setPos(position().add(getDeltaMovement()));
    }

    private ParticleOptions getParticle() {
        return ParticleTypes.ELECTRIC_SPARK;
    }

    @Override
    public void makeParticles() {
        for(int i = 0; i < 8; ++i) {
            level().addParticle(ParticleTypes.ELECTRIC_SPARK, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
        }
        level().addParticle(getParticle(), getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) { }
}