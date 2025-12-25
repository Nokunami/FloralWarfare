package nokunami.floral_warfare.common.item;

import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static net.minecraft.core.Direction.UP;

public class AbstractPacketItem extends Item {
    public static final List<AbstractPacketItem> SEED_PACKET = new ArrayList<>();
    public static final Map<EntityType<? extends Mob>, AbstractPacketItem> PACKETED_BY_ID = Maps.newIdentityHashMap();
    public static final Map<EntityType<? extends Mob>, AbstractPacketItem> PACKETED_TYPE_MAP = new IdentityHashMap<>();
    public final int packetCost;
    public final int packetCooldown;
    public final boolean directionalPlacement;
    public final Supplier<? extends EntityType<? extends Mob>> defaultType;

    public AbstractPacketItem(Supplier<? extends EntityType<? extends Mob>> entityType, int cost, int cooldown, boolean directional, Properties properties) {
        super(properties);
        packetCost = cost;
        packetCooldown = cooldown;
        defaultType = entityType;
        directionalPlacement = directional;

        if (entityType != null) SEED_PACKET.add(this);
    }

    public static AbstractPacketItem fromEntityType(@Nullable EntityType<?> type) {
        AbstractPacketItem ret = PACKETED_TYPE_MAP.get(type);
        return ret != null ? ret : PACKETED_BY_ID.get(type);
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
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack packet = player.getItemInHand(hand);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.ANY);
        BlockPos clickedPos = hitResult.getBlockPos();
        Direction direction = hitResult.getDirection();
        BlockState blockstate = level.getBlockState(clickedPos);
        BlockPos blockPos;

        if (blockstate.getCollisionShape(level, clickedPos).isEmpty()) blockPos = clickedPos;
        else blockPos = clickedPos.relative(direction);

        if (!level.isClientSide) {
            if (defaultType != null) {
                if (direction.equals(UP) || directionalPlacement) {

                }
            }
        }
        return super.use(level, player, hand);
    }
}