package nokunami.floral_warfare.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.FWItemEntity;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;
import nokunami.floral_warfare.common.inventory.tooltip.SeedPacketTooltip;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SproutItem extends SeedPacketItem {

    public SproutItem(Supplier<? extends EntityType<? extends AbstractSprout>> plantType) { super(plantType, new Properties()); }

    @Override public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) { }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var player = context.getPlayer();
            var itemStack = context.getItemInHand();
            var blockPos = context.getClickedPos();
            var state = level.getBlockState(blockPos);
            if (state.getBlock() instanceof AbstractPotBlock pot)
                return plantOnPot(pot.getInteractions(), level, player, itemStack, blockPos);
            else {
                if (player != null) return plantingFailed(player, 3);
                return InteractionResult.PASS;
            }
        }
    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        return Optional.empty();
//        getType()
//        return getPlantId(stack) != null ? Optional.of(new SeedPacketTooltip(getType(stack.getOrCreateTag()), stack)) : Optional.empty();
    }

    public static void setPlantId(ItemStack stack, String plantId) {
        var tag = stack.getOrCreateTag();
        tag.putString("PlantId", plantId);
    }
    public static String getPlantId(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        return tag.getString("PlantId");
    }

    @Override
    public  <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            mob.setYRot(player.getYHeadRot());
            mob.setYHeadRot(player.getYHeadRot());
            mob.setYBodyRot(player.getYHeadRot());
            if (mob instanceof AbstractSprout sprout) {
                sprout.setGardenerUUID(player.getUUID());
                sprout.setPlantTypeId(getPlantId(stack));
            }
        });
    }
}
