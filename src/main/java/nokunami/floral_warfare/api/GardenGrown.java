package nokunami.floral_warfare.api;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.level.EntityGetter;

import javax.annotation.Nullable;
import java.util.UUID;

public interface GardenGrown extends OwnableEntity {

    @Nullable UUID getGardenerUUID();

    @Nullable
    default LivingEntity getGardener() {
        UUID uuid = getGardenerUUID();
        return uuid == null ? null : level().getPlayerByUUID(uuid);
    }
}
