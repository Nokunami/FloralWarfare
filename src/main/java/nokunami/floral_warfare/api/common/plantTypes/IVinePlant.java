package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.EntityGetter;

import javax.annotation.Nullable;
import java.util.UUID;

public interface IVinePlant {
    @Nullable
    UUID getVeinedPlantUUID();

    boolean isPlantable();

    EntityGetter level();

    default boolean getVinedPlant(Entity entiy) {
        UUID uuid = this.getVeinedPlantUUID();
        return uuid != null && entiy.getUUID() == uuid;
    }
}
