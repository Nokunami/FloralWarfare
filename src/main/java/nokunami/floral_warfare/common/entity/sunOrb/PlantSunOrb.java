package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

import static nokunami.floral_warfare.api.util.MobUtil.isRequestingSun;
import static nokunami.floral_warfare.api.util.MobUtil.isValidSunCollector;

public class PlantSunOrb extends AbstractSunOrb {
    protected static final EntityDataAccessor<Optional<UUID>> REQUESTER_UUID = SynchedEntityData.defineId(PlantSunOrb.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Integer> REQUESTER_ID = SynchedEntityData.defineId(PlantSunOrb.class, EntityDataSerializers.INT);
    private int requesterID;
    @Nullable private UUID requesterUUID;
    @Nullable private Entity cachedRequester;
//    Predicate<LivingEntity> requesterPredicate = p -> p != getOwner() && p == getRequester();
//    Predicate<LivingEntity> requesterPredicate = p -> p != getOwner() && isRequestingSun(p);
    Predicate<LivingEntity> requesterPredicate = p -> p != getOwner()
        && (getRequester() != null && isRequestingSun(p) || p.getId() == getRequesterID());

    public PlantSunOrb(EntityType<? extends PlantSunOrb> type, Level level) { super(type, level); }

//    public static void spawnSun(ServerLevel level, LivingEntity summoner, LivingEntity requester, int i) {
//        spawnSun(level, summoner, summoner.position(), requester, i);
//    }
//    public static void spawnSun(ServerLevel level, Vec3 pos, LivingEntity requester, int i) {
//        spawnSun(level, null, pos, requester, i);
//    }
//    public static void spawnSun(ServerLevel level, LivingEntity summoner, Vec3 pos, LivingEntity requester, int count) {
//        PlantSunOrb orb = new PlantSunOrb(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), level);
//        orb.setOrbProperties(summoner, pos, count);
//        orb.launchSun(summoner, false);
//
//        level.addFreshEntity(orb);
//    }

    // ----- [ DATA ]


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(REQUESTER_UUID, Optional.empty());
        entityData.define(REQUESTER_ID, 0);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (getRequesterUUID() != null) tag.putUUID("Requester", getRequesterUUID());
        setRequesterID(tag.getInt("RequesterID"));
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Requester"))
            setRequesterUUID(tag.getUUID("Requester"));
        setRequesterID(tag.getInt("RequesterID"));
    }

//    public @Nullable UUID getRequesterUUID() { return requesterUUID; }
//    public void setRequesterUUID(@Nullable UUID uuid) { requesterUUID = uuid; }
//    @Nullable public EntityInteractIds getRequester() {
//        if (cachedRequester != null && !cachedRequester.isRemoved()) {
//            return cachedRequester;
//        } else if (getRequesterUUID() != null && level() instanceof ServerLevel serverLevel) {
//            cachedRequester = serverLevel.getEntity(getRequesterUUID());
//            return cachedRequester;
//        } else return level().getEntity(requesterID);
//    }
//    public void setRequester(EntityInteractIds entity) {
//        cachedRequester = entity;
//        requesterID = entity.getId();
//    }

    public @Nullable UUID getRequesterUUID() { return entityData.get(REQUESTER_UUID).orElse(null); }
    public void setRequesterUUID(@Nullable UUID uuid) { entityData.set(REQUESTER_UUID, Optional.ofNullable(uuid)); }

    public int getRequesterID() { return entityData.get(REQUESTER_ID); }
    public void setRequesterID(int i) { entityData.set(REQUESTER_ID, i); }

    @Nullable public Entity getRequester() {
        return level() instanceof ServerLevel sl && getRequesterUUID() != null ? sl.getEntity(getRequesterUUID()) : level().getEntity(getRequesterID());
    }
    public void setRequester(Entity entity) {
        setRequesterUUID(entity.getUUID());
        setRequesterID(entity.getId());
    }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tick() {
        var req = getRequester();
        if (!level().isClientSide() && req != null) {
            if (req.getId() != getRequesterID())
                setRequesterID(req.getId());
        }
        super.tick();
    }

    @Override protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64) followingEntity = getNearestPlant(this, MAX_FOLLOW_DIST);
    }

    @Override protected boolean canMerge(AbstractSunOrb orb) { return orb.isAlive() && !this.is(orb) && super.canMerge(orb) && canMerge(orb, 0, orb.getCount()); }

    @Override public boolean shouldGravitateTowardsPlants() { return true; }

    @Override public AbstractPlant getNearestPlant(Entity entity, double dist) {
        List<AbstractPlant> plantList = level().getEntitiesOfClass(AbstractPlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        AbstractPlant plant = null;
        double d0 = -1;
        for(AbstractPlant abstractPlant : plantList) {
            if (requesterPredicate.test(abstractPlant)) {
                double d1 = abstractPlant.distanceToSqr(entity.getX(), entity.getY(), entity.getZ());
                if ((dist < 0 || d1 < dist * dist) && (d0 == -1 || d1 < d0)) {
                    d0 = d1;
                    plant = abstractPlant;
                }
            }
        }
        return plant;
    }

    @Override public void plantTouch(@NotNull AbstractPlant plant) {
        if (!level().isClientSide) {
            if (plant instanceof ISolarPower solarPower) {
//                if (plant.takeSunDelay == 0 && (getOwner() != null && plant != getOwner() && plant == getRequester())) {
                if (plant.takeSunDelay == 0 && (getOwner() != null && plant != getOwner() && isValidSunCollector(plant))) {
                    plant.takeSunDelay = 2;
                    plant.take(this, 1);
                    solarPower.getBank().addSolarBank(1);
                    decrement(plant);
//                    playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
                }
            }
        }
    }

    @Override
    public AbstractSunOrb setupOrb(Entity summoner, Vec3 pos, int count) {
        PlantSunOrb orb = new PlantSunOrb(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), level());
        orb.setOrbProperties(summoner, pos, count);
        orb.launchSun(summoner, false);

//        orb.setRequester(requester);
//        level().addFreshEntity(orb);
        return orb;
    }
}