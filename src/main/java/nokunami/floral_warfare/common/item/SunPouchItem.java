package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.item.ISunStorage;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.ids.ItemDesc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SunPouchItem extends Item implements ISunStorage {
//    public static int maxAmount = 1024;

    public SunPouchItem() { super(new Properties().stacksTo(1)); }

    @Override
    public boolean overrideStackedOnOther(@NotNull ItemStack stack, Slot slot, @NotNull ClickAction action, @NotNull Player player) {
        ItemStack other = slot.getItem();
        if (slot.allowModification(player)) {
            if (other.is(FWItems.SUN.get()) && action.equals(ClickAction.PRIMARY)) {
                return insert(player, stack, other);
            } else if (other.isEmpty() && action.equals(ClickAction.SECONDARY)) {
                slot.set(new ItemStack(FWItems.SUN.get(), Mth.clamp(getSun(stack), 0, 64)));
                removeSun(stack, Mth.clamp(getSun(stack), 0, 64));
                player.playSound(SoundEvents.BUNDLE_REMOVE_ONE);
                return true;
            }
        }
        return super.overrideStackedOnOther(stack, slot, action, player);
    }

    @Override
    public boolean overrideOtherStackedOnMe(@NotNull ItemStack stack, @NotNull ItemStack other, @NotNull Slot slot, ClickAction action, @NotNull Player player, @NotNull SlotAccess access) {
        if (other.is(FWItems.SUN.get()) && action.equals(ClickAction.PRIMARY)) {
            return insert(player, stack, other);
        } else if (other.isEmpty() && action.equals(ClickAction.SECONDARY)) {
            access.set(new ItemStack(FWItems.SUN.get(), Mth.clamp(getSun(stack), 0, 64)));
            removeSun(stack, Mth.clamp(getSun(stack), 0, 64));
            player.playSound(SoundEvents.BUNDLE_REMOVE_ONE);
            return true;
        }
        return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag advanced) {
        if (getSun(stack) > 0)
//            tooltip.add(Component.translatable(ItemDesc.sunPouchCount.id(), getSun(stack), maxAmount).withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable(ItemDesc.sunPouchCount.id(), getSun(stack), maxSunAmount()).withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable(ItemDesc.sunPouchInsert.id()).withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.translatable(ItemDesc.sunPouchTake.id()).withStyle(ChatFormatting.BLUE));
    }

//    public boolean insertSun(Player player, ItemStack stack, ItemStack other) {
////        int count = maxAmount - getSun(stack);
////        addSun(stack, Mth.clamp(other.getCount(), 0, count));
////        other.shrink(Mth.clamp(other.getCount(), 0, count));
////        player.playSound(SoundEvents.BUNDLE_INSERT);
//        int incoming = other.getCount();
//        int toBeDeducted = incoming;
//        if (getSun(stack) < maxAmount) {
//            toBeDeducted = addSun(stack, other);
//            player.playSound(SoundEvents.BUNDLE_INSERT);
//        }
//        return toBeDeducted < incoming;
//    }
//
//    public static int addSun(ItemStack stack, ItemStack other) {
////        int before = getSun(stack);
////        int amountInserted = Mth.clamp(getSun(stack) + amount, 0, maxAmount);
////        setSun(stack, amountInserted);
////        return amountInserted - before;
//        int amount = other.getCount();
//        int before = getSun(stack);
//        int temp1 = Mth.clamp(before + amount, 0, maxAmount);
//        int temp2 = before + amount;
//        int temp = temp2 - temp1;
//        setSun(stack, temp1);
//        other.shrink(amount - temp);
//        return temp;
//    }
//
//    public static void removeSun(ItemStack stack, int amount) {
//        setSun(stack, Math.max(getSun(stack) - amount, 0));
//        if (getSun(stack) <= 0) stack.getOrCreateTag().remove(tagName);
//    }
//
//    public static void setSun(ItemStack stack, int amount) {
//        CompoundTag tag = stack.getOrCreateTag();
//        tag.putInt(tagName, amount);
//    }
//
//    public static int getSun(ItemStack stack) {
//        CompoundTag tag = stack.getOrCreateTag();
//        return tag.getInt(tagName);
//    }
//
//    public static boolean hasSun(ItemStack stack) {
//        CompoundTag tag = stack.getOrCreateTag();
//        return tag.getInt(tagName) > 0;
//    }

//    @Override public boolean isBarVisible(@NotNull ItemStack stack) { return getSun(stack) > 0; }
    @Override public boolean isBarVisible(@NotNull ItemStack stack) { return getSun(stack) > 0; }

    @Override public int getBarWidth(@NotNull ItemStack stack) {
//        return Math.round(13.0F - (float) getSun(stack) * 13.0F / (float) maxAmount);
//        return Math.round(((float) getSun(stack) / maxAmount) * 13);
        return Math.round(((float) getSun(stack) / maxSunAmount()) * 13);
    }

    @Override public int getBarColor(@NotNull ItemStack stack) { return 16755200; }
}
