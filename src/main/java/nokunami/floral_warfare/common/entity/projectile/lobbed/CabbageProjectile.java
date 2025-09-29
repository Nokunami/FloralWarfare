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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.projectile.BaseLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class CabbageProjectile extends BaseLobbingProjectile {
    private static final EntityDataAccessor<Integer> CABBAGE_TYPE = SynchedEntityData.defineId(CabbageProjectile.class, EntityDataSerializers.INT);

    public CabbageProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        this.setSplashRadius(0.25);
    }

    protected CabbageProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public CabbageProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void lobProjectile(Entity shooter, float velocity, int sporeType, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        this.setup(sporeType);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CABBAGE_TYPE, 0);
    }

    public void setup(int type) {
        this.setCabbageType(type);

        this.setDamageSource(FWDamageTypes.ARMA);
        if (type <= -1)
            this.setDamageSource(FWDamageTypes.WINTER);
        if (type >= 1)
            this.setDamageSource(FWDamageTypes.PEPPER);
    }

    public int getCabbageType() {
        return this.entityData.get(CABBAGE_TYPE);
    }

    public void setCabbageType(int type) {
        this.entityData.set(CABBAGE_TYPE, type);
    }

    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL_0.get();
        if (this.getCabbageType() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (this.tickCount >= 3)
            this.level().addParticle(trail, this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f, 0, 0, 0);

        super.tick();
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        this.setBaseDamage(this.getBaseDamage() * this.getCabbageType() > 0 ? this.getCabbageType() + 1 : 1);
        super.onHitEntity(result);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("CabbageType", this.getCabbageType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setCabbageType(tag.getInt("CabbageType"));
    }
}