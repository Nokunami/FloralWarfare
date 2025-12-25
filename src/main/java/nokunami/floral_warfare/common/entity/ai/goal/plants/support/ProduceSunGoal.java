package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWSounds;

public class ProduceSunGoal<T extends BasePlant & ISunProducer> extends Goal {
    private final T plant;
    private boolean isAnimStarted;
    private final SoundEvent soundEvent = FWSounds.PRODUCE_SUN.get();

    public ProduceSunGoal(T plant) {
        this.plant = plant;
    }

    public boolean canUse() {
        return plant.canPerformActions();
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isPlantSleeping() && super.canContinueToUse();
    }

    public void start() {
        plant.setSunDelay(plant.getDefaultSunDelay());
        this.isAnimStarted = false;
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        if (!plant.pauseSunProduction())
            plant.setSunDelay((int) (plant.getSunDelay() - plant.getAttributeValue(Attributes.ATTACK_SPEED)));

        if (plant.getSunDelay() <= plant.getSunAnim() && !this.isAnimStarted && plant.isProducingSun()) {
            plant.sendAnimEvent(1, false);
            this.isAnimStarted = true;
        }
        if (plant.getSunDelay() <= 0) {
            plant.dropSun();
            plant.playSound(soundEvent);
            plant.setSunDelay(plant.getDefaultSunDelay());
            if (plant.level().isNight()) plant.setSolarBank(Math.max(plant.getSolarBank() - 1, 0));
            this.isAnimStarted = false;
        }
    }
}
