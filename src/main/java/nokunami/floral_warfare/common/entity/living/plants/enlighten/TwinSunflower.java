package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarBank;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.SunProducingPlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class TwinSunflower extends Sunflower implements IUpgradePlant {

    public TwinSunflower(EntityType<? extends SunProducingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.twinSunflower);
        setSleepingTime(PlantSleepingTime.NIGHT);
        setDefaultSleepDelay(30);
        setSunAnim(10);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.SUNFLOWER.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.TWIN_SUNFLOWER.get();
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        if (type instanceof ISolarBank solarBank) {
            solarBank.setSolarBank(this.getSolarBank());
        }
        return super.extraData(type);
    }
}
