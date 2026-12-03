package nokunami.floral_warfare.api.common.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.function.Predicate;

public interface ISunStorage {
    String tagName = "SunAmount";
    Predicate<ItemStack> fullStorage = pouch -> pouch.getItem() instanceof ISunStorage sp && sp.getSun(pouch) >= sp.maxSunAmount();

    static boolean insertedSun(Player player, ItemStack stack, ItemStack sun) {
        return stack.getItem() instanceof ISunStorage st && st.insert(player, stack, sun);
    }

    static void deductSunInItem(ItemStack stack, int amount) {
        if (stack.getItem() instanceof ISunStorage st) st.removeSun(stack, amount);
    }
//    static void addSunInItem(ItemStack stack, int amount) {
//        if (stack.getItem() instanceof ISunStorage st) st.removeSun(stack, amount);
//    }

    default int maxSunAmount() { return 1024; }

    default boolean insert(Player player, ItemStack stack, ItemStack other) {
        int incoming = other.getCount();
        int toBeDeducted = incoming;
        if (getSun(stack) < maxSunAmount()) {
            toBeDeducted = addSun(stack, other);
            player.playSound(SoundEvents.BUNDLE_INSERT);
        }
        return toBeDeducted < incoming;
    }

    default int addSun(ItemStack stack, ItemStack other) {
        int amount = other.getCount();
        int before = getSun(stack);
        int temp1 = Mth.clamp(before + amount, 0, maxSunAmount());
        int temp2 = before + amount;
        int temp = temp2 - temp1;
        setSun(stack, temp1);
        other.shrink(amount - temp);
        return temp;
    }

    default void removeSun(ItemStack stack, int amount) {
        setSun(stack, Math.max(getSun(stack) - amount, 0));
        if (getSun(stack) <= 0) stack.getOrCreateTag().remove(tagName);
    }

    default void setSun(ItemStack stack, int amount) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt(tagName, amount);
    }

    default int getSun(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(tagName);
    }

    default boolean hasSun(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(tagName) > 0;
    }
}