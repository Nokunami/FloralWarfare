package nokunami.floral_warfare.api.common;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import nokunami.floral_warfare.common.entity.FWItemEntity;
import nokunami.floral_warfare.common.item.SproutItem;
import nokunami.floral_warfare.common.registries.FWItems;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public interface IPlantLike {

    private <T extends Mob & IPlantLike> T self() { return (T) this; }

    default ItemLike getSprout() { return FWItems.SPROUT.get(); }

    boolean isBlinking();
    void blinkTick();
    default void blink(int interval) { blink(true, interval); }
    void blink(boolean shouldBlink, int interval);
    float getBlinkInterval(float partialTick);

    void setDead(boolean b);

    default void dropSproutOnDeath() {
        var sprout = new ItemStack(getSprout());
        SproutItem.setDataToSproutOnDeath(self(), sprout);
        spawnFWItemAtLocation(sprout, fwItemEntity -> {
            if (self() instanceof IGardenGrown grown) {
                fwItemEntity.setTarget(grown.getOwnerUUID());
                fwItemEntity.setSyncedTargetUUID(grown.getOwnerUUID());
            }
        });
    }

    default void spawnOffspringSprout() {
        var sproutItemStack = new ItemStack(getSprout());
        var sproutTag = sproutItemStack.getOrCreateTag();
        var tag = new CompoundTag();
        sproutTag.putBoolean("ModifiedPacket", true);
        if (self().getEncodeId() != null)
            tag.putString("PlantId", self().getEncodeId());
        sproutTag.put("EmbeddedPlantData", tag);
        spawnFWItemAtLocation(sproutItemStack);
    }

    @Nullable
    default FWItemEntity spawnFWItemAtLocation(ItemStack stack) {
        return spawnFWItemAtLocation(stack, null);
    }

    @Nullable
    default FWItemEntity spawnFWItemAtLocation(ItemStack stack, Consumer<FWItemEntity> consumer) {
        return FWItemEntity.spawnFWItem(self().level(), self().position(), stack, consumer);
    }
}