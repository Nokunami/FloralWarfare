package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISpecialUpgrade;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class CobCannon extends BasePlant implements ISpecialUpgrade {

    public CobCannon(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
//        return FWEntityTypes.KERNEL_PULT.get();
        return null;
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.COB_CANNON.get();
        return null;
    }
}
