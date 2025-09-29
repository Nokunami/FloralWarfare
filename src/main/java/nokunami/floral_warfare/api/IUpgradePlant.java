package nokunami.floral_warfare.api;

import net.minecraft.world.entity.EntityType;

public interface IUpgradePlant {

    EntityType<?> getPreUpgradePlant();

    EntityType<?> getUpgradedPlant();
}
