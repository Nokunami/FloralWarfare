package nokunami.floral_warfare.api.common;

import net.minecraft.world.level.ItemLike;
import nokunami.floral_warfare.common.registries.FWItems;

public interface IPlantLike {

    default ItemLike getSprout() { return FWItems.SPROUT.get(); }

    boolean isBlinking();
    void blinkTick();
    default void blink(int interval) { blink(true, interval); }
    void blink(boolean shouldBlink, int interval);
    float getBlinkInterval(float partialTick);

    void setDead(boolean b);
}