package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class GoldMagnet extends AbstractPlant implements IUpgradePlant {

    public GoldMagnet(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.MAGNET_SHROOM.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.GOLD_MAGNET.get();
    }
}
