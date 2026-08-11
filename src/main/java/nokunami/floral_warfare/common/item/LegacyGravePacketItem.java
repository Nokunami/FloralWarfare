package nokunami.floral_warfare.common.item;

import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class LegacyGravePacketItem extends Item {
    public static final List<LegacyGravePacketItem> GRAVE_PACKET = new ArrayList<>();
    public static final Map<EntityType<? extends AbstractBrainMuncher>, LegacyGravePacketItem> ZOMBIE_BY_ID = Maps.newIdentityHashMap();
    public static final Map<EntityType<? extends AbstractBrainMuncher>, LegacyGravePacketItem> ZOMBIE_TYPE_MAP = new IdentityHashMap<>();
    public final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> defaultType;

    public LegacyGravePacketItem(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, Properties properties) {
        super(properties);
        defaultType = zombie;

        if (zombie != null)
            GRAVE_PACKET.add(this);
    }

    public static LegacyGravePacketItem fromEntityType(@Nullable EntityType<?> type) {
        LegacyGravePacketItem ret = ZOMBIE_TYPE_MAP.get(type);
        return ret != null ? ret : ZOMBIE_BY_ID.get(type);
    }

    public EntityType<?> getType(CompoundTag pNbt) {
        if (pNbt != null && pNbt.contains("EntityTag", 10)) {
            CompoundTag compoundtag = pNbt.getCompound("EntityTag");
            if (compoundtag.contains("id", 8)) {
                return EntityType.byString(compoundtag.getString("id")).orElse(this.getDefaultType());
            }
        }

        return this.getDefaultType();
    }

    protected EntityType<?> getDefaultType() { return defaultType.get(); }

//    @Override
//    public @NotNull InteractionResultHolder<ItemStack> use(Level level, @NotNull Player player, @NotNull InteractionHand hand) {
//        if (!level.isClientSide) {
//            if (defaultType != null) {
//                ItemStack itemStack = player.getItemInHand(hand);
//                BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
//                BlockPos clickedPos = blockHitResult.getBlockPos();
//
//                EntityType<?> entityType = this.getType(itemStack.getTag());
////                var packetZombie = entityType.create((ServerLevel) level, itemStack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
//                var packetZombie = entityType.create((ServerLevel) level, itemStack.getTag(), null, player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
//                if (packetZombie != null) {
//                    return spawnZombie(level, player, hand, itemStack, clickedPos, entityType);
//                }
//                return plantingFailed(player);
//            }
//        }
//        return super.use(level, player, hand);
//    }
//
//    public InteractionResultHolder<ItemStack> spawnZombie(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
//        if (!level.isClientSide) {
//            BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
//            BlockPos blockPos = blockHitResult.getBlockPos();
//            Direction direction = blockHitResult.getDirection();
//            BlockPos blockPos1 = blockPos.relative(direction);
//            var packetZombie = entityType.create((ServerLevel) level, stack.getTag(), null, player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
//
//            if (packetZombie != null) {
//                packetZombie.setPos(pos.getCenter());
//                var dude = entityType.spawn((ServerLevel) level, stack.getTag(), null, pos, MobSpawnType.SPAWN_EGG, true, true);
//                if (dude instanceof AbstractBrainMuncher muncher && item != null) {
//                    muncher.equipItemIfPossible(new ItemStack(item));
//                }
//                if (!/*player.getAbilities().instabuild*/playerInstaBuild(player)) {
//                    player.getItemInHand(hand).shrink(1);
////                    player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
//                }
//                SoundEvent soundEvent = FWSounds.DIRT_RISE.get();
//                level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
//                return InteractionResultHolder.success(stack);
//            }
//            return plantingFailed(player, true);
//        }
//        return plantingFailed(player);
//    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var player = context.getPlayer();
            var itemStack = context.getItemInHand();
            var blockPos = context.getClickedPos();
            var direction = context.getClickedFace();
//            var state = level.getBlockState(blockPos);

            return rise(player, context.getLevel(), itemStack, blockPos, direction);
        }
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        var itemStack = player.getItemInHand(hand);
        var hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass(itemStack);
        } else if (!(level instanceof ServerLevel)) {
            return InteractionResultHolder.success(itemStack);
        } else {
            var pos = hitResult.getBlockPos();
            if (!(level.getBlockState(pos).getBlock() instanceof LiquidBlock)) {
                return InteractionResultHolder.pass(itemStack);
            } else if (level.mayInteract(player, pos) && player.mayUseItemAt(pos, hitResult.getDirection(), itemStack)) {
                var result = rise(player, level, itemStack, pos, player.getDirection());
                if (result == InteractionResult.SUCCESS) {
                    player.awardStat(Stats.ITEM_USED.get(this));
                    return InteractionResultHolder.consume(itemStack);
                } else return InteractionResultHolder.pass(itemStack);
            } else return InteractionResultHolder.fail(itemStack);
        }
    }

    public InteractionResult rise(Player player, Level level, ItemStack stack, BlockPos pos, Direction direction) {
        var state = level.getBlockState(pos);
        BlockPos spawnPos = state.getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(direction);

        spawnZombie(player, stack, level, spawnPos);
        return InteractionResult.CONSUME;
    }

    public void spawnZombie(Player player, ItemStack stack, Level level, BlockPos pos) {
        var tag = stack.getOrCreateTag();
        var entityType = getType(stack.getTag());
        var entity = entityType.create((ServerLevel) level, tag, null, pos, MobSpawnType.SPAWN_EGG, true, true);
        if (entity != null) {
            level.addFreshEntity(entity);
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
    }

//    public InteractionResultHolder<ItemStack> plantingFailed(Player player) {
//        return plantingFailed(player, false);
//    }

//    public InteractionResultHolder<ItemStack> plantingFailed(Player player, boolean type) {
//        Level level = player.level();
//        String locName = type ? ".insufficient_sun" : ".invalid_spawn";
//        String backup = type ? "Not enough sun" : "Can't spawn here";
//        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
//        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
//        return InteractionResultHolder.consume(player.getItemInHand(player.getUsedItemHand()));
//    }
}
