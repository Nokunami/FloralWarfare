package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Predicate;

public class PlantHealingSunOrb extends AbstractSunOrb {
    private boolean healPercent;
    private double healAmount = 1;

    public PlantHealingSunOrb(EntityType<? extends AbstractSunOrb> type, Level level) { super(type, level); }

    public static void spawnSun(ServerLevel level, @NotNull Vec3 pos, boolean sunCostBased, double healAmount, int i) {
        spawnSun(level, null, pos, sunCostBased, healAmount, i);
    }
    public static void spawnSun(ServerLevel level, LivingEntity summoner, boolean sunCostBased, double healAmount, int count) {
        spawnSun(level, summoner, summoner.position(), sunCostBased, healAmount, count);
    }
    public static void spawnSun(ServerLevel level, LivingEntity summoner, Vec3 pos, boolean sunCostBased, double healAmount, int count) {
        PlantHealingSunOrb orb = new PlantHealingSunOrb(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), level);
        orb.setOrbProperties(summoner, pos, count);
        orb.launchSun(summoner, false);

        orb.shouldHealOnSunCost(sunCostBased);
        orb.setHealAmount(healAmount);
        level.addFreshEntity(orb);
    }

    // ----- [ DATA ]

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SunCostHealing", isCostBasedHealing());
        tag.putDouble("HealAmount", getHealAmount());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        shouldHealOnSunCost(tag.getBoolean("SunCostHealing"));
        setHealAmount(Math.max(tag.getDouble("HealAmount"), 0));
    }

    public void shouldHealOnSunCost(boolean a) { healPercent = a; }
    public boolean isCostBasedHealing() { return healPercent; }

    public void setHealAmount(double amount) { healAmount = amount; }
    public double getHealAmount() { return healAmount; }

    // ----- [ ENTITY LOGIC ]

    @Override protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) followingEntity = getNearestPlant(this, MAX_FOLLOW_DIST);
    }

    @Override protected boolean canMerge(AbstractSunOrb orb) { return orb.isAlive() && !this.is(orb) && super.canMerge(orb) && canMerge(orb, 0, orb.getCount()); }

    @Override public boolean shouldGravitateTowardsPlants() { return true; }

    @Override public AbstractPlant getNearestPlant(Entity entity, double dist) {
        List<AbstractPlant> plantList = level().getEntitiesOfClass(AbstractPlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        AbstractPlant plant = null;
        double d0 = -1.0D;
//        Predicate<LivingEntity> predicate = p -> MobUtil.isEntityHurt(p) && p != getCaster();
        Predicate<LivingEntity> predicate = p -> MobUtil.isEntityHurt(p) && p != getOwner();
        for(AbstractPlant abstractPlant : plantList) {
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
            if (plant.takeSunDelay == 0 && (plant != getOwner())) {
                if (isCostBasedHealing()) plant.heal((float) ((plant.getMaxHealth() / Math.max(plant.getSunCost(), 1)) * getHealAmount()));
                else plant.heal((float) getHealAmount());
                plant.takeSunDelay = 2;
                decrement(plant);
//                playSound(FWSounds.COLLECT_SUN_OLD.get(), 0.5F, 1 + random.nextFloat() * 0.2F);
                playSound(FWSounds.COLLECT_SUN.get(), 0.5F, 1 + random.nextFloat() * 0.2F);
            }
        }
    }

    @Override
    public AbstractSunOrb setupOrb(Entity summoner, Vec3 pos, int count) {
        PlantHealingSunOrb orb = new PlantHealingSunOrb(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), level());
        orb.setOrbProperties(summoner, pos, count);
        orb.launchSun(summoner, false);

//        orb.shouldHealOnSunCost(sunCostBased);
//        orb.setHealAmount(healAmount);
//        level().addFreshEntity(orb);
        return orb;
    }
}