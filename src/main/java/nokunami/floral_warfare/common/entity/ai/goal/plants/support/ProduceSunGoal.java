package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.ISolarBank;
import nokunami.floral_warfare.api.ISunProducer;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWSounds;

public class ProduceSunGoal<T extends AbstractPlant & ISunProducer> extends Goal {
    private final T plant;
    private boolean isAnimStarted;
    private final SoundEvent soundEvent = FWSounds.THROW.get();

    public ProduceSunGoal(T plant) {
        this.plant = plant;
    }

    public boolean canUse() {
        return plant.isPlantAlive() && !plant.isPlantSleeping() && plant.isAbleToProduceSun();
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isPlantSleeping() && super.canContinueToUse();
    }

    public void start() {
        plant.setSunProduceCooldown(plant.getDefaultSunDelay());
        this.isAnimStarted = false;
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        plant.setSunProduceCooldown(plant.getSunProduceCooldown() - plant.getAttributeValue(Attributes.ATTACK_SPEED));
        if (plant.getSunProduceCooldown() <= plant.getSunAnim() && !this.isAnimStarted) {
            plant.level().broadcastEntityEvent(plant, (byte)4);
            this.isAnimStarted = true;
        }
        if (plant.getSunProduceCooldown() <= 0) {
            plant.dropSun();
            plant.playSound(soundEvent);
            plant.setSunProduceCooldown(plant.getDefaultSunDelay());
            if (plant instanceof ISolarBank bank && plant.level().isNight()) bank.setSolarBank(bank.getSolarBank() - 1);
            this.isAnimStarted = false;
        }
    }
}
