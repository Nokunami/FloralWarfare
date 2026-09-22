package nokunami.floral_warfare.common.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.DefaultNewRaiderInstances;
import nokunami.floral_warfare.common.registries.FWGardenRaiders;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class BrainFlagItem extends Item {
    Supplier<RaidGroup> group;

    public BrainFlagItem() { this(FWGardenRaiders.TEST); }

    public BrainFlagItem(Supplier<RaidGroup> group) { this(group, new Properties()); }

    public BrainFlagItem(Supplier<RaidGroup> groupSupplier, Properties properties) {
        super(properties);
        group = groupSupplier;
    }

    public RaidGroup getGroup() { return group.get(); }

    public nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.RaidGroup group() { return nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.RaidGroup.FALLBACK; }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        player.startUsingItem(hand);
        return super.use(level, player, hand);
    }

    @Override
    public void releaseUsing(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity, int timeCharged) {
        if (level instanceof ServerLevel serverLevel && entity instanceof ServerPlayer player)
            GRUtil(serverLevel).get().createOrExtendRaid(player, FWGardenRaiders.TEST, stack);
        super.releaseUsing(stack, level, entity, timeCharged);
    }

    @Override public int getUseDuration(@NotNull ItemStack stack) { return 72000; }

    @Override public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) { return UseAnim.BOW; }
}