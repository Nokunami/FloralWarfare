package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.straight.FrozenPeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class FrostPea extends SnowPea implements IUpgradePlant {

    public FrostPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setPeaType(-2);
    }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().frostPea)
                ;
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.SNOW_PEA.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.FROST_PEA.get(); }
}