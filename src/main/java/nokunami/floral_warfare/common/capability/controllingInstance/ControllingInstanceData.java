package nokunami.floral_warfare.common.capability.controllingInstance;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;
import java.util.UUID;

public class ControllingInstanceData {
    UUID controlledEntityUUID;
    boolean isCurrentlyControlling = false;

    public static @Nullable ControllingInstanceData instance(LivingEntity entity) {
        if (entity instanceof Player) {
//            var cap = entity.getCapability(InfiNutProtectionCap.CAP);
//            var opt = cap.resolve();
//            if (cap.isPresent())
//                return opt.orElseGet(() -> new InfiNutProtection(entity));
        }
        return null;
    }

    public @Nullable UUID getControlledEntityUUID() { return controlledEntityUUID; }
    public void setControlledEntityUUID(@Nullable UUID uuid) { controlledEntityUUID = uuid; }

    public boolean isCurrentlyControlling() { return isCurrentlyControlling; }
    public void setCurrentlyControlling(boolean b) { isCurrentlyControlling = b; }

    public void save(CompoundTag tag) {
        if (controlledEntityUUID != null)
            tag.putUUID("ControlledUUID", controlledEntityUUID);
        tag.putBoolean("isCurrentlyControlling", isCurrentlyControlling);
    }
    public void load(CompoundTag tag) {
        if (tag.get("ControlledUUID") != null)
            controlledEntityUUID = tag.getUUID("ControlledUUID");
        isCurrentlyControlling = tag.getBoolean("isCurrentlyControlling");
    }
}