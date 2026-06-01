package nokunami.floral_warfare.common.item;

import com.google.common.collect.Maps;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.SunGetter;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.FWItemEntity;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.entity.MobUtil.AttributeUtil.attributeUtil;
import static nokunami.floral_warfare.common.entity.MobUtil.isPlantableOn;

public class SeedPacketItem extends Item /*implements PacketItem*/ {
    public static final List<SeedPacketItem> SEED_PACKET = new ArrayList<>();
    public static final Map<EntityType<? extends AbstractPlant>, SeedPacketItem> PLANT_BY_ID = Maps.newIdentityHashMap();
    public static final Map<EntityType<? extends AbstractPlant>, SeedPacketItem> PLANT_TYPE_MAP = new IdentityHashMap<>();
    public final Supplier<? extends EntityType<? extends AbstractPlant>> defaultType;

    public SeedPacketItem(Supplier<? extends EntityType<? extends AbstractPlant>> plantType, Properties properties) {
        super(properties);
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
                return EntityType.byString(compoundtag.getString("id")).orElse(getDefaultType());
            }
        }

        return getDefaultType();
    }

    protected EntityType<?> getDefaultType() { return defaultType.get(); }

    @Override public boolean hasCustomEntity(ItemStack stack) { return stack.getOrCreateTag().contains("ModifiedPacket"); }

    @Override
    public @Nullable Entity createEntity(Level level, Entity location, ItemStack stack) {
        return FWItemEntity.instance(level, location, stack);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
        if (level != null && defaultType != null) {
            var packetPlant = getType(stack.getOrCreateTag()).create(level);
            if (packetPlant instanceof BasePlant plant) {
                tooltip.add(Component.translatableWithFallback("desc." + FWID + ".packet.sun_cost", "Sun Cost: ", plant.getSunCost()).withStyle(ChatFormatting.GOLD));
                if (!MobUtil.famTLid(plant.getType()).equals("none")) tooltip.add(MobUtil.plantFam(plant.getType()));
            }
        }

        CompoundTag tag = stack.getOrCreateTag();
        boolean hasShiftDown = Screen.hasShiftDown();
        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("GardenerName"))
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener", "Grown by %s", tag.getString("GardenerName")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Gardener") && hasShiftDown)
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener_uuid", "GardenerUUID: %s", tag.getUUID("Gardener")).withStyle(ChatFormatting.DARK_GRAY));
            if (tag.contains("OwnerName"))
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner", "Owner: %s", tag.getString("OwnerName")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Owner") && hasShiftDown)
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner_uuid", "OwnerUUID: %s", tag.getUUID("Owner")).withStyle(ChatFormatting.DARK_GRAY));
            if (tag.contains("Gardener") || tag.contains("Owner")) tooltip.add(Component.literal("===").withStyle(ChatFormatting.BLUE));
            if (tag.contains("PlantExp"))
                tooltip.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tag.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Caffeinated"))
                tooltip.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.caffeinated", "Caffeinated")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Morale"))
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tag.getInt("Morale")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Personality"))
                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tag.getString("Personality"))).withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var itemstack = context.getItemInHand();
            var blockpos = context.getClickedPos();
            var direction = context.getClickedFace();
            var state = level.getBlockState(blockpos);
            if (state.getBlock() instanceof AbstractPotBlock) return InteractionResult.PASS;

            BlockPos spawnPos = state.getCollisionShape(level, blockpos).isEmpty() ? blockpos : blockpos.relative(direction);

            EntityType<?> entitytype = getType(itemstack.getTag());
            if (!isPlantableOn(entitytype.create(level), level.getBlockState(spawnPos.below()), blockpos, spawnPos)) return InteractionResult.FAIL;

            if (entitytype.spawn((ServerLevel)level, itemstack, context.getPlayer(), spawnPos, MobSpawnType.SPAWN_EGG, true, !Objects.equals(blockpos, spawnPos) && direction == Direction.UP) != null) {
                itemstack.shrink(1);
                level.gameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, blockpos);
            }

            return InteractionResult.CONSUME;
        }
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass(itemStack);
        } else if (!(level instanceof ServerLevel)) {
            return InteractionResultHolder.success(itemStack);
        } else {
            BlockPos pos = hitResult.getBlockPos();
            if (!(level.getBlockState(pos).getBlock() instanceof LiquidBlock)) {
                return InteractionResultHolder.pass(itemStack);
            } else if (level.mayInteract(player, pos) && player.mayUseItemAt(pos, hitResult.getDirection(), itemStack)) {
                EntityType<?> entitytype = getType(itemStack.getTag());
                Entity entity = entitytype.spawn((ServerLevel)level, itemStack, player, pos, MobSpawnType.SPAWN_EGG, false, false);

                if (entity == null) {
                    return InteractionResultHolder.pass(itemStack);
                } else {
                    if (!isPlantableOn(entity, level.getBlockState(pos), pos, pos)) return InteractionResultHolder.fail(itemStack);
                    if (!player.getAbilities().instabuild) {
                        itemStack.shrink(1);
                    }

                    player.awardStat(Stats.ITEM_USED.get(this));
                    level.gameEvent(player, GameEvent.ENTITY_PLACE, entity.position());
                    return InteractionResultHolder.consume(itemStack);
                }
            } else return InteractionResultHolder.fail(itemStack);
        }
    }

//    public InteractionResultHolder<ItemStack> plantPlant(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
//        if (!level.isClientSide) {
//            BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
//            BlockPos blockPos = blockHitResult.getBlockPos();
//            Direction direction = blockHitResult.getDirection();
//            BlockPos relativePos = blockPos.relative(direction);
//            var packetPlant = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
//            boolean isAquatic = level.getBlockState(blockPos).getBlock() instanceof LiquidBlock;
//
//            if (isAquatic) pos = relativePos.above();
//
//            if (packetPlant instanceof BasePlant plant) {
////                if (!plant.isPlantableOn(level.getBlockState(blockPos))) {
//                var state = level.getBlockState(pos);
//                if (!plant.isPlantableOn(level, , , state, state.getCollisionShape(level, pos))) {
//                    return plantingFailed(player, hand, false);
//                } else if (deductSun(player, plant.getSunCost())) {
////                    if (stack.getOrCreateTag().contains("ModifiedPacket")) plantWithData((ServerLevel) level, stack, pos, false);
////                    else entityType.spawn((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), pos, MobSpawnType.SPAWN_EGG, true, true);
//                    spawnPlant(entityType, player, stack, level, pos, false);
//                    addCooldown(player, this, plant.getPacketCooldown());
//                    if (!isAquatic) plant.plantedParticle();
//                    level.playSound(null, pos, plant.getPacketSound(), SoundSource.PLAYERS, 0.5F, 1);
//                    return InteractionResultHolder.sidedSuccess(createEmptyPacket(stack, player, new ItemStack(FWItems.SEED_PACKET.get())), level.isClientSide());
//                }
//            }
//        }
//        return plantingFailed(player, hand, true);
//    }
//    public InteractionResult plantPlant1(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
//        if (!level.isClientSide) {
//            BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
//            BlockPos blockPos = blockHitResult.getBlockPos();
//            Direction direction = blockHitResult.getDirection();
//            BlockPos relativePos = blockPos.relative(direction);
//            var packetPlant = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
//            boolean isAquatic = level.getBlockState(blockPos).getBlock() instanceof LiquidBlock;
//
//            if (isAquatic) pos = relativePos.above();
//
//            if (packetPlant instanceof BasePlant plant) {
////                if (!plant.isPlantableOn(level.getBlockState(blockPos))) {
//                var state = level.getBlockState(pos);
//                if (!plant.isPlantableOn(level, , , state, state.getCollisionShape(level, pos))) {
//                    return plantingFailed(player, false);
//                } else if (deductSun(player, plant.getSunCost())) {
//                    spawnPlant(entityType, player, stack, level, pos, false);
//                    addCooldown(player, this, plant.getPacketCooldown());
//                    if (!isAquatic) plant.plantedParticle();
//                    level.playSound(null, pos, plant.getPacketSound(), SoundSource.PLAYERS, 0.5F, 1);
//                    stack.shrink(1);
//                    return InteractionResult.SUCCESS;
//                }
//            }
//        }
//        return plantingFailed(player, true);
//    }
//    public InteractionResult planting(Level level, Player player, ItemStack stack, BlockPos pos, Direction clickedPos) {
//        if (!(level instanceof ServerLevel || player != null)) return InteractionResult.FAIL;
//
//        if (level instanceof ServerLevel serverLevel) {
//            boolean isAquatic = level.getBlockState(pos).getBlock() instanceof LiquidBlock;
//            var entityType = getDefaultType();
//            var spawnPos = level.getBlockState(pos).getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(clickedPos);
//            var packetPlant = entityType.create(serverLevel, stack.getTag(), getConsumer(serverLevel, stack, player), spawnPos, MobSpawnType.SPAWN_EGG, isAquatic, true);
//
////            if (isAquatic) pos = relativePos.above();
//
//            if (packetPlant instanceof BasePlant plant) {
////                if (!plant.isPlantableOn(level.getBlockState(pos))) {
//                var state = level.getBlockState(pos);
//                if (!plant.isPlantableOn(level, , , state, state.getCollisionShape(level, pos))) {
//                    return plantingFailed(player, false);
//                } else if (deductSun(player, plant.getSunCost())) {
//                    spawnPlant(entityType, player, stack, level, pos, false);
//                    addCooldown(player, this, plant.getPacketCooldown());
//                    if (!isAquatic) plant.plantedParticle();
//                    level.playSound(null, spawnPos, plant.getPacketSound(), SoundSource.PLAYERS, 0.5F, 1);
//                    stack.shrink(1);
//                    return InteractionResult.SUCCESS;
//                }
//            }
//        }
//        return plantingFailed(player, true);
//    }

    public InteractionResult plantOnPot(Map<Item, PotInteraction> interaction, Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, EntityType<?> entityType) {
        BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        BlockPos blockPos = blockHitResult.getBlockPos();
        Direction direction = blockHitResult.getDirection();
        BlockPos relativePos = blockPos.relative(direction);
        var packetPlant = entityType.create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player), player.blockPosition(), MobSpawnType.SPAWN_EGG, true, true);
        boolean isAquatic = level.getBlockState(blockPos).getBlock() instanceof LiquidBlock;

        if (packetPlant instanceof BasePlant plant) {
            if (!plant.isPlantableOn(interaction)) {
                return plantingFailed(player, hand, false).getResult();
            } else if (deductSun(player, plant.getSunCost())) {
                spawnPlant(entityType, player, stack, level, pos, true);
                addCooldown(player, this, plant.getPacketCooldown());
                SoundEvent soundEvent = plant.getPacketSound();
                if (!isAquatic) plant.plantedParticle();
                level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
                return InteractionResultHolder.sidedSuccess(createEmptyPacket(stack, player, new ItemStack(FWItems.SEED_PACKET.get())), level.isClientSide()).getResult();
            }
        }
        return plantingFailed(player, hand, true).getResult();
    }

    public void spawnPlant(EntityType<?> entityType, Player player, ItemStack stack, Level level, BlockPos pos, boolean pot) {
        var tag = stack.getOrCreateTag();
        if (tag.contains("ModifiedPacket")) {
            var entity = entityType.create((ServerLevel) level, tag, null, pos, MobSpawnType.SPAWN_EGG, true, false);
            if (entity instanceof BasePlant plant) {
                if (pot) plant.setPotPos(pos);
                plant.loadFromPacketTag(stack.getOrCreateTag());
                level.addFreshEntity(plant);
            }
        } else {
            var planted = entityType.spawn((ServerLevel) level, tag, getConsumer((ServerLevel) level, stack, player), pos, MobSpawnType.SPAWN_EGG, true, true);
            if (planted instanceof AbstractPlant plant) {
                if (pot) {
                    plant.setPotPos(pos);
                    if (plant.isOrderedToSit()) plant.sit(player, false, false);
                }
            }
        }
    }

//    public InteractionResultHolder<ItemStack> plantWithData(ServerLevel level, Player player, InteractionHand hand, ItemStack stack, BlockPos pos, BlockState state) {
//        Entity entity = getType(stack.getOrCreateTag()).create(level, stack.getOrCreateTag(), null, pos, MobSpawnType.SPAWN_EGG, true, false);
//
//        boolean isAquatic = level.getBlockState(pos).getBlock() instanceof LiquidBlock;
//        if (isAquatic) pos = pos.above();
//
//        if (deductSun(player) && entity instanceof Packetable packetable && packetable instanceof AbstractPlant plant && plant.isPlantableOn(state)) {
//            packetable.loadFromPacketTag(stack.getOrCreateTag());
//            packetable.setFromPacket(true);
//            level.addFreshEntity(plant);
//            if (!player.getAbilities().instabuild) {
//                player.getItemInHand(hand).shrink(1);
//                player.getCooldowns().addCooldown(this, getCooldown());
//                player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
//            }
//            SoundEvent soundEvent = FWSounds.PLANTING.get();
//            if (plant.getType().is(FWTags.AQUATIC_PLANT)) soundEvent = FWSounds.PLANTING_AQUATIC.get();
//            level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
//            return InteractionResultHolder.success(stack);
//        }
//        return plantingFailed(player, hand, true);
//    }

    public void addCooldown(Player player, Item item, int cooldown) {
        if (!(player.getAbilities().instabuild || FWGameRules.disableSeedPacketCooldown(player.level())))
            player.getCooldowns().addCooldown(item, (int) (cooldown * attributeUtil(player, FWAttributes.PACKET_COOLDOWN).doubleDefaultValue()));
    }

    protected ItemStack createEmptyPacket(ItemStack pBottleStack, Player pPlayer, ItemStack pFilledBottleStack) {
        pPlayer.awardStat(Stats.ITEM_USED.get(this));
        if (pPlayer.getAbilities().instabuild) return pBottleStack;
        else return ItemUtils.createFilledResult(pBottleStack, pPlayer, pFilledBottleStack);
    }

    public InteractionResult plantOnPlant(Level level, Player player, InteractionHand hand, ItemStack stack, Entity plant, Entity target, EntityType<?> entityType, boolean pot) {
        entityType.spawn((ServerLevel)level, stack.getTag(), getConsumer((ServerLevel) level, stack, player), target.blockPosition(), MobSpawnType.SPAWN_EGG, pot, false);
//        if (!player.getAbilities().instabuild) {
//            player.getUseItem().shrink(1);
//            player.getCooldowns().addCooldown(this, getCooldown());
//            player.addItem(new ItemStack(FWItems.SEED_PACKET.get()));
//        }
        addCooldown(player, this, 0);
        level.playSound(null, plant.blockPosition(), FWSounds.PLANTING.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResult.SUCCESS;
    }

    public InteractionResultHolder<ItemStack> plantingFailed(Player player, InteractionHand hand) {
        return plantingFailed(player, hand, false);
    }

    public InteractionResult plantingFailed(Player player, boolean type) {
        Level level = player.level();
        String locName = type ? ".insufficient_sun" : ".invalid_planting";
        String backup = type ? "Not enough sun" : "Can't plant here";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResult.FAIL;
    }
    public InteractionResultHolder<ItemStack> plantingFailed(Player player, InteractionHand hand, boolean type) {
        Level level = player.level();
        String locName = type ? ".insufficient_sun" : ".invalid_planting";
        String backup = type ? "Not enough sun" : "Can't plant here";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResultHolder.fail(player.getItemInHand(hand));
    }

    public boolean deductSun(Player player, int cost) { return SunGetter.getSunFrom(player, cost); }

    /// Credits: Crops 'n' Corpses SeedPacketItem
    public <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            float y = player.getDirection().getOpposite().toYRot();
            mob.setYRot(y);
            mob.setYHeadRot(y);
            mob.setYBodyRot(y);
        });
    }
}