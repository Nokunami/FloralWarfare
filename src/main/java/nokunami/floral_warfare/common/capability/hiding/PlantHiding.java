package nokunami.floral_warfare.common.capability.hiding;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.PlantHidingS2CPacket;

public class PlantHiding {
    private Entity hidingEntity;
    private boolean isHiding;

    public PlantHiding(Entity entity) { hidingEntity = entity; }

    public void shouldHide(boolean hide) {
        isHiding = hide;
    }
    public boolean isHiding() { return isHiding; }

    public void sync() {
        for (Player player : hidingEntity.level().players()) {
            if (player instanceof ServerPlayer serverPlayer)
                FWNet.sendTo(serverPlayer, new PlantHidingS2CPacket(hidingEntity, isHiding()));
        }
    }

    public static PlantHiding instance(Entity entity) {
        if (entity instanceof IHidablePlant) {
            var cap = entity.getCapability(PlantHidingCap.CAP);
            var opt = cap.resolve();
            if (cap.isPresent()) {
                return opt.orElseGet(() -> new PlantHiding(entity));
            }
        }
        return new PlantHiding(entity);
    }

    public void save(CompoundTag tag) { tag.putBoolean("IsHiding", isHiding); }
    public void load(CompoundTag tag) { tag.getBoolean("IsHiding"); }
}