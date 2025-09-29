package nokunami.floral_warfare.api;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.EntityGetter;

import javax.annotation.Nullable;
import java.util.UUID;

public interface GardenGrown {
    @Nullable
    UUID getGardenerUUID();

    EntityGetter level();

    @Nullable
    default LivingEntity getGardener() {
        UUID uuid = this.getGardenerUUID();
        return uuid == null ? null : this.level().getPlayerByUUID(uuid);
    }
}
