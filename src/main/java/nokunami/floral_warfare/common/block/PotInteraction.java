package nokunami.floral_warfare.common.block;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import nokunami.floral_warfare.common.registries.FWBlocks;

import java.util.Map;
import java.util.function.Predicate;

public interface PotInteraction {
    Map<Item, PotInteraction> EMPTY = newInteractionMap();
    Map<Item, PotInteraction> WATER = newInteractionMap();
    Map<Item, PotInteraction> DIRT = newInteractionMap();
    PotInteraction FILL_WATER = (state, level, pos, player, hand, stack) -> fillPotFluid(level, pos, player, hand, stack, FWBlocks.WATER_GARDEN_POT.get().withPropertiesOf(state), SoundEvents.BUCKET_EMPTY);
    PotInteraction FILL_DIRT = (state, level, pos, player, hand, stack)
            -> fillPot(level, pos, player, hand, stack, FWBlocks.DIRT_GARDEN_POT.get().withPropertiesOf(state),
            SoundEvents.ROOTED_DIRT_PLACE);
    PotInteraction TAKE_DIRT = (state, level, pos, player, hand, stack)
            -> emptyPot(state, level, pos, player, hand, stack, new ItemStack(Items.DIRT),
            blockState -> true, SoundEvents.ROOTED_DIRT_BREAK, false);
    PotInteraction TAKE_WATER = (state, level, pos, player, hand, stack)
            -> emptyPot(state, level, pos, player, hand, stack, new ItemStack(Items.WATER_BUCKET),
            blockState -> true, SoundEvents.BUCKET_FILL, true);

    static Object2ObjectOpenHashMap<Item, PotInteraction> newInteractionMap() {
        return Util.make(new Object2ObjectOpenHashMap<>(), map -> map.defaultReturnValue((state, level, pos, player, hand, stack) -> InteractionResult.PASS));
    }

    InteractionResult interact(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack stack);

    static void bootstrap(FMLCommonSetupEvent event) {
        addDefaultInteractions(EMPTY);
        WATER.put(Items.BUCKET, TAKE_WATER);
        DIRT.put(Items.AIR, TAKE_DIRT);
    }

    static void addDefaultInteractions(Map<Item, PotInteraction> map) {
        map.put(Items.WATER_BUCKET, FILL_WATER);
        map.put(Items.DIRT, FILL_DIRT);
        map.put(Items.GRASS_BLOCK, FILL_DIRT);
        map.put(Items.PODZOL, FILL_DIRT);
        map.put(Items.MYCELIUM, FILL_DIRT);
        map.put(Items.DIRT_PATH, FILL_DIRT);
    }

    static InteractionResult emptyPot(BlockState state, Level pLevel, BlockPos pPos, Player player, InteractionHand pHand, ItemStack emptyStack, ItemStack pFilledStack, Predicate<BlockState> predicate, SoundEvent pFillSound, boolean isLiquid) {
        if (!predicate.test(state)) {
            return InteractionResult.PASS;
        } else {
            if (!pLevel.isClientSide) {
                Item item = emptyStack.getItem();
                player.setItemInHand(pHand, ItemUtils.createFilledResult(emptyStack, player, pFilledStack));
                player.awardStat(Stats.ITEM_USED.get(item));
                pLevel.setBlockAndUpdate(pPos, FWBlocks.GARDEN_POT.get().withPropertiesOf(state));
                pLevel.playSound(null, pPos, pFillSound, SoundSource.BLOCKS, 1.0F, 1.0F);
                pLevel.gameEvent(null, isLiquid ? GameEvent.FLUID_PICKUP : GameEvent.BLOCK_CHANGE, pPos);
            }

            return InteractionResult.sidedSuccess(pLevel.isClientSide);
        }
    }

    static InteractionResult fillPotFluid(Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack filledStack, BlockState state, SoundEvent soundEvent) {
        if (!level.isClientSide) {
            Item item = filledStack.getItem();
            player.setItemInHand(hand, ItemUtils.createFilledResult(filledStack, player, new ItemStack(Items.BUCKET)));
            player.awardStat(Stats.ITEM_USED.get(item));
            level.setBlockAndUpdate(pos, state);
            level.playSound(null, pos, soundEvent, SoundSource.BLOCKS);
            level.gameEvent(null, GameEvent.FLUID_PLACE, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    static InteractionResult fillPot(Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack filledStack, BlockState state, SoundEvent soundEvent) {
        if (!level.isClientSide) {
            Item item = filledStack.getItem();
            if (!player.getAbilities().instabuild) filledStack.shrink(1);
            player.awardStat(Stats.ITEM_USED.get(item));
            level.setBlockAndUpdate(pos, state);
            level.playSound(null, pos, soundEvent, SoundSource.BLOCKS);
            level.gameEvent(null, GameEvent.BLOCK_PLACE, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}