package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.client.IArcInfo;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import nokunami.floral_warfare.client.render.entity.layers.ElectricArcLayer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.misc.ChainInstance.chainLightning;

public class ElectricPeaProjectile extends AbstractPlantProjectile implements IArcInfo {
    private static final EntityDataAccessor<Integer> POWER = SynchedEntityData.defineId(ElectricPeaProjectile.class, EntityDataSerializers.INT);

    public ElectricPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static ElectricPeaProjectile instance(LivingEntity pShooter, Level level) {
        ElectricPeaProjectile projectile = new ElectricPeaProjectile(FWEntityTypes.Projectiles.ELECTRIC_PEA_PROJECTILE.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    public static void defaultPea(AbstractPlant plant, Level level, double damage, int type) {
        ElectricPeaProjectile pea = ElectricPeaProjectile.instance(plant, level);
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(plant, type, 1, damage);
        pea.addProjectileToLevel();
    }

    public void shootPea(AbstractPlant pShooter, int type, float velocity, double damage) {
        setBaseDamage(damage);
        setup(type);
        setBlockCollision(false);
        setPierceLevel(10);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(POWER, 0);
    }

    public void setup(int type) {
        setElectricPower(type);
        setDamageSource(FWDamageTypes.FILA);
    }

    public int getElectricPower() { return entityData.get(POWER); }
    public void setElectricPower(int type) { entityData.set(POWER, type); }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.ELECTRIC_SPARK;
        if (getElectricPower() >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (getElectricPower() <= -1) f = 16;

        if (tickCount >= 3)
            level().addParticle(trail,
                        getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        if (tickCount % 10 == 0) {
            chainLightning(this, level(), position())
                    .setDamage(getFinalDamage() / 2)
                    .setRadius(6)
                    .setChainLimit(2)
                    .setBranchLimit(6)
                    .setDamageSourceRaw(getDamageSource())
                    .spawn();
        }
//        if (tickCount % 6 == 0) {
////            var particle = new ElectricChainParticleOption(new Vec3(target.getX(), target.getEyeY(), target.getZ()), random.nextInt(8), 2, 15);
////            level().addParticle(particle, getX(), getY(), getZ(), 0, 0, 0);
//            var pos = position().add(0, -2, 0);
////            BlockPos spawnPos = level().getBlockState(blockPosition()).getCollisionShape(level(), blockPosition()).isEmpty() ? blockPosition() : blockPosition().relative(Direction.DOWN);
//            var spawnPos = blockPosition().relative(Direction.DOWN, 2);
////            if (level().getBlockState(new BlockPos((int) pos.x, (int) pos.y, (int) pos.z)).isSolid()) {
//            if (level().getBlockState(spawnPos).isSolid()) {
//                var particle = new ElectricChainParticleOption(new Vec3(pos.x(), spawnPos.getY(), pos.z()), random.nextInt(16), 6, 6);
//                particleUtil(level(), particle, position()).addParticle();
//            }
//        }

        setPos(position().add(getDeltaMovement()));
    }

    private void sendElectricSpark(Vec3 target) {
        var source = position();
        Vec3 direction = target.subtract(source);
        double distance = direction.length();
        Vec3 unitVector = direction.normalize();

        for (double i = 0; i <= distance; i++) {
            Vec3 pos1 = source.add(unitVector.scale(i));
            // Use addParticle or addAlwaysVisibleParticle if you want it seen from far away
            level().addAlwaysVisibleParticle(getParticle(), pos1.x, pos1.y, pos1.z, 0.0, 0.0, 0.0);
        }
    }

    private ParticleOptions getParticle() {
        return ParticleTypes.ELECTRIC_SPARK;
    }

    @Override
    public void makeParticles() {

        for(int i = 0; i < 8; ++i) {
            level().addParticle(ParticleTypes.ELECTRIC_SPARK, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
        }
//        level().addParticle(getParticle(true), getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
        level().addParticle(getParticle(), getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
    }

//    @Override
//    protected void onHitEntity(@NotNull EntityHitResult result) {
//        super.onHitEntity(result);
//        Entity entity = result.getEntity();
//        double damage = getBaseDamage();
////        if (entity instanceof LivingEntity livingEntity) {
////            if (getRawPeaType() >= 1) {
////                damage *= (getRawPeaType() + 1);
////                livingEntity.removeEffect(FWEffects.CHILLED_EFFECT.get());
////                livingEntity.setTicksFrozen(Math.max(livingEntity.getTicksFrozen() - 140, 0));
////            }
////            doPostHurtEffects(livingEntity);
////            if (getRawPeaType() <= -1) {
////                if (!livingEntity.hasEffect(FWEffects.CHILLED_EFFECT.get())) {
////                    playSound(FWSounds.FROZEN.get());
////                }
////                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
////                livingEntity.setTicksFrozen(140);
////            }
////        }
////        entity.hurt(getDamageSource(), (float) damage);
////        entity.invulnerableTime = 0;
//        MobUtil.customHurt(entity, getDamageSource(), (float) damage);
//    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", getElectricPower());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setElectricPower(tag.getInt("PeaType"));
    }

    @Override
    public ElectricArcLayer.ArcInfo arcInfo() {
        return new ElectricArcLayer.ArcInfo(POVHitResult(2.5).getLocation())
                .shouldRender(level().getBlockState(POVHitResult(2.5).getBlockPos()).isSolid());
    }

    public BlockHitResult POVHitResult(double range) {
        float f = 90;
        float f1 = 0;
        Vec3 vec3 = position();
        float f2 = Mth.cos(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f3 = Mth.sin(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f4 = -Mth.cos(-f * ((float)Math.PI / 180F));
        float f5 = Mth.sin(-f * ((float)Math.PI / 180F));
        float f6 = f3 * f4;
        float f7 = f2 * f4;
        Vec3 vec31 = vec3.add((double) f6 * range, (double) f5 * range, (double) f7 * range);
        return level().clip(new ClipContext(vec3, vec31, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, this));
    }
}