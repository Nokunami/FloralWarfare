package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class TwinSunflower extends Sunflower implements IUpgradePlant {

    public TwinSunflower(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.twinSunflower);
        setDefaultSleepDelay(30);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.SUNFLOWER.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.TWIN_SUNFLOWER.get();
        return null;
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        setSolarBank(getSolarBank());
        return super.extraData(type);
    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(10);
    }
}
