package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IUpgradePlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class UpgradePacketItem extends Item {
    public final Supplier<? extends EntityType<? extends IUpgradePlant>> plant;

    public UpgradePacketItem(Supplier<? extends EntityType<? extends IUpgradePlant>> type, Properties properties) {
        super(properties);
        plant = type;
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity entity, @NotNull InteractionHand hand) {
        Level level = player.level();
        if (!level.isClientSide) {
            var packet = plant.get().create((ServerLevel) level, stack.getTag(), getConsumer((ServerLevel) level, player.getItemInHand(hand), player, hand), player.blockPosition(), MobSpawnType.CONVERSION, true, true);
            if (packet != null && entity instanceof AbstractPlant abstractPlant) {
                var preUpgrade = packet.getPreUpgradePlant().create(level);
                var upgrade = packet.getUpgradedPlant().create(level);
                if (preUpgrade != null && upgrade instanceof AbstractPlant upgradedPlant && preUpgrade.getType() == abstractPlant.getType()) {
                    packet.extraConditions(abstractPlant);
                    abstractPlant.convertPlant(packet.getUpgradedPlant(), true);
                    addCooldown(player, this, upgradedPlant.getPacketCooldown());
                    ItemStack emptyPacket = ItemUtils.createFilledResult(stack, player, FWItems.SEED_PACKET.get().getDefaultInstance());
                    player.drop(emptyPacket, true);
                    stack.shrink(1);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.interactLivingEntity(stack, player, entity, hand);
    }

    public InteractionResultHolder<ItemStack> upgradeFailed(Player player, InteractionHand hand, boolean type) {
        Level level = player.level();
        String locName = type ? ".insufficient_sun" : ".invalid_planting";
        String backup = type ? "Not enough sun" : "Can't plant here";
        player.displayClientMessage(Component.translatableWithFallback("item." + FWID + locName, backup).withStyle(ChatFormatting.RED), true);
        level.playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResultHolder.fail(player.getItemInHand(hand));
    }

    public void addCooldown(Player player, Item item, int cooldown) {
        if (!(player.getAbilities().instabuild || FWGameRules.disableSeedPacketCooldown(player.level()))) player.getCooldowns().addCooldown(item, cooldown);
    }

    protected <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player, InteractionHand hand) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            mob.setYRot(player.getYHeadRot());
            mob.setYHeadRot(player.getYHeadRot());
            mob.setYBodyRot(player.getYHeadRot());
        });
    }
}