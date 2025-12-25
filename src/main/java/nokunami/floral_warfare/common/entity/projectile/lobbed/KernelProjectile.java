package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.projectile.BaseLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class KernelProjectile extends BaseLobbingProjectile {
    private static final EntityDataAccessor<Integer> BUTTER_AMOUNT = SynchedEntityData.defineId(KernelProjectile.class, EntityDataSerializers.INT);

    public KernelProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        this.setSplashRadius(0.25);
    }

    protected KernelProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public KernelProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void lobProjectile(Entity shooter, float velocity, int type, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        this.projectileSetup(type);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BUTTER_AMOUNT, 0);
    }

    public void projectileSetup(int type) {
        this.setButterAmount(type);

        this.setImpactSound(FWSounds.KERNEL_IMPACT.get());
        this.setDamageSource(FWDamageTypes.ARMA);
        this.setSplashRadius(0.25 * this.getButterAmount() + 1);
//        if (getButterAmount() > 0)
//            this.setSoundEvent(FWSounds.BUTTER_IMPACT.get());
    }

    public int getButterAmount() {
        return this.entityData.get(BUTTER_AMOUNT);
    }

    public void setButterAmount(int type) {
        this.entityData.set(BUTTER_AMOUNT, type);
    }

    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL_0.get();
        if (this.getButterAmount() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (this.tickCount >= 3)
            this.level().addParticle(trail, this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f, 0, 0, 0);

        super.tick();
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        this.setBaseDamage(this.getBaseDamage() * this.getButterAmount() > 0 ? this.getButterAmount() + 1 : 1);
        List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(this.getSplashRadius()), c -> MobUtil.isSeenAsEnemy(this, c));
        for (Mob mob : list)
            if (this.getButterAmount() > 0) {
                mob.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 100 * this.getButterAmount(), 0, true, false));
                this.setImpactSound(FWSounds.BUZZER.get());
            }

        super.onHitEntity(result);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ButterAmount", this.getButterAmount());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setButterAmount(tag.getInt("ButterAmount"));
    }
}