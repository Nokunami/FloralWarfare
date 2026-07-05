package nokunami.floral_warfare.common.item;

import com.google.common.collect.Maps;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.SunGetter;
import nokunami.floral_warfare.api.common.IUpgradePlant;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.FWItemEntity;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.inventory.tooltip.SeedPacketTooltip;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.entity.MobUtil.AttributeUtil.attributeUtil;
import static nokunami.floral_warfare.common.entity.MobUtil.*;

public class SeedPacketItem extends Item {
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

//    @Override
//    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) {
//        if (level != null && defaultType != null) {
//            var packetPlant = getType(stack.getOrCreateTag()).create(level);
//            if (packetPlant instanceof BasePlant plant) {
//                tooltip.add(Component.translatableWithFallback("desc." + FWID + ".packet.sun_cost", "Sun Cost: ", plant.getSunCost()).withStyle(ChatFormatting.GOLD));
//                plant.getPlantFamily().forEach(plantFamily -> plantFamily.addTooltip(tooltip));
//            }
//        }
//
//        CompoundTag tag = stack.getOrCreateTag();
//        boolean hasShiftDown = Screen.hasShiftDown();
//        if (tag.getBoolean("ModifiedPacket")) {
//            if (tag.contains("GardenerName"))
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener", "Grown by %s", tag.getString("GardenerName")).withStyle(ChatFormatting.GRAY));
//            if (tag.contains("Gardener") && hasShiftDown)
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener_uuid", "GardenerUUID: %s", tag.getUUID("Gardener")).withStyle(ChatFormatting.DARK_GRAY));
//            if (tag.contains("OwnerName"))
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner", "Owner: %s", tag.getString("OwnerName")).withStyle(ChatFormatting.GRAY));
//            if (tag.contains("Owner") && hasShiftDown)
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner_uuid", "OwnerUUID: %s", tag.getUUID("Owner")).withStyle(ChatFormatting.DARK_GRAY));
//            if (tag.contains("Gardener") || tag.contains("Owner")) tooltip.add(Component.literal("===").withStyle(ChatFormatting.BLUE));
//            if (tag.contains("PlantExp"))
//                tooltip.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tag.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
//            if (tag.contains("Caffeinated"))
//                tooltip.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.caffeinated", "Caffeinated")).withStyle(ChatFormatting.GRAY));
//            if (tag.contains("Morale"))
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tag.getInt("Morale")).withStyle(ChatFormatting.GRAY));
//            if (tag.contains("Personality"))
//                tooltip.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tag.getString("Personality"))).withStyle(ChatFormatting.GRAY));
//        }
//    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        return Optional.of(new SeedPacketTooltip(getType(stack.getOrCreateTag()), stack));
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var player = context.getPlayer();
            var itemStack = context.getItemInHand();
            var blockPos = context.getClickedPos();
            var direction = context.getClickedFace();
            var state = level.getBlockState(blockPos);
            if (state.getBlock() instanceof AbstractPotBlock pot)
                return plantOnPot(pot.getInteractions(), level, player, itemStack, blockPos);

            return planting(player, context.getLevel(), itemStack, blockPos, direction);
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
                var result = planting(player, level, itemStack, pos, player.getDirection());
                if (result == InteractionResult.SUCCESS) {
                    player.awardStat(Stats.ITEM_USED.get(this));
                    return InteractionResultHolder.consume(itemStack);
                } else return InteractionResultHolder.pass(itemStack);
            } else return InteractionResultHolder.fail(itemStack);
        }
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
        var level = player.level();
        if (!level.isClientSide()) {
            var pos = target.blockPosition();
            var entity = getType(stack.getTag()).create((ServerLevel) level, stack.getOrCreateTag(), getConsumer((ServerLevel) level, stack, player), pos, MobSpawnType.SPAWN_EGG, true, true);
            if (entity instanceof IUpgradePlant upgradePlant && !isPacketModified(stack)) {
                if (!isPlantUpgradable(entity, target))
                    return upgradeFailedMsg(player, entity, 0);
                else {
                    if (!deductSun(player, getSunCost(entity)))
                        return plantingFailed(player, 0);
                    if (!upgradePlant.extraUpgradeConditions(player, (AbstractPlant) target))
                        return upgradeFailedMsg(player, entity, 1);
                    upgradePlant.extraConditions((AbstractPlant) target);
                    convertPlant(entity, target);
                    addCooldown(player, stack.getItem(), getSeedPacketCooldown(entity));
                    if (!/*player.getAbilities().instabuild*/playerInstaBuild(player)) stack.shrink(1);
                    level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
                    playPlantingSound(entity);
                    return InteractionResult.CONSUME;
                }
            }
        }
        return super.interactLivingEntity(stack, player, target, hand);
    }

    public InteractionResult planting(Player player, Level level, ItemStack stack, BlockPos pos, Direction direction) {
        var state = level.getBlockState(pos);
        BlockPos spawnPos = state.getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(direction);

        final boolean shouldOffsetYMore = !Objects.equals(pos, spawnPos) && direction == Direction.UP;
        var entity = getType(stack.getTag()).create((ServerLevel) level, stack.getOrCreateTag(), getConsumer((ServerLevel) level, stack, player), spawnPos, MobSpawnType.SPAWN_EGG, true, shouldOffsetYMore);
        state = level.getBlockState(spawnPos);
        if (isAnUpgradePlant(entity) && !isPacketModified(stack) && !player.isCreative())
            return upgradeFailedMsg(player, entity, 0);
        if (!isPlantableOn(entity, state, pos, spawnPos, stack))
            return plantingFailed(player, 1);
        if (!checkForSpace(entity))
            return plantingFailed(player, 2);
        if (!deductSun(player, getSunCost(entity)))
            return plantingFailed(player, 0);

        spawnPlant(player, stack, level, spawnPos, shouldOffsetYMore, false);
        return InteractionResult.CONSUME;
    }

    public InteractionResult plantOnPot(Map<Item, PotInteraction> interaction, Level level, Player player, ItemStack stack, BlockPos pos) {
        EntityType<?> entityType = getType(stack.getTag());

        var entity = entityType.create((ServerLevel) level, stack.getOrCreateTag(), getConsumer((ServerLevel) level, stack, player), pos, MobSpawnType.SPAWN_EGG, true, true);
        if (isAnUpgradePlant(entity) && !isPacketModified(stack) && !player.isCreative())
            return upgradeFailedMsg(player, entity, 0);
        if (!isPottableOn(entity, interaction, stack))
            return plantingFailed(player, 1);
        if (!checkForSpace(entity))
            return plantingFailed(player, 2);
        if (!deductSun(player, getSunCost(entity)))
            return plantingFailed(player, 0);

        spawnPlant(player, stack, level, pos, true, true);
        return InteractionResult.CONSUME;
    }

    public void spawnPlant(Player player, ItemStack stack, Level level, BlockPos pos, boolean shouldOffsetMore, boolean pot) {
        var tag = stack.getOrCreateTag();
        var entityType = getType(stack.getTag());
        var entity = entityType.create((ServerLevel) level, tag, getConsumer((ServerLevel) level, stack, player), pos, MobSpawnType.SPAWN_EGG, true, shouldOffsetMore);
        if (entity != null) {
            loadPacketData(entity, tag);
            if (pot) setPotBeforePlanting(entity, pos);
            level.addFreshEntity(entity);
            addCooldown(player, stack.getItem(), getSeedPacketCooldown(entity));
            if (!/*player.getAbilities().instabuild*/playerInstaBuild(player)) stack.shrink(1);
            playPlantingSound(entity);
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
    }

    public void addCooldown(Player player, Item item, int cooldown) {
        if (!(/*player.getAbilities().instabuild*/ playerInstaBuild(player) || FWGameRules.disableSeedPacketCooldown(player.level())))
            player.getCooldowns().addCooldown(item, (int) (cooldown * attributeUtil(player, FWAttributes.PACKET_COOLDOWN).doubleDefaultValue()));
    }

    public InteractionResult plantingFailed(Player player, int type) {
        Level level = player.level();
        String locName = type == 0 ? ".insufficient_sun" : type == 1 ? ".invalid_planting" : type == 2 ? ".already_planted" : ".invalid_planting_pot";
        String backup = type == 0 ? "Not enough sun" : type == 1 ? "Can't plant here" : type == 2 ? "Area occupied" : "Must be planted on Pot";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResult.FAIL;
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