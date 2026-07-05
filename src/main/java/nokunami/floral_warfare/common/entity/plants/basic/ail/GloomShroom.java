package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IUpgradePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractShroom;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class GloomShroom extends AbstractShroom implements IUpgradePlant {

    public GloomShroom(EntityType<? extends AbstractShroom> type, Level level) { super(type, level); }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.Plants.FUME_SHROOM.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.Plants.GLOOM_SHROOM.get();
        return null;
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.gloomShroom, PacketCooldown.gloomShroom);
    }
}
