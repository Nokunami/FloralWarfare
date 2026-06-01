package nokunami.floral_warfare.api.common;

import net.minecraft.world.entity.EntityType;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public interface IUpgradePlant {

    default void extraConditions(AbstractPlant plant) { }

    EntityType<?> getPreUpgradePlant();

    EntityType<?> getUpgradedPlant();
}
