package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class Spikerock extends BasePlant implements IUpgradePlant {

    public Spikerock(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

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

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.spikerock, PacketCooldown.spikerock);
    }
}
