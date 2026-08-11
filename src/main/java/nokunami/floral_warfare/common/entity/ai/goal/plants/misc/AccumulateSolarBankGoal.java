package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWParticles;

import static nokunami.floral_warfare.api.util.MobUtil.positionWithEyeOffset;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class AccumulateSolarBankGoal<T extends AbstractPlant & ISolarPower> extends Goal {
    private final T plant;

    public AccumulateSolarBankGoal(T solarAccumulator) { plant = solarAccumulator; }

    @Override public boolean canUse() { return !plant.pauseSolarGeneration(); }

    @Override
    public void tick() {
        Level level = plant.level();
        if (level.isDay() && !level.isRaining() && !level.isThundering()) {
            if (plant.getBank().getAccumulateTick() == 0) {
                plant.getBank().addSolarBank(1);
//                plant.broadcastSyncedActionsEvent(10);
                particleUtil(level, FWParticles.ACCUMULATE_SUN.get(), positionWithEyeOffset(plant)).sendParticle();
            }
            plant.getBank().tickAccumulation(adjustedTickDelay(1));
        }
    }
}