package nokunami.floral_warfare.api.common;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ai.IBeneficialTargeting;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import java.util.function.Consumer;
import java.util.function.Supplier;

import static nokunami.floral_warfare.api.util.MobUtil.isRequestingSun;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SunSpawner {
    Supplier<? extends EntityType<? extends AbstractSunOrb>> sun = FWEntityTypes.Misc.SUN_ORB;
    Entity source;
    Level level;
    Vec3 pos;
    int count;
    boolean shouldDeductSolarBank = true;
    boolean bankBaseSunCount = false;
    Vec3 particlePos = null;

    public static SunSpawner spawnSun(Entity entity, Level level, int sunCount) {
        return spawnSun(entity, level, entity.position(), sunCount);
    }
    public static SunSpawner spawnSun(Entity entity, Level level, Vec3 position, int sunCount) {
        return new SunSpawner(entity, level, position, sunCount);
    }

    public SunSpawner(Entity entity, Level level, Vec3 position, int sunCount) {
        source = entity;
        this.level = level;
        pos = position;
        count = sunCount;
    }

    public static SunSpawner spawnSun(Entity entity, Vec3 position, int sunCount) {
        return new SunSpawner(FWEntityTypes.Misc.SUN_ORB, entity, position, sunCount);
    }

    public static SunSpawner spawnSun(Supplier<? extends EntityType<? extends AbstractSunOrb>> orb, Entity entity, Vec3 position, int sunCount) {
        return new SunSpawner(orb, entity, position, sunCount);
    }

    public SunSpawner(Supplier<? extends EntityType<? extends AbstractSunOrb>> orb, Entity entity, Vec3 position, int sunCount) {
        sun = orb;
        source = entity;
        level = entity.level();
        pos = position;
        count = sunCount;
    }

    public SunSpawner setSun(Supplier<? extends EntityType<? extends AbstractSunOrb>> set, boolean should) { if (should) setSun(set); return this; }
    public SunSpawner setSun(Supplier<? extends EntityType<? extends AbstractSunOrb>> set) { sun = set; return this; }
    public SunSpawner bankBaseCount(boolean set) { bankBaseSunCount = set; return this; }
    public SunSpawner particlePos(Vec3 pos) { particlePos = pos; return this; }

    public SunSpawner deductSolarBank(boolean deduct) { shouldDeductSolarBank = deduct; return this; }

    public void spawnSun() { spawnSun(null); }
    public void spawnSun(Consumer<AbstractSunOrb> consumer) {
        if (!level.isClientSide()) {
            var orb = sun.get().create(level);
            if (orb != null) {
                int sunCount = count;
                if (source instanceof ISolarPower sp && shouldDeductSolarBank) {
                    int temp = sp.getBank().getSolarBank();
                    sp.getBank().addSolarBank(-count);
                    int temp1 = sp.getBank().getSolarBank();
                    if (bankBaseSunCount) sunCount = temp - temp1;
                }
                orb = orb.setupOrb(source, pos, sunCount);
                if (consumer != null) consumer.accept(orb);
                if (particlePos == null) particlePos = source.getEyePosition();
                particleUtil(level, FWParticles.PRODUCE_SUN.get(), particlePos).sendParticle();
                level.addFreshEntity(orb);
            }
        }
    }

    public static <T extends Entity & ISunProducer & IBeneficialTargeting> void produceSun(T entity, int sunCount) {
        var sunTarget = entity.getAllyTarget();
        boolean plantSun = sunTarget instanceof AbstractPlant;
        if (sunTarget != null)
            spawnSun(entity, entity.position(), sunCount)
                    .setSun(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB, plantSun)
                    .setSun(FWEntityTypes.Misc.PLANT_SUN_ORB, isRequestingSun(sunTarget))
//                    .deductSolarBank(entity.pauseSolarGeneration())
                    .deductSolarBank(entity.level().isNight())
//                    .bankBaseCount()
                    .spawnSun(orb -> {
                        if (orb instanceof PlantHealingSunOrb heal) {
                            heal.shouldHealOnSunCost(true);
                            heal.setHealAmount(sunCount);
                        }
                    });
        else {
            particleUtil(entity.level(), FWParticles.ACCUMULATE_SUN.get(), entity.getEyePosition()).sendParticle();
            entity.getBank().addSolarBank(sunCount);
        }
    }
}
