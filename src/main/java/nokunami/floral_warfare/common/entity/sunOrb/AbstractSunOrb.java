package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import nokunami.floral_warfare.api.common.IPlantConsumable;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Predicate;

public abstract class AbstractSunOrb extends Entity implements IPlantConsumable {
    protected static final EntityDataAccessor<Integer> COUNT = SynchedEntityData.defineId(AbstractSunOrb.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> MERGE = SynchedEntityData.defineId(AbstractSunOrb.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(AbstractSunOrb.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> CAN_MERGE = SynchedEntityData.defineId(AbstractSunOrb.class, EntityDataSerializers.BOOLEAN);
    protected static final int LIFETIME = 200;
    protected static final int TIMEOUT_LIMIT = 200;
    protected static final int ENTITY_SCAN_PERIOD = 20;
    protected static final int MAX_FOLLOW_DIST = 16;
    protected static final double MERGE_DISTANCE = 0.5D;
    protected int age;
    protected int timeout;
    protected int health = 5;
    protected Entity followingEntity;

    public AbstractSunOrb(EntityType<? extends AbstractSunOrb> type, Level level) { super(type, level); }

    @Override protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

    public void launchSun(Entity entity, boolean randomY) {
        if (randomY || entity == null) setYRot((float)(random.nextDouble() * 360));
        else setYRot(entity.getYRot());
        setDeltaMovement((random.nextDouble() * 0.2 - 0.1) * 2, /*random.nextDouble() * 0.4 * 2*/ 0.15, (random.nextDouble() * 0.2 - 0.1) * 2);
    }

    public void setOrbProperties(Entity entity, Vec3 vec3, int i) {
        setOwner(entity);
        setPos(vec3);
        setCount(i);
    }

    // ----- [ DATA ]

    @Override protected void defineSynchedData() {
        entityData.define(COUNT, 1);
        entityData.define(MERGE, -1);
        entityData.define(OWNER, -1);
        entityData.define(CAN_MERGE, true);
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (COUNT.equals(key)) refreshDimensions();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putShort("Health", (short) health);
        tag.putShort("Age", (short) age);
        tag.putInt("SunCount", getCount());
        tag.putInt("Owner", getOwnerId());
        tag.putInt("MergeEntityId", getMergeId());
        tag.putBoolean("CanMerge", canMergeWithOther());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        health = tag.getShort("Health");
        age = tag.getShort("Age");
        setCount(tag.getInt("SunCount"));
        setOwnerId(tag.getInt("Owner"));
        setMergeId(tag.getInt("MergeEntityId"));
        setMergeWithOther(tag.getBoolean("CanMerge"));
    }

    public int getCount() { return entityData.get(COUNT); }
    public void setCount(int i) { entityData.set(COUNT, Math.max(i, 1)); }
    public void setRawCount(int i) { entityData.set(COUNT, i); }
    public void decrement(LivingEntity entity) {
        entity.take(this, 1);
//        if (/*entity instanceof Player player && */level() instanceof ServerLevel level) {
//            level.getChunkSource().broadcast(this, new ClientboundTakeItemEntityPacket(getId(), entity.getId(), 1));
//        }
//        FWNet.sentToTrackingEntityAndPlayer(entity, new HandleTakeSunS2CPacket(entity.getId(), getId(), getCount()));
        setRawCount(getCount() - 1);
        playDecrementSound();
        if (getCount() == 0) discard();
    }

    public int getMergeId() { return entityData.get(MERGE); }
    public void setMergeId(int i) { entityData.set(MERGE, i); }
    public Entity getMerge() { return level().getEntity(getMergeId()); }

    public int getOwnerId() { return entityData.get(OWNER); }
    public void setOwnerId(int i) { entityData.set(OWNER, i); }
    public Entity getOwner() { return level().getEntity(getOwnerId()); }
    public void setOwner(Entity entity) { if (entity != null) setOwnerId(entity.getId()); }

    public boolean canMergeWithOther() { return entityData.get(CAN_MERGE); }
    public void setMergeWithOther(boolean i) { entityData.set(CAN_MERGE, i); }

    // ----- [ ENTITY LOGIC ]

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        float size = 0.25F * Math.min(getCount(), 5);
        return EntityDimensions.scalable(size, size);
    }

    @Override
    public void tick() {
        super.tick();
        movementPhysics();
        if (tickCount % ENTITY_SCAN_PERIOD == 1) {
            scanForEntities();
            if (canMergeWithOther()) scanForMerge();
        }
        if (followingEntity != null && (followingEntity.isSpectator() || !followingEntity.isAlive())) followingEntity = null;
        despawnTick();
    }

    protected abstract void scanForEntities();

    protected void scanForMerge() {
        if (level() instanceof ServerLevel) {
            for(AbstractSunOrb orb : level().getEntitiesOfClass(AbstractSunOrb.class, getBoundingBox().inflate(MERGE_DISTANCE), this::canMerge)) {
                merge(orb);
            }
        }
        List<AbstractSunOrb> list = level().getEntitiesOfClass(AbstractSunOrb.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST), this::gravitateTowardsMerge);
        for (AbstractSunOrb orb : list) {
            if (getMerge() == null) {
                setMergeId(orb.getId());
                break;
            }
        }
        if (getMerge() != null && distanceTo(getMerge()) < MERGE_DISTANCE) {
            setMergeId(-1);
        }
    }

//    protected boolean canMerge(AbstractSunOrb orb) { return (getCaster() != null ? getCaster() != orb.getCaster() : getCaster() == null); }
    protected boolean canMerge(AbstractSunOrb orb) { return (getOwner() != null ? getOwner() != orb.getOwner() : getOwner() == null); }

    protected boolean canMerge(AbstractSunOrb orb, int amount, int other) {
        return getCount() == other && other < 4 && getCount() < 4;
    }

    protected boolean gravitateTowardsMerge(AbstractSunOrb orb) {
        return distanceTo(orb) > MERGE_DISTANCE && canMerge(orb) && canMerge(orb, 0, orb.getCount());
    }

//    protected boolean tryMergeToExisting(ServerLevel level, Vec3 pos, int amount) {
//        AABB aabb = AABB.ofSize(pos, 1, 1, 1);
//        int i = level.getRandom().nextInt(40);
//        List<AbstractSunOrb> list = level.getEntities(EntityTypeTest.forClass(AbstractSunOrb.class), aabb, (orb) -> canMerge(orb, i, amount));
//        if (!list.isEmpty()) {
//            AbstractSunOrb orb = list.get(0);
//            orb.setCount(orb.getCount() + 1);
//            orb.age = 0;
//            return true;
//        } else {
//            return false;
//        }
//    }

    protected void merge(AbstractSunOrb orb) {
        setCount(getCount() + orb.getCount());
        age = Math.min(age, orb.age);
        setMergeId(-1);
        orb.discard();
    }

    protected void movementPhysics() {
        xo = getX();
        yo = getY();
        zo = getZ();
        setDeltaMovement(getDeltaMovement().add(0.0D, -0.003D, 0.0D));

        if (!level().noCollision(getBoundingBox())) {
            moveTowardsClosestSpace(getX(), (getBoundingBox().minY + getBoundingBox().maxY) / 2.0D, getZ());
        }

        if (followingEntity != null) {
            Vec3 vec3 = new Vec3(followingEntity.getX() - getX(), followingEntity.getY() + (double)followingEntity.getEyeHeight() / 2.0D - getY(), followingEntity.getZ() - getZ());
            double d0 = vec3.lengthSqr();
            if (d0 < 64.0D) {
                double d1 = 1.0D - Math.sqrt(d0) / MAX_FOLLOW_DIST;
                setDeltaMovement(getDeltaMovement().add(vec3.normalize().scale(d1 * d1 * 0.1D)));
            }
        }
        if (getMerge() != null) {
            Vec3 vec3 = new Vec3(getMerge().getX() - getX(), getMerge().getY() + (double)getMerge().getEyeHeight() / 2 - getY(), getMerge().getZ() - getZ());
            double d0 = vec3.lengthSqr();
            if (d0 < 64.0D) {
                double d1 = 1.0D - Math.sqrt(d0) / MAX_FOLLOW_DIST;
                setDeltaMovement(getDeltaMovement().add(vec3.normalize().scale(d1 * d1 * 0.01D)));
            }
        }

        move(MoverType.SELF, getDeltaMovement());
        float f = 0.99F;
        if (onGround()) {
            BlockPos pos = getBlockPosBelowThatAffectsMyMovement();
            f = level().getBlockState(pos).getFriction(level(), pos, this) * 0.98F /*0.25F*/;
        }

        setDeltaMovement(getDeltaMovement().multiply(f, 0.98D, f));
        if (onGround()) setDeltaMovement(getDeltaMovement().multiply(1.0D, -0.9D, 1.0D));
    }

    protected void despawnTick() {
        if (followingEntity == null || timeout >= TIMEOUT_LIMIT) {
            ++age;
        } else if (followingEntity.distanceTo(this) > 4) {
            ++timeout;
        }
        if (age >= LIFETIME * getCount()) discard();
    }

    public boolean shouldGravitateTowardsPlants() { return false; }

    protected @NotNull BlockPos getBlockPosBelowThatAffectsMyMovement() { return getOnPos(0.999999F /*0.5F*/); }

    public AbstractPlant getNearestPlant(Entity entity, double dist) {
        List<BasePlant> plantList = level().getEntitiesOfClass(BasePlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        BasePlant plant = null;
        double d0 = -1.0D;
        Predicate<LivingEntity> predicate = MobUtil::isEntityHurt;
        for(BasePlant abstractPlant : plantList) {
            if (predicate.test(abstractPlant)) {
                double d1 = abstractPlant.distanceToSqr(entity.getX(), entity.getY(), entity.getZ());
                if ((dist < 0.0D || d1 < dist * dist) && (d0 == -1.0D || d1 < d0)) {
                    d0 = d1;
                    plant = abstractPlant;
                }
            }
        }
        return plant;
    }

    @Override protected void doWaterSplashEffect() { }
    @Override public boolean hurt(@NotNull DamageSource source, float pAmount) { return false; }
    @Override public boolean isAttackable() { return false; }
    @Override public @NotNull SoundSource getSoundSource() { return SoundSource.AMBIENT; }

    public void plantTouch(@NotNull AbstractPlant plant) { }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    public AbstractSunOrb setupOrb(Entity summoner, Vec3 pos, int count) { return this; }

    protected void playDecrementSound() {
        playSound(FWSounds.COLLECT_SUN.get(), 1, (1 - Mth.clamp((getCount() - 1) * 0.1F, 0, 0.75F)) + random.nextFloat() * 0.2F);
    }
}