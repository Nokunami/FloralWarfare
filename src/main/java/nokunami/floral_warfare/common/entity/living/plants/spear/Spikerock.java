package nokunami.floral_warfare.common.entity.living.plants.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class Spikerock extends BasePlant implements IUpgradePlant {

    public Spikerock(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.spikerock);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
//        return FWEntityTypes.SPIKEWEED.get();
        return null;
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.SPIKEROCK.get();
        return null;
    }
}
