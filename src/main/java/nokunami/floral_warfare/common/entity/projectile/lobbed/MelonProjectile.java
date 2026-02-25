package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.projectile.BaseLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class MelonProjectile extends BaseLobbingProjectile {
    private static final EntityDataAccessor<Integer> MELON_TYPE = SynchedEntityData.defineId(MelonProjectile.class, EntityDataSerializers.INT);

    public MelonProjectile(EntityType<? extends MelonProjectile> type, Level level) {
        super(type, level);
        this.setSplashRadius(1.5);
    }

    protected MelonProjectile(EntityType<? extends MelonProjectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public MelonProjectile(EntityType<? extends MelonProjectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void lobProjectile(Entity shooter, float velocity, int melonType, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        this.projectileSetup(melonType);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(MELON_TYPE, 0);
    }

    public void projectileSetup(int type) {
        this.setMelonType(type);
        this.shouldSplash(true);
        this.setDamageSource(FWDamageTypes.ARMA);
        if (type <= -1)
            this.setDamageSource(FWDamageTypes.WINTER);
        if (type >= 1)
            this.setDamageSource(FWDamageTypes.PEPPER);
        this.setImpactSound(FWSounds.MELON_IMPACT.get());
    }

    public int getMelonType() {
        return this.entityData.get(MELON_TYPE);
    }

    public void setMelonType(int type) {
        this.entityData.set(MELON_TYPE, type);
    }

    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL_0.get();
        if (this.getMelonType() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (this.tickCount >= 3)
            this.level().addParticle(trail, this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f, 0, 0, 0);

        super.tick();
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(level(), this, startVec, endVec, getBoundingBox().expandTowards(getDeltaMovement()), this::canHitEntity);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        this.setBaseDamage(this.getBaseDamage() * (this.getMelonType() > 0 ? this.getMelonType() + 1 : 1));
        super.onHitEntity(result);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MelonType", this.getMelonType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setMelonType(tag.getInt("MelonType"));
    }
}