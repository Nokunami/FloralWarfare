package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractShroom;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class GloomShroom extends AbstractShroom implements IUpgradePlant {

    public GloomShroom(EntityType<? extends AbstractShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.gloomShroom);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.FUME_SHROOM.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.GLOOM_SHROOM.get();
        return null;
    }
}
