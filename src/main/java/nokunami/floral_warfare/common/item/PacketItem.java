package nokunami.floral_warfare.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface PacketItem {

    boolean spawnConditions();

    boolean defaultType();

    EntityType<?> getType(CompoundTag pNbt);

    InteractionResultHolder<ItemStack> spawnFromPacket(Level level, Player player, InteractionHand hand, ItemStack stack, BlockPos clickedPos, EntityType<?> entityType);

    InteractionResultHolder<ItemStack> errorPacket();
}
