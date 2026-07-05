package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SunPouchItem extends Item {
    static String tagName = "SunAmount";
    static int maxAmount = 1024;

    public SunPouchItem() { super(new Properties().stacksTo(1)); }

    @Override
    public boolean overrideStackedOnOther(@NotNull ItemStack stack, Slot slot, @NotNull ClickAction action, @NotNull Player player) {
        ItemStack other = slot.getItem();
        if (slot.allowModification(player)) {
            if (other.is(FWItems.SUN.get()) && action.equals(ClickAction.PRIMARY)) {
                int count = maxAmount - getSun(stack);
                addSun(stack, Mth.clamp(other.getCount(), 0, count));
                other.shrink(Mth.clamp(other.getCount(), 0, count));
                return true;
            } else if (other.isEmpty() && action.equals(ClickAction.SECONDARY)) {
                slot.set(new ItemStack(FWItems.SUN.get(), Mth.clamp(getSun(stack), 0, 64)));
                removeSun(stack, Mth.clamp(getSun(stack), 0, 64));
                return true;
            }
        }
        return super.overrideStackedOnOther(stack, slot, action, player);
    }

    @Override
    public boolean overrideOtherStackedOnMe(@NotNull ItemStack stack, @NotNull ItemStack other, @NotNull Slot slot, ClickAction action, @NotNull Player player, @NotNull SlotAccess access) {
        if (action.equals(ClickAction.PRIMARY)) {
            if (other.is(FWItems.SUN.get())) {
                int count = maxAmount - getSun(stack);
                addSun(stack, Mth.clamp(other.getCount(), 0, count));
                other.shrink(Mth.clamp(other.getCount(), 0, count));
                return true;
            }
        } else if (other.isEmpty()) {
            access.set(new ItemStack(FWItems.SUN.get(), Mth.clamp(getSun(stack), 0, 64)));
            removeSun(stack, Mth.clamp(getSun(stack), 0, 64));
            return true;
        }
        return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag advanced) {
        if (getSun(stack) > 0)
//            tooltip.add(Component.translatableWithFallback("item.floral_warfare.sun_pouch.sun_count_desc", "Sun: %s", getSun(stack)).withStyle(ChatFormatting.BOLD).withStyle(ChatFormatting.GOLD).append(Component.translatableWithFallback()));
//            tooltip.add(Component.translatableWithFallback(FWIdentifiers.sunPouchCountDesc, "Sun: ").withStyle(ChatFormatting.GRAY)
//                    .append(Component.translatableWithFallback(FWIdentifiers.sunPouchCountDesc_, "%s", getSun(stack), maxAmount).withStyle(ChatFormatting.BOLD).withStyle(ChatFormatting.GOLD))
//                    .append(Component.translatableWithFallback(FWIdentifiers.sunPouchCountDesc_1, "/%s", maxAmount).withStyle(ChatFormatting.GOLD)));
            tooltip.add(Component.translatableWithFallback(FWIdentifiers.ItemDescriptions.sunPouchCount, "Sun: %s / %s", getSun(stack), maxAmount).withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatableWithFallback(FWIdentifiers.ItemDescriptions.sunPouchInsert, "[Left Click] to insert.").withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.translatableWithFallback(FWIdentifiers.ItemDescriptions.sunPouchTake, "[Right Click] to take out.").withStyle(ChatFormatting.BLUE));
    }

    public static void addSun(ItemStack stack, int amount) {
        setSun(stack, getSun(stack) + amount);
    }

    public static void removeSun(ItemStack stack, int amount) {
        setSun(stack, Math.max(getSun(stack) - amount, 0));
        if (getSun(stack) <= 0) stack.getOrCreateTag().remove(tagName);
    }

    public static void setSun(ItemStack stack, int amount) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt(tagName, amount);
    }

    public static int getSun(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(tagName);
    }

    public static boolean hasSun(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getInt(tagName) > 0;
    }

    @Override public boolean isBarVisible(@NotNull ItemStack stack) { return getSun(stack) > 0; }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
//        return Math.round(13.0F - (float) getSun(stack) * 13.0F / (float) maxAmount);
        return Math.round(((float) getSun(stack) / maxAmount) * 13);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        return 16755200;
    }
}
