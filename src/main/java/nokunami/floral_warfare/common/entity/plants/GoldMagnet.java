package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantInfo;

public class GoldMagnet extends BasePlant implements IUpgradePlant {

    public GoldMagnet(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
//        return FWEntityTypes.MAGNET_SHROOM.get();
        return null;
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.GOLD_MAGNET.get();
        return null;
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .packet(PlantSunCost.goldMagnet, PacketCooldown.goldMagnet);
    }
}
