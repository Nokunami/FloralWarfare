package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class PlantHealingSunOrb extends AbstractSunOrb {
    @Nullable
    private UUID summonerUUID;
    @Nullable
    private Entity cachedSummoner;
    private boolean healPercent;
    private double healAmount = 1;

    public PlantHealingSunOrb(EntityType<? extends PlantHealingSunOrb> type, Level level) {
        super(type, level);
    }

    public PlantHealingSunOrb(Level level, Vec3 vec3, @Nullable LivingEntity summoner, boolean percentageBased, double amount) {
        this(FWEntityTypes.PLANT_HEALING_SUN.get(), level);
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
        shouldHealOnSunCost(percentageBased);
        setHealAmount(amount);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (summonerUUID != null) {
            tag.putUUID("Summoner", summonerUUID);
        }
        tag.putBoolean("SunCostHealing", isSunCostBasedHealing());
        tag.putDouble("HealAmount", getHealAmount());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Summoner")) {
            summonerUUID = tag.getUUID("Summoner");
            cachedSummoner = null;
        }
        shouldHealOnSunCost(tag.getBoolean("SunCostHealing"));
        setHealAmount(Math.max(tag.getDouble("HealAmount"), 0));
    }

    protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) followingEntity = getNearestPlant(this, MAX_FOLLOW_DIST);
    }

    @Override
    public BasePlant getNearestPlant(Entity entity, double dist) {
        List<BasePlant> plantList = level().getEntitiesOfClass(BasePlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        BasePlant plant = null;
        double d0 = -1.0D;
        Predicate<LivingEntity> predicate = p -> MobUtil.isEntityHurt(p) && p != getSummoner();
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

    public void shouldHealOnSunCost(boolean a) { healPercent = a; }
    public boolean isSunCostBasedHealing() { return healPercent; }

    public void setHealAmount(double amount) { healAmount = amount; }
    public double getHealAmount() { return healAmount; }

    public static void spawnSun(ServerLevel level, Vec3 pos) {
        spawnSun(level, pos, null, true, 1);
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, LivingEntity summoner) {
        level.addFreshEntity(new PlantHealingSunOrb(level, pos, summoner, false, 1));
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, double amount) {
        level.addFreshEntity(new PlantHealingSunOrb(level, pos, null, false, amount));
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, boolean sunCostBased, double amount) {
        level.addFreshEntity(new PlantHealingSunOrb(level, pos, null, sunCostBased, amount));
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, LivingEntity summoner, double amount) {
        level.addFreshEntity(new PlantHealingSunOrb(level, pos, summoner, false, amount));
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, LivingEntity summoner, boolean sunCostBased, double amount) {
        level.addFreshEntity(new PlantHealingSunOrb(level, pos, summoner, sunCostBased, amount));
    }

    public void plantTouch(@NotNull BasePlant plant) {
        if (!level().isClientSide) {
            if (plant.takeSunDelay == 0 && MobUtil.isEntityHurt(plant) && (plant != getSummoner())) {
                if (isSunCostBasedHealing()) {
                    plant.heal((float) ((plant.getMaxHealth() / Math.max(plant.getSunCost(), 1)) * getHealAmount()));
                } else {
                    plant.heal((float) getHealAmount());
                }
                plant.takeSunDelay = 2;
                plant.take(this, count);
                --count;
                if (count == 0) discard();
                playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
            }
        }/* else {
            ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.HAPPY_VILLAGER, plant, UniformInt.of(3, 5));
        }*/
    }

    @Override public boolean shouldGravitateTowardsPlants() { return true; }
}