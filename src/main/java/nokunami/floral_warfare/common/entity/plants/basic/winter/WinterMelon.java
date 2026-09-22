package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class WinterMelon extends MelonPult implements IUpgradePlant {

    public WinterMelon(EntityType<? extends AbstractLobbingPlant> type, Level level) {
        super(type, level);
        setMelonType(-1);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().winterMelon)
                .visuallyShake(false);
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.MELON_PULT.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.WINTER_MELON.get(); }
}
