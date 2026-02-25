package nokunami.floral_warfare.common.entity.projectile;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;

public class BasePlantProjectile extends Projectile {
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> KNOCKBACK = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> PIERCE_LEVEL = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> HIT_TRIGGER = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> SPAWN_POS_X = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPAWN_POS_Y = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> SPAWN_POS_Z = SynchedEntityData.defineId(BasePlantProjectile.class, EntityDataSerializers.FLOAT);
    public Potion potion = Potions.EMPTY;
    public final Set<MobEffectInstance> effects = Sets.newHashSet();
    private DamageSource damageSource = damageSources().source(FWDamageTypes.APPEASE, getOwner());
    private SoundEvent soundEvent = FWSounds.GENERIC_SPLAT.get();
    @Nullable
    public IntOpenHashSet piercingIgnore = new IntOpenHashSet(5);
    @Nullable
    public List<Entity> piercedAndKilled = Lists.newArrayListWithCapacity(5);
    public final IntOpenHashSet ignoredEntities = new IntOpenHashSet();
    private boolean entityCollision = true;
    private boolean blockCollision = true;
    public boolean despawnWhenDistant = true;
    public double despawnDist = 32;
    public boolean inGround;
    public BlockState lastState;
    public int inGroundTime;

    public BasePlantProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected BasePlantProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        setPos(pX, pY, pZ);
    }

    public BasePlantProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        setOwner(shooter);
    }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset) {
        shootStraightProjectile(shooter, velocity, yOffset, 1);
    }

    public void shootStraightProjectile(Entity shooter, float velocity, double yOffset, double zOffset) {
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(zOffset));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = -0.25;
        float speed = 1;

        if (shooter instanceof BasePlant plant) {
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) > Mth.square(3))
                speed += Math.min(plant.distanceTo(plant.getTarget()) / 4, 1);

            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1)) {
                scale = -1;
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

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 3) makeParticles();
        super.handleEntityEvent(pId);
    }

    public void sendParticlesEvent() { level().broadcastEntityEvent(this, (byte) 3); }

    @Override
    protected void defineSynchedData() {
        entityData.define(DAMAGE, 0F);
        entityData.define(KNOCKBACK, 0);
        entityData.define(PIERCE_LEVEL, 0);
        entityData.define(HIT_TRIGGER, false);
        entityData.define(SPAWN_POS_X, 0F);
        entityData.define(SPAWN_POS_Y, 0F);
        entityData.define(SPAWN_POS_Z, 0F);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putDouble("Damage", getBaseDamage());
        tag.putInt("Knockback", getKnockback());
        tag.putInt("Pierce", getPierceLevel());
        tag.putBoolean("HitTriggered", getHitTrigger());
        tag.putFloat("SpawnPosX", (float) getSpawnPos().x);
        tag.putFloat("SpawnPosY", (float) getSpawnPos().y);
        tag.putFloat("SpawnPosZ", (float) getSpawnPos().z);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setBaseDamage(tag.getDouble("Damage"));
        setKnockback(tag.getInt("Knockback"));
        setPierceLevel(tag.getInt("Pierce"));
        setHitTrigger(tag.getBoolean("HitTriggered"));
        float tX = tag.getFloat("SpawnPosX");
        float tY = tag.getInt("SpawnPosY");
        float tZ = tag.getInt("SpawnPosZ");
        setSpawnPos(new Vec3(tX, tY, tZ));
    }

    public void setBaseDamage(double damage) { entityData.set(DAMAGE, (float) damage); }
    public double getBaseDamage() { return entityData.get(DAMAGE); }

    public void setDamageSource(ResourceKey<DamageType> source, Entity entity) {
        damageSource = level().damageSources().source(source, entity);
    }
    public void setDamageSource(ResourceKey<DamageType> source) {
        damageSource = level().damageSources().source(source, getBackupOwner());
    }

    public DamageSource getDamageSource() { return damageSource; }

    public void setKnockback(int knockback) { entityData.set(KNOCKBACK, knockback); }
    public int getKnockback() { return entityData.get(KNOCKBACK); }

    public int getPierceLevel() { return entityData.get(PIERCE_LEVEL); }
    public void setPierceLevel(int pierce) { entityData.set(PIERCE_LEVEL, pierce); }

    public boolean getHitTrigger() { return entityData.get(HIT_TRIGGER); }
    public void setHitTrigger(boolean trigger) { entityData.set(HIT_TRIGGER, trigger); }

    public Vec3 getSpawnPos() { return new Vec3(entityData.get(SPAWN_POS_X), entityData.get(SPAWN_POS_Y), entityData.get(SPAWN_POS_Z)); }
    public void setSpawnPos(Vec3 pos) {
        entityData.set(SPAWN_POS_X, (float) pos.x);
        entityData.set(SPAWN_POS_Y, (float) pos.y);
        entityData.set(SPAWN_POS_Z, (float) pos.z);
    }

    public SoundEvent getImpactSound() { return soundEvent; }
    public void setImpactSound(SoundEvent pSoundEvent) { soundEvent = pSoundEvent; }

    public boolean isDespawnWhenDistant() { return despawnWhenDistant; }
    public void shouldDespawnWhenDistant(boolean despawn, double despawnDistance) {
        despawnWhenDistant = despawn;
        despawnDist = despawnDistance;
    }
    public double getDespawnDistance() { return despawnDist; }

    public boolean hasBlockCollision() { return blockCollision; }
    public void setBlockCollision(boolean collision) { blockCollision = collision; }

    public boolean hasEntityCollision() { return entityCollision; }
    public void setEntityCollision(boolean collision) { entityCollision = collision; }

    public boolean isNoPhysics() { return noPhysics; }
    public void setNoPhysics(boolean tooClose) { noPhysics = tooClose; }

    public boolean isAttackable() { return false; }

    public Entity getBackupOwner() {
        Entity entity = getOwner();
        if (entity == null) entity = this;

        else if (entity instanceof LivingEntity l)
            l.setLastHurtMob(getOwner());

        return entity;
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        double d0 = getBoundingBox().getSize() * 10.0D;
        if (Double.isNaN(d0)) {
            d0 = 1.0D;
        }

        d0 *= 64.0D * getViewScale();
        return pDistance < d0 * d0;
//        return true;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();

        Vec3 vec32 = position();
        Vec3 vec33 = vec32.add(vec3);
        HitResult result = level().clip(new ClipContext(vec32, vec33, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        while(!isRemoved()) {
            EntityHitResult entityResult = findHitEntity(vec32, vec33);
            if (entityResult != null) result = entityResult;

            if (result != null && result.getType() == HitResult.Type.ENTITY) {
                Entity entity = ((EntityHitResult) result).getEntity();
                if ((entity instanceof Player && getBackupOwner() instanceof Player && !((Player) getBackupOwner()).canHarmPlayer((Player)entity)) || !hasEntityCollision()) {
                    result = null;
                    entityResult = null;
                }
            }

            if (result != null && result.getType() != HitResult.Type.MISS && (!isNoPhysics())) {
                switch (ForgeEventFactory.onProjectileImpactResult(this, result)) {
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
                        setPierceLevel((byte) 0);
                    case DEFAULT:
                        onHit(result);
                        hasImpulse = true;
                        break;
                }
            }

            if (entityResult == null || getPierceLevel() <= 0) break;
            result = null;
        }
        if (isRemoved()) return;
        tickDespawn();
        super.tick();
    }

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

    public void tickDespawn() {
        if (isDespawnWhenDistant() && (tickCount >= 600 || MobUtil.projectileDespawnAnd(getOwner(), this, getDespawnDistance()))) {
            sendParticlesEvent();
            discard();
        }
        if (getHitTrigger()) {
            sendParticlesEvent();
            discard();
        }
    }

    private void resetPiercedEntities() {
        if (piercedAndKilled != null)
            piercedAndKilled.clear();

        if (piercingIgnore != null)
            piercingIgnore.clear();
    }

    public void makeParticles() {
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        Entity entity = result.getEntity();
        if (getPierceLevel() > 0 && piercingIgnore != null) {
            if (piercingIgnore.size() >= getPierceLevel() + 1) {
                setHitTrigger(true);
                return;
            }
            piercingIgnore.add(entity.getId());
        }

        if (entity.hurt(getDamageSource(), (float) getBaseDamage())) {
            if (entity instanceof LivingEntity livingentity) {
                doPostHurtEffects(livingentity);
//                if (getBackupOwner() != null) {
//                    if (getBackupOwner() instanceof AbstractPlant plant && plant.isTamed() && plant.getOwnerUUID() != null) {
//                        livingentity.setLastHurtByPlayer(level().getPlayerByUUID(plant.getOwnerUUID()));
//                    }
//                }
                if (!entity.isAlive() && piercedAndKilled != null) piercedAndKilled.add(livingentity);
            }
            if (getPierceLevel() <= 0) setHitTrigger(true);
        }
        playSound(getImpactSound(), 1.0F, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
    }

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
            playSound(getImpactSound(), 1.0F, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
            setPierceLevel((byte) 0);
        }
    }

    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(level(), this, startVec, endVec, getBoundingBox().inflate(1).expandTowards(getDeltaMovement()).inflate(1), this::canHitEntity);
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity target) {
        return MobUtil.canHitTarget(getOwner(), target) &&
                (piercingIgnore == null || !piercingIgnore.contains(target.getId())) && !ignoredEntities.contains(target.getId()) &&
                super.canHitEntity(target);
    }

    protected void doPostHurtEffects(LivingEntity pLiving) {
        Entity entity = getEffectSource();

        for(MobEffectInstance mobeffectinstance : potion.getEffects()) {
            pLiving.addEffect(new MobEffectInstance(mobeffectinstance.getEffect(), Math.max(mobeffectinstance.mapDuration((p_268168_)
                    -> p_268168_ / 8), 1), mobeffectinstance.getAmplifier(), mobeffectinstance.isAmbient(), mobeffectinstance.isVisible()), entity);
        }

        if (!effects.isEmpty()) {
            for(MobEffectInstance mobeffectinstance1 : effects) {
                pLiving.addEffect(mobeffectinstance1, entity);
            }
        }
    }
}
