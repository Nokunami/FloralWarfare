package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.projectile.WaterDroplet;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public class WateringCanItem extends Item implements IFluidHandlerItem {
    public final int waterLimit;
    static String WATER_LEVEL = "WaterLevel";
    static String LINGERING = "Lingering";

    public WateringCanItem(int maxWaterLimit) {
        super(new Properties());
        waterLimit = maxWaterLimit;
    }

    @Override
    public void initializeClient(@NotNull Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions) FloralWarfare.PROXY.getCustomItemRenderer());
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.WATER);
        if (player.isSecondaryUseActive() && hitResult.getType() != HitResult.Type.MISS) {
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos blockpos = hitResult.getBlockPos();
                if (!level.mayInteract(player, blockpos)) {
                    return InteractionResultHolder.pass(itemStack);
                }

                if (level.getFluidState(blockpos).is(FluidTags.WATER)) {
                    level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, blockpos);
                    setWaterLevel(itemStack, waterLimit);
                    PotionUtils.setPotion(itemStack, Potions.WATER);
                    setLingering(itemStack, false);
                    return InteractionResultHolder.success(itemStack);
                }
            }
        } else if (hasWater(itemStack)) {
            player.startUsingItem(hand);
            return InteractionResultHolder.consume(itemStack);
        }
        return super.use(level, player, hand);
    }

    @Override
    public void onUseTick(@NotNull Level level, @NotNull LivingEntity entity, @NotNull ItemStack stack, int remainingUseDuration) {
        if (hasWater(stack)) {
            if (!level.isClientSide) {
                boolean b = level.getGameTime() % 5 == 0;
                if (b) {
//                    level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), FWSounds.WATERING_CAN_USE.get(), SoundSource.PLAYERS, 1, 1 / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
                    MobUtil.levelPlaySound(level, entity.blockPosition(), FWSounds.WATERING_CAN_USE, SoundSource.PLAYERS, 1, 1 / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
                    WaterDroplet projectile = WaterDroplet.instance(level, entity);
                    projectile.setItem(stack);
                    projectile.setLingering(isLingering(stack));
                    level.addFreshEntity(projectile);
//                    if (entity instanceof Player player && player.getAbilities().instabuild) subtractWater(stack);
                    if (!playerInstaBuild(entity)) subtractWater(stack);
                }
            }
        }
        super.onUseTick(level, entity, stack, remainingUseDuration);
    }

//    @Override
//    public void releaseUsing(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity, int timeCharged) {
//        if (hasWater(stack)) {
//            if (entity instanceof Player player) {
//                if (!level.isClientSide) {
//                    WaterDroplet projectile = WaterDroplet.instance(level, entity);
//                    projectile.setItem(stack);
//                    projectile.setLingering(isLingering(stack));
//                    level.addFreshEntity(projectile);
//                }
////                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
////                level.playSound(null, player.getX(), player.getY(), player.getZ(), FWSounds.WATERING_CAN_USE.get(), SoundSource.PLAYERS, 1, 1 / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
//                levelPLaySound(level, player.blockPosition(), FWSounds.WATERING_CAN_USE, SoundSource.PLAYERS, 1, 1 / (level.getRandom().nextFloat() * 0.4F + 1.2F) + 1 * 0.5F);
//
//                if (!player.getAbilities().instabuild) addWater(stack, -1);
//                player.awardStat(Stats.ITEM_USED.get(this));
//            }
//        }
//        super.releaseUsing(stack, level, entity, timeCharged);
//    }

    @Override public int getUseDuration(@NotNull ItemStack stack) { return 72000; }

    @Override public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) { return UseAnim.BOW; }

    @Override
    public boolean overrideStackedOnOther(@NotNull ItemStack stack, Slot slot, @NotNull ClickAction action, @NotNull Player player) {
        ItemStack other = slot.getItem();
        if (slot.allowModification(player) && other.getItem() instanceof PotionItem) {
            if (PotionUtils.getPotion(other) != Potions.EMPTY) {
                PotionUtils.setPotion(stack, PotionUtils.getPotion(other));
                setWaterLevel(stack, waterLimit);
                setLingering(stack, other.getItem() instanceof LingeringPotionItem);
//                if (!player.getAbilities().instabuild) {
                if (!playerInstaBuild(player)) {
                    slot.getItem().shrink(1);
                    var bottle = new ItemStack(Items.GLASS_BOTTLE);
                    if (slot.getItem().isEmpty())
                        slot.set(bottle);
                    else player.getInventory().add(bottle);
                }
                player.playSound(SoundEvents.BOTTLE_FILL);
                return true;
            }

//            if (player != null) {
//                player.awardStat(Stats.ITEM_USED.get(this));
//                if (!player.getAbilities().instabuild) {
//                    other.shrink(1);
//                }
//            }
//
//            if (player == null || !player.getAbilities().instabuild) {
//                if (other.isEmpty()) {
//                    return new ItemStack(Items.GLASS_BOTTLE);
//                }
//
//                if (player != null) {
//                    player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
//                }
//            }
        }
        return super.overrideStackedOnOther(stack, slot, action, player);
    }

    @Override public int getBarColor(@NotNull ItemStack stack) { return 5592575; }

    @Override public boolean isBarVisible(@NotNull ItemStack stack) { return hasWater(stack); }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        return Math.round(((float) getWaterLevel(stack) / waterLimit) * 13);
    }

    public int getWaterLimit(ItemStack stack) { return waterLimit; }

    public static boolean hasWater(ItemStack stack) { return getWaterLevel(stack) > 0; }

    public static int getWaterLevel(ItemStack stack) { return stack.getOrCreateTag().getInt(WATER_LEVEL); }
    public static void setWaterLevel(ItemStack stack, int level) {
        stack.getOrCreateTag().putInt(WATER_LEVEL, level);
        if (getWaterLevel(stack) <= 0) PotionUtils.setPotion(stack, Potions.EMPTY);
    }

    public static void addWater(ItemStack stack, int i) { setWaterLevel(stack, Math.max(getWaterLevel(stack) + i, 0)); }
    public static void subtractWater(ItemStack stack) { setWaterLevel(stack, Math.max(getWaterLevel(stack) - 1, 0)); }

    public static boolean isLingering(ItemStack stack) { return stack.getOrCreateTag().getBoolean(LINGERING); }
    public static void setLingering(ItemStack stack, boolean lingering) { stack.getOrCreateTag().putBoolean(LINGERING, lingering); }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level pLevel, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
        if (getWaterLevel(stack) > 0) {
            tooltip.add(Component.translatableWithFallback(FWIds.ItemDescriptions.wateringCanLevel, "Water Level: %s / %s", getWaterLevel(stack), waterLimit).withStyle(ChatFormatting.BLUE));
        }
    }

    @Override
    public @NotNull ItemStack getContainer() {
        return null;
    }

    @Override
    public int getTanks() {
        return 0;
    }

    @Override
    public @NotNull FluidStack getFluidInTank(int tank) {
        return null;
    }

    @Override
    public int getTankCapacity(int tank) {
        return 0;
    }

    @Override
    public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
        return false;
    }

    @Override
    public int fill(FluidStack resource, FluidAction action) {
        return 0;
    }

    @Override
    public @NotNull FluidStack drain(FluidStack resource, FluidAction action) {
        return null;
    }

    @Override
    public @NotNull FluidStack drain(int maxDrain, FluidAction action) {
        return null;
    }
}

