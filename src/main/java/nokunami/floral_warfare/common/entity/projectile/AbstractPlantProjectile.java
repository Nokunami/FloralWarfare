package nokunami.floral_warfare.common.entity.projectile;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.FWHooks;
import nokunami.floral_warfare.api.util.FWProjectileUtil;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public abstract class AbstractPlantProjectile extends Projectile {
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DAMAGE_BONUS = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPLASH_DAMAGE = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPLASH_DAMAGE_RADIUS = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> KNOCKBACK = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PIERCE_LEVEL = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> HIT_TRIGGER = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DESPAWN_WHEN_DISTANT = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> DESPAWN_DISTANCE = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPAWN_POS_X = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPAWN_POS_Y = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPAWN_POS_Z = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> BLOCK_COLLISION = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> ENTITY_COLLISION = SynchedEntityData.defineId(AbstractPlantProjectile.class, EntityDataSerializers.BOOLEAN);
    public Potion potion = Potions.EMPTY;
    public final Set<MobEffectInstance> effects = Sets.newHashSet();
//    private ResourceKey<DamageType> damageType = FWDamageTypes.PLANT_NORMAL;
//    private DamageSource damageSource = damageSources().source(FWDamageTypes.PLANT_NORMAL, getOwner());
//    private SoundEvent soundEvent = FWSounds.GENERIC_SPLAT.get();
    @Nullable
    public IntOpenHashSet piercingIgnore = new IntOpenHashSet(5);
    @Nullable
    public List<Entity> piercedAndKilled = Lists.newArrayListWithCapacity(5);
    public final IntOpenHashSet ignoredEntities = new IntOpenHashSet();
    public boolean inGround;
    public BlockState lastState;
    public int inGroundTime;
    private Vec3 hitPos;

    public AbstractPlantProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset) {
        shootStraightProjectile(shooter, velocity, yOffset, 1);
    }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset, double zOffset) {
        shootStraightProjectile(shooter, velocity, yOffset, zOffset, 3, 1);
    }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset, double zOffset, double close, double tooClose) {
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(zOffset));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = -0.25;
        float speed = 1;

        if (shooter instanceof BasePlant plant) {
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) > Mth.square(close))
                speed += Math.min(plant.distanceTo(plant.getTarget()) / 4, 1);

            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(tooClose)) {
                scale = 0;
                speed = 0.9F;
                setBlockCollision(false);
            }
        }
        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));

        float pX = shooter.getViewXRot(shooter.tickCount);
        float pY = shooter.getViewYRot(shooter.tickCount);
        float pZ = 0;
        float f = -Mth.sin(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180));
        float f2 = Mth.cos(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
        shoot(f, f1, f2, velocity * speed, 1);
        Vec3 vec3 = shooter.getDeltaMovement();
        setDeltaMovement(getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        setPos(pos.x(), pos.add(0, yOffset, 0).y(), pos.z());
        setSpawnPos(new Vec3(pos.x(), pos.add(0, yOffset, 0).y(), pos.z()));
        setXRot(pX);
        setYRot(pY);
    }

    public void lobProjectile(Entity shooter, float velocity, LivingEntity enemy) {
        var lob = new LeLobb(level());
        lob.lobProjectile(this, shooter, velocity, enemy);
    }

    public final void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos) {
        setup(owner, damage, spawnPos, abstractPlantProjectile -> {});
    }

    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        projectileConsumer.accept(this);
        if (owner != null)
            setOwner(owner);
        if (spawnPos != null) {
            setSpawnPos(spawnPos);
            setPos(spawnPos);
        }
        setBaseDamage(damage);
    }

    protected abstract Properties properties();

//    @Override public void handleEntityEvent(byte pId) {
//        if (pId == 3) makeParticles();
//        else super.handleEntityEvent(pId);
//    }

//    public void sendParticlesEvent() {
//        level().broadcastEntityEvent(this, (byte) 3);
//    }

    @Override
    protected void defineSynchedData() {
        entityData.define(DAMAGE, 0F);
        entityData.define(DAMAGE_BONUS, 0F);
        entityData.define(SPLASH_DAMAGE, 0F);
        entityData.define(SPLASH_DAMAGE_RADIUS, 0F);
        entityData.define(KNOCKBACK, 0);
        entityData.define(PIERCE_LEVEL, 0);
        entityData.define(HIT_TRIGGER, false);
        entityData.define(DESPAWN_WHEN_DISTANT, true);
        entityData.define(DESPAWN_DISTANCE, 64F);
        entityData.define(SPAWN_POS_X, 0F);
        entityData.define(SPAWN_POS_Y, 0F);
        entityData.define(SPAWN_POS_Z, 0F);
        entityData.define(BLOCK_COLLISION, true);
        entityData.define(ENTITY_COLLISION, true);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putDouble("Damage", getBaseDamage());
        tag.putDouble("BonusDamage", getBonusDamage());
        tag.putDouble("SplashDamage", getSplashDamage());
        tag.putDouble("SplashRadius", getSplashRadius());
        tag.putInt("Knockback", getKnockback());
        tag.putInt("Pierce", getPierceLevel());
        tag.putBoolean("HitTriggered", getHitTrigger());
        tag.putFloat("SpawnPosX", (float) getSpawnPos().x);
        tag.putFloat("SpawnPosY", (float) getSpawnPos().y);
        tag.putFloat("SpawnPosZ", (float) getSpawnPos().z);
        tag.putBoolean("BlockCollision", hasBlockCollision());
        tag.putBoolean("EntityCollision", hasEntityCollision());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setBaseDamage(tag.getDouble("Damage"));
        setBonusDamage(tag.getDouble("BonusDamage"));
        setSplashDamage(tag.getDouble("SplashDamage"));
        setSplashRadius(tag.getDouble("SplashRadius"));
        setKnockback(tag.getInt("Knockback"));
        setPierceLevel(tag.getInt("Pierce"));
        setHitTrigger(tag.getBoolean("HitTriggered"));
        float tX = tag.getFloat("SpawnPosX");
        float tY = tag.getInt("SpawnPosY");
        float tZ = tag.getInt("SpawnPosZ");
        setSpawnPos(new Vec3(tX, tY, tZ));
        setBlockCollision(tag.getBoolean("BlockCollision"));
        setEntityCollision(tag.getBoolean("EntityCollision"));
    }

    public void setBaseDamage(double damage) { entityData.set(DAMAGE, (float) damage); }
    public double getBaseDamage() { return entityData.get(DAMAGE); }
    public void addBaseDamage(double damage) { setBaseDamage(getBaseDamage() + damage); }

    public void setBonusDamage(double damage) { entityData.set(DAMAGE_BONUS, (float) damage); }
    public double getBonusDamage() { return entityData.get(DAMAGE_BONUS); }
    public void addBonusDamage(double damage) { setBonusDamage(getBonusDamage() + damage); }

    public double getFinalDamage() { return getBaseDamage() + getBonusDamage(); }

    public float getSplashDamage() { return entityData.get(SPLASH_DAMAGE); }
    public void setSplashDamage(double damage) { entityData.set(SPLASH_DAMAGE, (float) damage); }

    public double getSplashRadius() { return entityData.get(SPLASH_DAMAGE_RADIUS); }
    public void setSplashRadius(double radius) { entityData.set(SPLASH_DAMAGE_RADIUS, (float) radius); }

    public ResourceKey<DamageType> getDamageType() { return properties().damageType(this); }

    public DamageSource getDamageSource() {
        if (getOwner() != null) return damageSources().source(getDamageType(), this, getOwner());
        return damageSources().source(getDamageType(), this);
    }

    public void setKnockback(int knockback) { entityData.set(KNOCKBACK, knockback); }
    public int getKnockback() { return entityData.get(KNOCKBACK); }

    public int getPierceLevel() { return entityData.get(PIERCE_LEVEL); }
    public void setPierceLevel(int pierce) { entityData.set(PIERCE_LEVEL, pierce); }

    public boolean getHitTrigger() { return entityData.get(HIT_TRIGGER); }
    public void setHitTrigger(boolean trigger) { entityData.set(HIT_TRIGGER, trigger); }

    public double getDespawnDistance() { return properties().despawnDistance(); }
    public boolean isDespawnWhenDistant() { return properties().despawnWhenFar(); }

    public Vec3 getSpawnPos() { return new Vec3(entityData.get(SPAWN_POS_X), entityData.get(SPAWN_POS_Y), entityData.get(SPAWN_POS_Z)); }
    public void setSpawnPos(Vec3 pos) {
        entityData.set(SPAWN_POS_X, (float) pos.x);
        entityData.set(SPAWN_POS_Y, (float) pos.y);
        entityData.set(SPAWN_POS_Z, (float) pos.z);
    }

    public SoundEvent getImpactSound() { return properties().impactSound(this); }

    public boolean hasBlockCollision() { return entityData.get(BLOCK_COLLISION); }
    public void setBlockCollision(boolean collision) { entityData.set(BLOCK_COLLISION, collision); }

    public boolean hasEntityCollision() { return entityData.get(ENTITY_COLLISION); }
    public void setEntityCollision(boolean collision) { entityData.set(ENTITY_COLLISION, collision); }

    public float getDrag() { return properties().drag(); }
    public float getGravity() { return properties().gravity(); }

    public boolean isNoPhysics() { return noPhysics; }
    public void setNoPhysics(boolean tooClose) { noPhysics = tooClose; }

    public Vec3 getHitPos() { return hitPos; }
    public void setHitPos(Vec3 vec3) { hitPos = vec3; }

    public boolean isAttackable() { return false; }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        double d0 = getBoundingBox().getSize() * 10;
        if (Double.isNaN(d0)) d0 = 1;

        d0 *= 64 * getViewScale();
        return pDistance < d0 * d0;
    }

    @Override
    public void tick() {
//        if (MobUtil.projectileDespawnAnd(this) || isRemoved())
//            setHitTrigger(true);
        Vec3 vec3 = getDeltaMovement();
        gravityTick();

        if (isNoPhysics() && getOwner() != null && distanceToSqr(getOwner()) > Mth.square(4)) setBlockCollision(false);

        Vec3 vec32 = position();
        Vec3 vec33 = vec32.add(vec3);
        HitResult result = level().clip(new ClipContext(vec32, vec33, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        while(!isRemoved()) {
            EntityHitResult entityResult = findHitEntity(vec32, vec33);
            if (entityResult != null) result = entityResult;

            if (result != null && result.getType() == HitResult.Type.ENTITY) {
                Entity entity = ((EntityHitResult) result).getEntity();
                if ((entity instanceof Player resultPlayer && getOwner() instanceof Player ownerPlayer && !ownerPlayer.canHarmPlayer(resultPlayer)) || !hasEntityCollision()) {
                    result = null;
                    entityResult = null;
                }
            }

            if (result != null && result.getType() != HitResult.Type.MISS && (!isNoPhysics())) {
                switch (FWHooks.onProjectileImpactResult(this, result)) {
                    case SKIP_ENTITY:
                        if (result.getType() != HitResult.Type.ENTITY) { // If there is no entity, we just return default behaviour
                            onHit(result);
                            hasImpulse = true;
                            break;
                        }
                        ignoredEntities.add(entityResult.getEntity().getId());
                        entityResult = null; // Don't process any further
                        break;
                    case STOP_AT_CURRENT_NO_DAMAGE:
                        setHitTrigger(true);
                        entityResult = null; // Don't process any further
                        break;
                    case STOP_AT_CURRENT:
                        setPierceLevel(0);
                    case DEFAULT:
                        onHit(result);
                        hasImpulse = true;
                        break;
                }
            }

            if (entityResult == null || getPierceLevel() <= 0) break;
            result = null;
        }
        tickDespawn();
        if (isRemoved()) return;
        super.tick();
    }

    public void gravityTick() {
        BlockPos blockpos = blockPosition();
        BlockState blockstate = level().getBlockState(blockpos);
        if (!blockstate.isAir()) {
            VoxelShape voxelshape = blockstate.getCollisionShape(level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = position();
                for(AABB aabb : voxelshape.toAabbs())
                    if (aabb.move(blockpos).contains(vec31)) {
                        inGround = true;
                        break;
                    }
            }
        }

        if (isInWaterOrRain() || blockstate.is(Blocks.POWDER_SNOW) || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType))) {
            clearFire();
        }

        if (inGround) {
            if (lastState != blockstate && shouldFall()) {
                startFalling();
            } else if (!level().isClientSide) {
//                tickDespawn();
                setHitTrigger(true);
            }

            ++inGroundTime;
        } else {
            inGroundTime = 0;

            if (isRemoved())
                return;

            Vec3 vec3 = getDeltaMovement();
            double d5 = vec3.x, d6 = vec3.y, d1 = vec3.z,
                    d7 = getX() + d5, d2 = getY() + d6, d3 = getZ() + d1;

            var f = getDrag();
            if (isInWater()) {
                for(int j = 0; j < 4; ++j) {
                    float f2 = 0.25F;
                    level().addParticle(ParticleTypes.BUBBLE, d7 - d5 * f2, d2 - d6 * f2, d3 - d1 * f2, d5, d6, d1);
                }
                f = getWaterInertia();
            }

            setDeltaMovement(vec3.scale(f));
            if ((!isNoGravity() && !isNoPhysics())) {
                Vec3 vec4 = new Vec3(0, -getGravity(), 0);
//                setDeltaMovement(getDeltaMovement().add(vec4.normalize().scale(0.05)));
                setDeltaMovement(getDeltaMovement().add(vec4));
            }
//            else setPos(d7, d2, d3);
//            setPos(d7, d2, d3);
            setPos(position().add(getDeltaMovement()));
            checkInsideBlocks();
        }
    }

    protected float getWaterInertia() { return 0.85F; }

    public boolean shouldFall() {
        return inGround && level().noCollision((new AABB(position(), position())).inflate(0.06D));
    }

    public void startFalling() {
        inGround = false;
        Vec3 vec3 = getDeltaMovement();
        setDeltaMovement(vec3.multiply(random.nextFloat() * 0.2F, random.nextFloat() * 0.2F, random.nextFloat() * 0.2F));
//        life = 0;
    }

    public void move(@NotNull MoverType type, @NotNull Vec3 pos) {
        super.move(type, pos);
        if (type != MoverType.SELF && shouldFall()) {
            startFalling();
        }
    }

    public void onDespawn() { }

    public final void tickDespawn() {
        if (getHitTrigger() || (isDespawnWhenDistant() && MobUtil.projectileDespawnAnd(this)) || (tickCount >= 600)) {
            var pos = getHitPos() != null ? getHitPos() : position();
            if (getImpactParticle() != null)
                particleUtil(level(), getImpactParticle(), pos).sendParticle();
            playSound(getImpactSound(), 1, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
            onDespawn();
            discard();
        }
    }

    private void resetPiercedEntities() {
        if (piercedAndKilled != null) piercedAndKilled.clear();
        if (piercingIgnore != null) piercingIgnore.clear();
    }

    protected ParticleOptions getImpactParticle() { return null; }

    @Override
    protected void onHit(HitResult result) {
        HitResult.Type hitresult$type = result.getType();
        if (hitresult$type == HitResult.Type.ENTITY && hasEntityCollision()) {
            var entityResult = (EntityHitResult) result;
            onHitEntity(entityResult);
            splashDamage(entityResult);
            level().gameEvent(GameEvent.PROJECTILE_LAND, result.getLocation(), GameEvent.Context.of(this, null));
        } else if (hitresult$type == HitResult.Type.BLOCK && hasBlockCollision()) {
            var blockResult = (BlockHitResult) result;
            onHitBlock(blockResult);
            splashDamage(null);
            BlockPos blockpos = blockResult.getBlockPos();
            level().gameEvent(GameEvent.PROJECTILE_LAND, blockpos, GameEvent.Context.of(this, level().getBlockState(blockpos)));
        }
        setHitPos(result.getLocation());
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        Entity entity = result.getEntity();
//        if (getPierceLevel() > 0 && piercingIgnore != null) {
//            if (piercingIgnore.size() >= getPierceLevel() + 1) {
//                setHitTrigger(true);
//                return;
//            }
//            piercingIgnore.add(entity.getId());
//        }
        if (getPierceLevel() > 0) {
            if (piercingIgnore == null) piercingIgnore = new IntOpenHashSet(5);
            if (piercedAndKilled == null) piercedAndKilled = Lists.newArrayListWithCapacity(5);

            if (piercingIgnore.size() >= getPierceLevel() + 1) {
                discard();
                return;
            }

            piercingIgnore.add(entity.getId());
        }

        handleDamageInvulnerability(entity);
        if (!getHitTrigger()) {
            if (damageEntity(entity)) {
                if (entity instanceof LivingEntity living) {
                    if (getOwner() != null) {
                        if (getOwner() instanceof AbstractPlant plant && plant.isTamed() && plant.getOwnerUUID() != null)
                            living.setLastHurtByPlayer(level().getPlayerByUUID(plant.getOwnerUUID()));
                        if (!entity.isAlive() && piercedAndKilled != null) piercedAndKilled.add(living);
                    }
                }
            }
            if (getPierceLevel() <= 0)
                setHitTrigger(true);
        }
    }

    protected boolean damageEntity(Entity entity) {
        return MobUtil.customHurt(entity, getDamageSource(), (float) getFinalDamage());
    }

    public void handleDamageInvulnerability(Entity entity) { }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        if (hasBlockCollision() && !getHitTrigger()) {
            super.onHitBlock(result);
            if (getPierceLevel() <= 0) setHitTrigger(true);
            resetPiercedEntities();
            Vec3 vec3 = result.getLocation().subtract(getX(), getY(), getZ());
            setDeltaMovement(vec3);
            Vec3 vec31 = vec3.normalize().scale(0.05F);
            setPosRaw(getX() - vec31.x, getY() - vec31.y, getZ() - vec31.z);
            setPierceLevel(0);
        }
    }

    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return FWProjectileUtil.getEntityHitResult(
                level(), this, startVec, endVec,
                getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()).inflate(0.75),
//                getBoundingBox().expandTowards(getDeltaMovement()).inflate(1),
                this::canHitEntity);
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity target) {
        return MobUtil.canHitTarget(getOwner(), target) &&
                (piercingIgnore == null || !piercingIgnore.contains(target.getId())) && !ignoredEntities.contains(target.getId()) &&
                super.canHitEntity(target);
    }

    public void doPostHurtEffects(LivingEntity target) {
        Entity entity = getEffectSource();
        DamageSource source = getDamageSource();

        for(MobEffectInstance mobeffectinstance : potion.getEffects()) {
            target.addEffect(new MobEffectInstance(mobeffectinstance.getEffect(), Math.max(mobeffectinstance.mapDuration((p_268168_)
                    -> p_268168_ / 8), 1), mobeffectinstance.getAmplifier(), mobeffectinstance.isAmbient(), mobeffectinstance.isVisible()), entity);
        }

        if (!effects.isEmpty())
            for(MobEffectInstance effectInstance : effects)
                target.addEffect(effectInstance, entity);

        if (source.is(FWDamageTypes.PLANT_BURN)) {
            target.setTicksFrozen(Math.max(target.getTicksFrozen() - 140, 0));
            target.removeEffect(FWEffects.CHILLED_EFFECT.get());
            target.removeEffect(FWEffects.FREEZE_EFFECT.get());
        }
        if (source.is(FWDamageTypes.PLANT_FREEZE)) {
            target.setTicksFrozen(Math.max(target.getTicksFrozen() + 140, 0));
            statusData(target).addBuff(new BuffStatusInstance(FWBuffStatuses.CHILLED.get(), 200, 1, false, false));
            FWSporeCompat.basicFreeze(target.blockPosition(), level(), 0.075F, 1.25);
        }
    }

    protected void splashDamage(EntityHitResult result) {
        if (getSplashRadius() > 0) {
            List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(getSplashRadius()), c -> MobUtil.canHitTarget(this, c));
            for (Mob mob : list)
                if (result == null || mob != result.getEntity())
                    MobUtil.customHurt(mob, getDamageSource(), getSplashDamage());
        }
    }

    public boolean renderProjectile() {
        var owner = getOwner();
        if (owner != null) {
//            return owner.distanceTo(this) > ((owner.getBbWidth() * 1.75) + (getBbWidth() * 1.5));
//            return !owner.getBoundingBox().intersects(getBoundingBox().expandTowards(getDeltaMovement()).inflate(0.25));
            return tickCount > 1 || owner.distanceToSqr(this) > 6.125;
//            return !owner.getBoundingBox().inflate(0.75).intersects(getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()));
//            return !owner.getBoundingBox().inflate(0.5).intersects(getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()).inflate(0.75));
        } else return true;
    }

    public void addProjectileToLevel() { level().addFreshEntity(this); }

    public <T extends AbstractPlantProjectile> T convertProjectile(EntityType<?> type) {
        if (isRemoved()) return null;
        else {
            T t = (T) type.create(level());
            if (t == null) return null;
            else {
                t.copyPosition(this);
                t.setRot(getYRot(), getXRot());
                t.setDeltaMovement(getDeltaMovement());
                if (hasCustomName()) {
                    t.setCustomName(getCustomName());
                    t.setCustomNameVisible(isCustomNameVisible());
                }
                t.setInvulnerable(isInvulnerable());
                t.setOwner(getOwner());
                t.setBaseDamage(getBaseDamage());
//                t.setDamageSourceRaw(getDamageSource());
//                t.setDamageType(getDamageType());
                t.setKnockback(getKnockback());
                t.setPierceLevel(getPierceLevel());
//                t.setHitTrigger(getHitTrigger());
                t.setHitTrigger(false);
//                t.setDespawnWhenDistant(isDespawnWhenDistant());
//                t.setDespawnDistance(getDespawnDistance());
                t.setSpawnPos(getSpawnPos());
//                t.setImpactSound(getImpactSound());
                t.setBlockCollision(hasBlockCollision());
                t.setEntityCollision(hasEntityCollision());
                t.setNoPhysics(isNoPhysics());

                t = extraData(t);

                level().addFreshEntity(t);
                if (isPassenger() && getVehicle() != null) {
                    stopRiding();
                    t.startRiding(getVehicle(), true);
                }

                discard();
                return t;
            }
        }
    }

    public <T extends AbstractPlantProjectile> T extraData(T type) { return type; }

    public static class Properties {
        private float drag = 0.99F;
        private float gravity = 0.05F;
        private double despawnDistance = 64;
        private boolean despawnWhenFar = true;
        private Function<AbstractPlantProjectile, ResourceKey<DamageType>> damageType = app -> FWDamageTypes.PLANT_NORMAL;
        private Function<AbstractPlantProjectile, Supplier<SoundEvent>> impactSound = app -> FWSounds.GENERIC_SPLAT;

        public float drag() { return drag; }
        public float gravity() { return gravity; }
        public double despawnDistance() { return despawnDistance; }
        public boolean despawnWhenFar() { return despawnWhenFar; }
        public ResourceKey<DamageType> damageType(AbstractPlantProjectile app) { return damageType.apply(app); }
        public SoundEvent impactSound(AbstractPlantProjectile app) { return impactSound.apply(app).get(); }

        public Properties setDrag(double d) { drag = (float) d; return this; }
        public Properties setGravity(double d) { gravity = (float) d; return this; }
        public Properties setDespawnDistance(double d) { despawnDistance = d; return this; }
        public Properties setDespawnWhenFar(boolean b) { despawnWhenFar = b; return this; }
        public Properties setDamageType(ResourceKey<DamageType> type) { return setDamageType(app -> type); }
        public Properties setDamageType(Function<AbstractPlantProjectile, ResourceKey<DamageType>> function) { damageType = function; return this; }
        public Properties setImpactSound(Supplier<SoundEvent> sound) { return setImpactSound(sound.get()); }
        public Properties setImpactSound(SoundEvent sound) { return setImpactSound(app -> () -> sound); }
        public Properties setImpactSound(Function<AbstractPlantProjectile, Supplier<SoundEvent>> function) { impactSound = function; return this; }
    }
}