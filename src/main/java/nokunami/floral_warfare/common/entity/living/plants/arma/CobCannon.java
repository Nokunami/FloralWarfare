package nokunami.floral_warfare.common.entity.living.plants.arma;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISpecialUpgrade;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class CobCannon extends AbstractPlant implements ISpecialUpgrade {

    public CobCannon(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.KERNEL_PULT.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.COB_CANNON.get();
    }
}
