package nokunami.floral_warfare.common.item;

import com.google.common.collect.Maps;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class GravePacketItem extends Item {
    public static final List<GravePacketItem> GRAVE_PACKET = new ArrayList<>();
    public static final Map<EntityType<? extends AbstractBrainMuncher>, GravePacketItem> ZOMBIE_BY_ID = Maps.newIdentityHashMap();
    public static final Map<EntityType<? extends AbstractBrainMuncher>, GravePacketItem> ZOMBIE_TYPE_MAP = new IdentityHashMap<>();
//    public final int sunCost;
    public final int cooldown;
    public final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> defaultType;

    public GravePacketItem(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, int cooldown, Properties properties) {
        super(properties);
//        this.sunCost = brainCost;
        this.cooldown = cooldown;
        this.defaultType = zombie;

        if (zombie != null) {
            GRAVE_PACKET.add(this);
        }
    }

    public static GravePacketItem fromEntityType(@Nullable EntityType<?> type) {
        GravePacketItem ret = ZOMBIE_TYPE_MAP.get(type);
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

    protected EntityType<?> getDefaultType() {
        return defaultType.get();
    }

//    @Override
//    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
//        if (getSunCost() > 0) tooltip.add(Component.translatableWithFallback("desc." + FWID + ".seed_packet_sun_cost", "Sun Cost: ", getSunCost()).withStyle(ChatFormatting.GOLD));
//    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        if (!level.isClientSide) {
            if (defaultType != null) {
                ItemStack itemStack = player.getItemInHand(hand);
                BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
                BlockPos clickedPos = blockHitResult.getBlockPos();

                EntityType<?> entityType = this.getType(itemStack.getTag());
//                var packetZombie = entityType.create((ServerLevel) level, itemStack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
                var packetZombie = entityType.create((ServerLevel) level, itemStack.getTag(), null, player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
                if (packetZombie != null) {
                    return spawnZombie(level, player, hand, itemStack, clickedPos, entityType);
                }
                return plantingFailed(player);
            }
        }
        return super.use(level, player, hand);
    }

    public InteractionResultHolder<ItemStack> spawnZombie(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
        if (!level.isClientSide) {
            BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
            BlockPos blockPos = blockHitResult.getBlockPos();
            Direction direction = blockHitResult.getDirection();
            BlockPos blockPos1 = blockPos.relative(direction);
//            var packetZombie = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
            var packetZombie = entityType.create((ServerLevel) level, stack.getTag(), null, player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);

            if (packetZombie != null/* && deductSun(player)*/) {
//                entityType.spawn((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), pos, MobSpawnType.SPAWN_EGG, true, true);
                entityType.spawn((ServerLevel) level, stack.getTag(), null, pos, MobSpawnType.SPAWN_EGG, true, true);
                if (!player.getAbilities().instabuild) {
                    player.getItemInHand(hand).shrink(1);
//                    player.getCooldowns().addCooldown(this, getCooldown());
                    player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
                }
                SoundEvent soundEvent = FWSounds.DIRT_RISE.get();
                level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
                return InteractionResultHolder.success(stack);
            }
            return plantingFailed(player, true);
        }
        return plantingFailed(player);
    }

    public InteractionResultHolder<ItemStack> plantingFailed(Player player) {
        return plantingFailed(player, false);
    }

    public InteractionResultHolder<ItemStack> plantingFailed(Player player, boolean type) {
        Level level = player.level();
        String locName = type ? ".insufficient_sun" : ".invalid_spawn";
        String backup = type ? "Not enough sun" : "Can't spawn here";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResultHolder.consume(player.getItemInHand(player.getUsedItemHand()));
    }

//    public int getSunCost() {
//        return sunCost;
//    }

//    public int getCooldown() {
//        return cooldown;
//    }

//    public boolean deductSun(Player player) {
//        return tryTakeItems(player, new ItemStack(FWItems.SUN.get(), this.getSunCost()));
//    }

//    /// Credits: Crops 'n' Corpses ItemUtils
//    public static boolean tryTakeItems(Player player, ItemStack stack) {
//        if (player.getAbilities().instabuild) return true;
//        List<ItemStack> stacks = new ArrayList<>();
//        for (ItemStack item : player.getInventory().items) {
//            if (ItemStack.isSameItem(item, stack)) {
//                stacks.add(item);
//            }
//        }
//        if (stacks.stream().mapToInt(ItemStack::getCount).sum() >= stack.getCount()) {
//            int count = stack.getCount();
//            int iteration = 0;
//            while (count > 0) {
//                count -= stacks.get(iteration).getCount();
//                player.getInventory().removeItem(player.getInventory().findSlotMatchingItem(stacks.get(iteration)), Math.min(stack.getCount(), stacks.get(iteration).getCount()));
//                iteration++;
//            }
//            return true;
//        }
//        return false;
//    }

//    /// Credits: Crops 'n' Corpses SeedPacketItem
//    protected <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player, InteractionHand hand) {
//        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
//            mob.setYRot(player.getYHeadRot());
//            mob.setYHeadRot(player.getYHeadRot());
//            mob.setYBodyRot(player.getYHeadRot());
//        });
//    }
}
