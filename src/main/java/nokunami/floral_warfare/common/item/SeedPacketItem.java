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
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.api.Packetable;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class SeedPacketItem extends Item {
    public static final List<SeedPacketItem> SEED_PACKET = new ArrayList<>();
    public static final Map<EntityType<? extends AbstractPlant>, SeedPacketItem> PLANT_BY_ID = Maps.newIdentityHashMap();
    public static final Map<EntityType<? extends AbstractPlant>, SeedPacketItem> PLANT_TYPE_MAP = new IdentityHashMap<>();
    public final int sunCost;
    public final int cooldown;
    public final Supplier<? extends EntityType<? extends AbstractPlant>> defaultType;

    public SeedPacketItem(Supplier<? extends EntityType<? extends AbstractPlant>> plantType, int sunCost, int cooldown, Properties properties) {
        super(properties);
        this.sunCost = sunCost;
        this.cooldown = cooldown;
        this.defaultType = plantType;

        if (plantType != null) {
            SEED_PACKET.add(this);
        }
    }

    public static SeedPacketItem fromEntityType(@Nullable EntityType<?> type) {
        SeedPacketItem ret = PLANT_TYPE_MAP.get(type);
        return ret != null ? ret : PLANT_BY_ID.get(type);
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

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
        if (getSunCost() > 0) tooltip.add(Component.translatableWithFallback("desc." + FWID + ".seed_packet_sun_cost", "Sun Cost: ", getSunCost()).withStyle(ChatFormatting.GOLD));
    }

//    @Override
//    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
//        Level level = player.level();
//        if (!level.isClientSide) {
//            if (defaultType != null) {
//                EntityType<?> entityType = this.getType(stack.getTag());
//                var packetPlant = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.CONVERSION, true, true);
//
//                if (target instanceof AbstractPlant plant && plant != packetPlant) {
//
//                    if (packetPlant instanceof IUpgradePlant upgrade) {
//                        if (deductSun(player) && upgrade.getPreUpgradePlant() == plant.getType()) {
//                            plant.convertPlant(upgrade.getUpgradedPlant(), true);
//                            level.playSound(null, plant.blockPosition(), FWSounds.PLANTING.get(), SoundSource.PLAYERS, 0.5F, 1);
//                            return InteractionResult.SUCCESS;
//                        }
//                    } else if (deductSun(player) && plant.canBePlantedAround() && plant instanceof IVinePlant || packetPlant instanceof IVinePlant) {
//                        return plantOnPlant(level, player, hand, stack, plant, target, entityType, false);
//                    } else if (deductSun(player) && plant.canBePlantedOn() && plant instanceof IPotPlant) {
//                        return plantOnPlant(level, player, hand, stack, plant, target, entityType, true);
//                    }
//                }
//            } else return plantingFailed(player).getResult();
//        }
//        return super.interactLivingEntity(stack, player, target, hand);
//    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        if (!level.isClientSide) {
            if (defaultType != null) {
                ItemStack itemStack = player.getItemInHand(hand);
                BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
                BlockPos clickedPos = blockHitResult.getBlockPos();
                Direction direction = blockHitResult.getDirection();
                BlockState blockstate = level.getBlockState(clickedPos);
                BlockPos blockPos;

                if (blockstate.getCollisionShape(level, clickedPos).isEmpty()) {
                    blockPos = clickedPos;
                } else {
                    blockPos = clickedPos.relative(direction);
                }

                boolean isBlockPlantable = level.getEntitiesOfClass(AbstractPlant.class, new AABB(clickedPos).inflate(0.1), AbstractPlant::ignorePacket).isEmpty();

                EntityType<?> entityType = this.getType(itemStack.getTag());
                var packetPlant = entityType.create((ServerLevel) level, itemStack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
                boolean isAquatic = level.getBlockState(blockPos).getBlock() instanceof LiquidBlock;
                if (isAquatic) {
                    isBlockPlantable = level.getEntitiesOfClass(AbstractPlant.class, new AABB(clickedPos).inflate(0.05, 1, 0.05)).isEmpty();
                }
                if (direction.equals(Direction.UP) && isBlockPlantable && packetPlant != null) {
                    if (itemStack.getOrCreateTag().getBoolean("ModifiedPacket")) {
                        return plantWithData(player, (ServerLevel) level, itemStack, clickedPos, blockstate);
                    }
                    if (packetPlant instanceof IUpgradePlant) return InteractionResultHolder.sidedSuccess(itemStack, true);
                    return plantPlant(level, player, hand, itemStack, clickedPos, entityType);
                }
                return plantingFailed(player);
            }
        }
        return super.use(level, player, hand);
    }

    public InteractionResultHolder<ItemStack> plantWithData(Player player, ServerLevel level, ItemStack stack, BlockPos pos, BlockState state) {
        Entity entity = getType(stack.getOrCreateTag()).create(level, stack.getOrCreateTag(), null, pos, MobSpawnType.SPAWN_EGG, true, false);
        if (deductSun(player) && entity instanceof Packetable packetable && packetable instanceof AbstractPlant plant && plant.isPlantableOn(state)) {
            packetable.loadFromPacketTag(stack.getOrCreateTag());
            packetable.setFromPacket(true);
            level.addFreshEntity(plant);
            SoundEvent soundEvent = FWSounds.PLANTING.get();
            if (plant.getType().is(FWTags.AQUATIC_PLANT)) soundEvent = FWSounds.PLANTING_AQUATIC.get();
            level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
            return InteractionResultHolder.success(stack);
        }
        return plantingFailed(player, true);
    }

    public InteractionResultHolder<ItemStack> plantPlant(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
        if (!level.isClientSide) {
            BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
            BlockPos blockPos = blockHitResult.getBlockPos();
            Direction direction = blockHitResult.getDirection();
            BlockPos blockPos1 = blockPos.relative(direction);
            var packetPlant = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
            boolean isAquatic = level.getBlockState(blockPos).getBlock() instanceof LiquidBlock;

            if (isAquatic) {
                pos = blockPos1.above();
            }

            if (packetPlant instanceof AbstractPlant plant && plant.isPlantableOn(level.getBlockState(blockPos)))
                if (packetPlant instanceof IUpgradePlant upgrade) {
                    player.displayClientMessage(Component.translatableWithFallback("item." + FWID + ".upgrade_plant_failed", "Plant on %s", upgrade.getPreUpgradePlant().getDescription()), true);
                    level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
                    return InteractionResultHolder.fail(stack);
                } else {
                    if (deductSun(player)) {
                        entityType.spawn((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), pos, MobSpawnType.SPAWN_EGG, true, true);
                        if (!player.getAbilities().instabuild) {
                            player.getItemInHand(hand).shrink(1);
                            player.getCooldowns().addCooldown(this, getCooldown());
                            player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
                        }
                        SoundEvent soundEvent = FWSounds.PLANTING.get();
                        if (packetPlant.getType().is(FWTags.AQUATIC_PLANT)) soundEvent = FWSounds.PLANTING_AQUATIC.get();
                        level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
                        return InteractionResultHolder.success(stack);
                    }
                    return plantingFailed(player, true);
                }
        }
        return plantingFailed(player);
    }

    public InteractionResult plantOnPlant(Level level, Player player, InteractionHand hand, ItemStack stack, Entity plant, Entity target, EntityType<?> entityType, boolean pot) {
        entityType.spawn((ServerLevel)level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), target.blockPosition(), MobSpawnType.SPAWN_EGG, pot, false);
        if (!player.getAbilities().instabuild) {
            player.getUseItem().shrink(1);
            player.getCooldowns().addCooldown(this, getCooldown());
            player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
        }
        level.playSound(null, plant.blockPosition(), FWSounds.PLANTING.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResult.SUCCESS;
    }

    public InteractionResultHolder<ItemStack> plantingFailed(Player player) {
        return plantingFailed(player, false);
    }

    public InteractionResultHolder<ItemStack> plantingFailed(Player player, boolean type) {
        Level level = player.level();
        String locName = type ? ".insufficient_sun" : ".invalid_planting";
        String backup = type ? "Not enough sun" : "Can't plant here";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResultHolder.consume(player.getItemInHand(player.getUsedItemHand()));
    }

    public int getSunCost() {
        return sunCost;
    }

    public int getCooldown() {
        return cooldown;
    }

    public boolean deductSun(Player player) {
        return tryTakeItems(player, new ItemStack(FWItems.SUN.get(), this.getSunCost()));
    }

    /// Credits: Crops 'n' Corpses ItemUtils
    public static boolean tryTakeItems(Player player, ItemStack stack) {
        if (player.getAbilities().instabuild) return true;
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack item : player.getInventory().items) {
            if (ItemStack.isSameItem(item, stack)) {
                stacks.add(item);
            }
        }
        if (stacks.stream().mapToInt(ItemStack::getCount).sum() >= stack.getCount()) {
            int count = stack.getCount();
            int iteration = 0;
            while (count > 0) {
                count -= stacks.get(iteration).getCount();
                player.getInventory().removeItem(player.getInventory().findSlotMatchingItem(stacks.get(iteration)), Math.min(stack.getCount(), stacks.get(iteration).getCount()));
                iteration++;
            }
            return true;
        }
        return false;
    }

    /// Credits: Crops 'n' Corpses SeedPacketItem
    protected <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player, InteractionHand hand) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            mob.setYRot(player.getYHeadRot());
            mob.setYHeadRot(player.getYHeadRot());
            mob.setYBodyRot(player.getYHeadRot());
        });
    }
}
