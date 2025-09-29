package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class GatlingPea extends AbstractPeashooter implements IUpgradePlant {

    public GatlingPea(EntityType<? extends GatlingPea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.gatlingPea);
        setDefaultPeaAmount(4);
        setPeashootingInterval(2);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.REPEATER.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.GATLING_PEA.get();
    }
}
