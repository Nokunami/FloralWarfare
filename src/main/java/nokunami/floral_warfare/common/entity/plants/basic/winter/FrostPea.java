package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.projectile.straight.FrozenPeaProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class FrostPea extends SnowPea implements IUpgradePlant {

    public FrostPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setFrostWalker(5);
        setPeaType(-2);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().frostPea)
//                .packet(PlantSunCost.frostPea, PacketCooldown.frostPea)
                ;
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
        FrozenPeaProjectile.defaultPea(this, level(), damage);
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.SNOW_PEA.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.FROST_PEA.get(); }
}