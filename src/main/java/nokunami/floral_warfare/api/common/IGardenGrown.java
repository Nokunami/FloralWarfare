package nokunami.floral_warfare.api.common;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.level.portal.PortalInfo;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.UUID;

public interface IGardenGrown extends OwnableEntity {

    private Mob self() { return (Mob) this; }

    void setOwnerUUID(UUID uuid);

    @Nullable UUID getGardenerUUID();
    void setGardenerUUID(UUID uuid);

    @Nullable
    default LivingEntity getGardener() {
        UUID uuid = getGardenerUUID();
        return uuid == null ? null : level().getPlayerByUUID(uuid);
    }

    boolean isOwnedBy(LivingEntity entity);

    boolean isGrownBy(LivingEntity entity);

    boolean isTamed();
    void setTame(boolean tame);

    boolean isInPortal();
    void setInPortal(boolean set);

    int getPortalTime();
    void setPortalTime(int time);

    BlockPos getPortalEntrancePos();
    void setPortalEntrancePos(BlockPos pos);

    /**
     * public method of {@link Entity#findDimensionEntryPoint(ServerLevel)}
     */
    PortalInfo findDimEntryPoint(ServerLevel serverLevel);

    /**
     * public method of {@link Entity#removeAfterChangingDimensions()}
     */
    void removeAfterChangingDims();

    default void addGardenGrownData(CompoundTag tag) {
        if (getOwnerUUID() != null) tag.putUUID("Owner", getOwnerUUID());
        if (getGardenerUUID() != null) tag.putUUID("Gardener", getGardenerUUID());
    }

    default void readGardenGrownData(CompoundTag tag, MinecraftServer mcServer) {
        UUID ownerUUID;
        if (tag.hasUUID("Owner")) ownerUUID = tag.getUUID("Owner");
        else {
            String s = tag.getString("Owner");
            ownerUUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(mcServer), s);
        }
        if (ownerUUID != null) {
            try {
                setOwnerUUID(ownerUUID);
                setTame(true);
            } catch (Throwable throwable) {
                setTame(false);
            }
        }
        UUID gardenerUUID;
        if (tag.hasUUID("Gardener")) gardenerUUID = tag.getUUID("Gardener");
        else {
            String s = tag.getString("Gardener");
            gardenerUUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(mcServer), s);
        }
        if (gardenerUUID != null) setGardenerUUID(gardenerUUID);
    }
}