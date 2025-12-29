package nokunami.floral_warfare.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.sprout.Sprout;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SproutItem extends SeedPacketItem {

    public SproutItem(Supplier<? extends EntityType<? extends Sprout>> plantType) {
        super(plantType, 0, new Properties());
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        if (!level.isClientSide) {
            if (defaultType != null) {
                ItemStack itemStack = player.getItemInHand(hand);
                BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
                BlockPos clickedPos = blockHitResult.getBlockPos();
                Direction direction = blockHitResult.getDirection();

                boolean isBlockPlantable = level.getEntitiesOfClass(Sprout.class, new AABB(clickedPos).inflate(0.1), p -> p instanceof Sprout).isEmpty();

                EntityType<?> entityType = this.getType(itemStack.getTag());

                if (direction.equals(Direction.UP) && isBlockPlantable) {
                    return plantPlant(level, player, hand, itemStack, clickedPos, entityType);
                }
                return plantingFailed(player, hand);
            }
        }
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) { }

    @Override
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

//            if (packetPlant instanceof BasePlant plant && plant.isPlantableOn(level.getBlockState(blockPos))) {
//                entityType.spawn((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), pos, MobSpawnType.SPAWN_EGG, true, true);
//                if (!player.getAbilities().instabuild) stack.shrink(1);
//                SoundEvent soundEvent = plant.getPacketSound();
//                level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
//                return InteractionResultHolder.sidedSuccess(createEmptyPacket(stack, player, new ItemStack(FWItems.SEED_PACKET.get())), level.isClientSide());
//            }
            if (packetPlant instanceof Sprout plant && !(level.getBlockState(blockPos).getBlock() instanceof LiquidBlock)) {
                entityType.spawn((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, stack, player, hand), pos, MobSpawnType.SPAWN_EGG, true, true);
                if (!player.getAbilities().instabuild) stack.shrink(1);
                SoundEvent soundEvent = FWSounds.PLANTING.get();
                level.playSound(null, pos, soundEvent, SoundSource.PLAYERS, 0.5F, 1);
                return InteractionResultHolder.sidedSuccess(createEmptyPacket(stack, player, ItemStack.EMPTY), level.isClientSide());
            }
        }
        return plantingFailed(player, hand, false);
    }

    @Override
    protected <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player, InteractionHand hand) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            mob.setYRot(player.getYHeadRot());
            mob.setYHeadRot(player.getYHeadRot());
            mob.setYBodyRot(player.getYHeadRot());
            if (mob instanceof Sprout sprout) sprout.setGardenerUUID(player.getUUID());
        });
    }
}
