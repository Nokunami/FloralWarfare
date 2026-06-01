package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class PlantSunOrb extends AbstractSunOrb {
    @Nullable private UUID requesterUUID;
    @Nullable private Entity cachedRequester;

    public PlantSunOrb(EntityType<? extends PlantSunOrb> type, Level level) { super(type, level); }

    public static void spawnSun(ServerLevel level, @NotNull Vec3 pos, LivingEntity summoner, LivingEntity requester, int i) {
        PlantSunOrb orb = new PlantSunOrb(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), level);
        orb.setPos(pos.x(), pos.y(), pos.z());
        orb.setYRot((float)(orb.random.nextDouble() * 360));
        orb.setDeltaMovement((orb.random.nextDouble() * 0.2 - 0.1) * 2, orb.random.nextDouble() * 0.2 * 2, (orb.random.nextDouble() * 0.2 - 0.1) * 2);
        orb.setCount(i);
//        if (summoner != null) orb.setCaster(summoner);
        if (summoner != null) orb.setOwnerId(summoner.getId());
        if (requester != null) orb.setRequester(requester);
        level.addFreshEntity(orb);
    }

    // ----- [ DATA ]

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (getRequesterUUID() != null) tag.putUUID("Requester", getRequesterUUID());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Requester")) {
            setRequesterUUID(tag.getUUID("Requester"));
            setRequester(null);
        }
    }

    public @Nullable UUID getRequesterUUID() { return requesterUUID; }
    public void setRequesterUUID(@Nullable UUID uuid) { requesterUUID = uuid; }
    @Nullable public Entity getRequester() {
        if (cachedRequester != null && !cachedRequester.isRemoved()) {
            return cachedRequester;
        } else if (getRequesterUUID() != null && level() instanceof ServerLevel) {
            cachedRequester = ((ServerLevel) level()).getEntity(getRequesterUUID());
            return cachedRequester;
        } else {
            return null;
        }
    }
    public void setRequester(Entity entity) { cachedRequester = entity; }

    // ----- [ ENTITY LOGIC ]

    @Override protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) followingEntity = getNearestPlant(this, MAX_FOLLOW_DIST);
    }

    @Override protected boolean canMerge(AbstractSunOrb orb) { return orb.isAlive() && !this.is(orb) && super.canMerge(orb) && canMerge(orb, 0, orb.getCount()); }

    @Override public boolean shouldGravitateTowardsPlants() { return true; }

    @Override public BasePlant getNearestPlant(Entity entity, double dist) {
        List<BasePlant> plantList = level().getEntitiesOfClass(BasePlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        BasePlant plant = null;
        double d0 = -1.0D;
//        Predicate<LivingEntity> predicate = p -> p != getCaster() && p == getRequester();
        Predicate<LivingEntity> predicate = p -> p != getOwner() && p == getRequester();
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

    @Override public void plantTouch(@NotNull AbstractPlant plant) {
        if (!level().isClientSide) {
            if (plant instanceof ISolarPower solarPower) {
//                if (plant.takeSunDelay == 0 && (getCaster() != null && plant != getCaster() && plant == getRequester())) {
                if (plant.takeSunDelay == 0 && (getOwner() != null && plant != getOwner() && plant == getRequester())) {
                    plant.takeSunDelay = 2;
                    plant.take(this, 1);
//                    solarPower.setSolarBank(solarPower.getSolarBank() + getCount());
                    solarPower.getBank().addSolarBank(getCount());
                    decrement(plant);
                    playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
                }
            }
        }
    }
}