package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import java.util.List;

//public class FumeProjectile extends AbstractPlantProjectile {
//    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(FumeProjectile.class, EntityDataSerializers.INT);
//
//    public FumeProjectile(EntityType<? extends Projectile> type, Level level) {
//        super(type, level);
//    }
//
////    public static FumeProjectile instance(LivingEntity pShooter, Level level) {
////        FumeProjectile projectile = new FumeProjectile(FWEntityTypes.Projectiles.FUME.get(), level);
////        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ());
////        projectile.setOwner(pShooter);
////        return projectile;
////    }
//
//    public void sprayFume(BasePlant shooter, float velocity, double damage, int type) {
//        setBaseDamage(damage);
//        setPierceLevel(4);
//        setBlockCollision(false);
//        setup(type);
//        shootStraightProjectile(shooter, velocity, -0.25);
//    }
//
//    @Override
//    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset) {
//        Vec3 eyePos = shooter.getEyePosition();
//        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
//        Vec3 offsetToTarget = target.subtract(eyePos);
//
//        double scale = -0.25;
//        float speed = 1;
//
//        if (shooter instanceof BasePlant plant) {
//            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) > Mth.square(3))
//                speed += Math.min(plant.distanceTo(plant.getTarget()) / 8, 1);
//
//            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1.75)) {
//                scale = -1;
//                speed = 0.9F;
//            }
//        }
//        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));
//
//        float pX = shooter.getViewXRot(shooter.tickCount);
//        float pY = shooter.getViewYRot(shooter.tickCount);
//        float pZ = 0;
//        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
//        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        shoot(f, f1, f2, velocity * speed, 1);
//        Vec3 vec3 = shooter.getDeltaMovement();
//        setDeltaMovement(getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
//        setPos(pos.x(), pos.add(0, yOffset, 0).y(), pos.z());
//        setXRot(pX);
//        setYRot(pY);
//    }
//
//    @Override
//    protected void defineSynchedData() {
//        super.defineSynchedData();
//        entityData.define(SPORE_TYPE, 0);
//    }
//
//    public void setup(int type) {
//        setSporeType(type);
//        setDamageSource(FWDamageTypes.FUME);
//        if (getSporeType() >= 1) {
//            setDamageSource(FWDamageTypes.AIL);
//        }
//    }
//
//    public int getSporeType() {
//        return entityData.get(SPORE_TYPE);
//    }
//
//    public void setSporeType(int type) {
//        entityData.set(SPORE_TYPE, type);
//    }
//
//
//    @Override
//    public void tick() {
//        Vec3 vec3 = getDeltaMovement();
//        double f0 = 2;
//        double f1 = 4;
//
//        if (tickCount >= 2) {
//            for (int i = 0; i < 10; i++) {
//                level().addParticle(FWParticles.SPORE_FUME.get(), getX() + Mth.randomBetween(random, -0.5F, 0.5F) + -vec3.x / f0, getY() + Mth.randomBetween(random, -0.5F, 0.5F) + -vec3.y / f0, getZ() + Mth.randomBetween(random, -0.5F, 0.5F) + -vec3.z / f0, vec3.x, 0, vec3.z);
//            }
//            for (int i = 0; i < 20; i++) {
//                if (i == 0) {
//                    level().addParticle(FWParticles.SPORE_TRAIL_0.get(),
//                            getX() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.x / f1,
//                            getY() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.y / f1,
//                            getZ() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.z / f1,
//                            vec3.x * 4, 0, vec3.z * 4);
//                    level().addParticle(FWParticles.SPORE_TRAIL_1.get(),
//                            getX() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.x / f1,
//                            getY() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.y / f1,
//                            getZ() + Mth.randomBetween(random, -0.1F, 0.1F) + -vec3.z / f1,
//                            vec3.x * 4, 0, vec3.z * 4);
//                }
//            }
//        }
//
//        setPos(position().add(getDeltaMovement()));
//
//
//        List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(1), c -> MobUtil.isSeenAsEnemy(this, c));
////        for (Mob target : list) {
////            if (tickCount % 10 == 0) {
////                if (!ignoredEntities.contains(target.getId())) {
////                    target.hurt(damageSources().source(FWDamageTypes.FILA, this), (float) (getBaseDamage() / 2));
////                    target.invulnerableTime = 0;
////                }
//////                level().broadcastEntityEvent(this, (byte) 3);
////            }
////        }
//
//        if (getOwner() != null && distanceTo(getOwner()) > 8)
//            setHitTrigger(true);
//
//        super.tick();
//    }
//
//    @Override
//    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
//        return ProjectileUtil.getEntityHitResult(level(), this, startVec, endVec, getBoundingBox().inflate(1).expandTowards(getDeltaMovement()).inflate(0.5), this::canHitEntity);
//    }
//
////    @Override
////    protected void onHitEntity(@NotNull EntityHitResult result) {
////        super.onHitEntity(result);
////        Entity entity = result.getEntity();
////        double damage = getBaseDamage();
////
////        if (entity instanceof LivingEntity livingEntity && getSporeType() >= 1) {
////            livingEntity.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
////        }
////        MobUtil.customHurt(entity, getDamageSource(), (float) damage);
////    }
//}