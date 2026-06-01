package nokunami.floral_warfare.common.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWGardenRaiders;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class BrainFlagItem extends Item {

    public BrainFlagItem() {
        super(new Properties());
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (level instanceof ServerLevel serverLevel) {
//            ((FWServerLevelAccessor) serverLevel).FW$getGardenRaids().createOrExtendRaid((ServerPlayer) player, FWGardenRaiders.TEST);
            GRUtil(serverLevel).get().createOrExtendRaid((ServerPlayer) player, FWGardenRaiders.TEST);
            return InteractionResultHolder.consume(itemStack);
        }
        return super.use(level, player, hand);
    }
}
