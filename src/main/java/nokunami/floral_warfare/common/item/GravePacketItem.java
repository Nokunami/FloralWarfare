package nokunami.floral_warfare.common.item;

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
import nokunami.floral_warfare.common.entity.zombies.IZombieSpawner;
import nokunami.floral_warfare.common.entity.zombies.ZombieHolder;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public class GravePacketItem extends Item {
    public static final List<GravePacketItem> GRAVE_PACKET = new ArrayList<>();
    public static final Map<IZombieSpawner, GravePacketItem> ZOMBIE_IDS = new IdentityHashMap<>();
    public static final Map<IZombieSpawner, GravePacketItem> ZOMBIE_MAP = new IdentityHashMap<>();
    public final IZombieSpawner defaultType;

    public GravePacketItem(IZombieSpawner zombie) { this(zombie, new Properties()); }
    public GravePacketItem(IZombieSpawner zombie, Properties properties) {
        super(properties);
        defaultType = zombie;
        if (zombie != null) GRAVE_PACKET.add(this);
    }

    public static GravePacketItem fromEntityType(@Nullable AbstractBrainMuncher brainMuncher) {
        AtomicReference<IZombieSpawner> re = new AtomicReference<>();
        ZOMBIE_MAP.forEach((holder, packet) -> {
//            if (brainMuncher != null && holder.getZombie() == brainMuncher.getType())
            if (brainMuncher != null && holder.match(brainMuncher))
                re.set(holder);
        });
        GravePacketItem ret = ZOMBIE_MAP.get(re.get());
        return ret != null ? ret : ZOMBIE_IDS.get(re.get());
    }

    public EntityType<?> getType(CompoundTag pNbt) {
        if (pNbt != null && pNbt.contains("EntityTag", 10)) {
            CompoundTag compoundtag = pNbt.getCompound("EntityTag");
            if (compoundtag.contains("id", 8)) {
                return EntityType.byString(compoundtag.getString("id")).orElse(getZombieHolder().getZombie());
            }
        }

        return getZombieHolder().getZombie();
    }

    protected IZombieSpawner getZombieHolder() { return defaultType; }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var player = context.getPlayer();
            var itemStack = context.getItemInHand();
            var blockPos = context.getClickedPos();
            var direction = context.getClickedFace();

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
            getZombieHolder().applyEquipment(entity);
            level.addFreshEntity(entity);
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
    }
}
