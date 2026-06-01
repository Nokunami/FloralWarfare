package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class WateringCanItem extends Item {
    public final int waterLimit;
    static String tagName = "WaterLevel";

    public WateringCanItem(int maxWaterLimit) {
        super(new Properties());
        waterLimit = maxWaterLimit;
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
        if (hasWater(stack) && target instanceof AbstractPlant plant && plant.isReadyToBeWatered()) {
            plant.watered();
            subtractWater(stack);
            return InteractionResult.SUCCESS;
        }
        return super.interactLivingEntity(stack, player, target, hand);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.WATER);
        if (hitResult.getType() != HitResult.Type.MISS) {
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos blockpos = hitResult.getBlockPos();
                if (!level.mayInteract(player, blockpos)) {
                    return InteractionResultHolder.pass(itemStack);
                }

                if (level.getFluidState(blockpos).is(FluidTags.WATER)) {
                    level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, blockpos);
                    setWaterLevel(itemStack, waterLimit);
                    return InteractionResultHolder.success(itemStack);
                }
            }
        }
        return super.use(level, player, hand);
    }

    @Override public int getBarColor(@NotNull ItemStack stack) { return 5592575; }

    @Override public boolean isBarVisible(@NotNull ItemStack stack) { return hasWater(stack); }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return Math.round(((float) getWaterLevel(stack) / waterLimit) * 13);
    }

    public static boolean hasWater(ItemStack stack) { return getWaterLevel(stack) > 0; }

    public static int getWaterLevel(ItemStack stack) { return stack.getOrCreateTag().getInt(tagName); }
    public static void setWaterLevel(ItemStack stack, int level) { stack.getOrCreateTag().putInt(tagName, level); }

    public static void subtractWater(ItemStack stack) { setWaterLevel(stack, Math.max(getWaterLevel(stack) - 1, 0)); }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level pLevel, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
        if (getWaterLevel(stack) > 0) {
            tooltip.add(Component.translatableWithFallback(FWIdentifiers.ItemDescriptions.wateringCanLevel, "Water Level: %s / %s", getWaterLevel(stack), waterLimit).withStyle(ChatFormatting.BLUE));
        }
    }
}

