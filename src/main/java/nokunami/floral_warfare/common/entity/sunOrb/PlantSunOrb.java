package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class PlantSunOrb extends AbstractSunOrb {
    @Nullable private UUID summonerUUID;
    @Nullable private Entity cachedSummoner;
    @Nullable private UUID requesterUUID;
    @Nullable private Entity cachedRequester;

    public PlantSunOrb(EntityType<? extends PlantSunOrb> type, Level level) { super(type, level); }

    public PlantSunOrb(Level level, Vec3 vec3, @Nullable LivingEntity summoner, @Nullable LivingEntity requester) {
        this(FWEntityTypes.PLANT_SUN.get(), level);
        double x = vec3.x;
        double y = vec3.y;
        double z = vec3.z;
        setPos(x, y, z);
        setYRot((float)(random.nextDouble() * 360.0D));
        setDeltaMovement((random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D, random.nextDouble() * 0.2D * 2.0D, (random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D);
        if (summoner != null) {
            summonerUUID = summoner.getUUID();
            cachedSummoner = summoner;
        }
        if (requester != null) {
            requesterUUID = requester.getUUID();
            cachedRequester = requester;
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (summonerUUID != null) tag.putUUID("Summoner", summonerUUID);
        if (requesterUUID != null) tag.putUUID("Requester", requesterUUID);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Summoner")) {
            summonerUUID = tag.getUUID("Summoner");
            cachedSummoner = null;
        }
        if (tag.hasUUID("Requester")) {
            requesterUUID = tag.getUUID("Requester");
            cachedRequester = null;
        }
    }

    protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) followingEntity = getNearestPlant(this, MAX_FOLLOW_DIST);
    }

    @Override
    public BasePlant getNearestPlant(Entity entity, double dist) {
        List<BasePlant> plantList = level().getEntitiesOfClass(BasePlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        BasePlant plant = null;
        double d0 = -1.0D;
        Predicate<LivingEntity> predicate = p -> p != getSummoner() && p == getRequester();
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

    @Nullable
    public Entity getSummoner() {
        if (cachedSummoner != null && !cachedSummoner.isRemoved()) {
            return cachedSummoner;
        } else if (summonerUUID != null && level() instanceof ServerLevel) {
            cachedSummoner = ((ServerLevel) level()).getEntity(summonerUUID);
            return cachedSummoner;
        } else {
            return null;
        }
    }

    @Nullable
    public Entity getRequester() {
        if (cachedRequester != null && !cachedRequester.isRemoved()) {
            return cachedRequester;
        } else if (requesterUUID != null && level() instanceof ServerLevel) {
            cachedRequester = ((ServerLevel) level()).getEntity(requesterUUID);
            return cachedRequester;
        } else {
            return null;
        }
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, LivingEntity summoner, LivingEntity requester) {
        level.addFreshEntity(new PlantSunOrb(level, pos, summoner, requester));
    }

    @Override
    public void plantTouch(@NotNull BasePlant plant) {
        if (!level().isClientSide) {
            if (plant instanceof ISolarPower solarPower) {
                if (plant.takeSunDelay == 0 && (getSummoner() != null && plant != getSummoner() && plant == getRequester())) {
                    plant.takeSunDelay = 2;
                    plant.take(this, count);
                    --count;
                    solarPower.setSolarBank(solarPower.getSolarBank() + 1);
                    if (count == 0) discard();
                    playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
                }
            }
        }
    }

    @Override public boolean shouldGravitateTowardsPlants() { return true; }
}