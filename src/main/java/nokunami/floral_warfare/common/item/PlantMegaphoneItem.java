package nokunami.floral_warfare.common.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.common.entity.MobUtil.levelPlaySound;

public class PlantMegaphoneItem extends Item {
    public String sitStr = "Sit";
    public String standStr = "Stand";

    public PlantMegaphoneItem(Properties properties) { super(properties); }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand hand) {
        List<AbstractPlant> list = level.getEntitiesOfClass(AbstractPlant.class, new AABB(player.blockPosition()).inflate(16));
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.getOrCreateTag().isEmpty()) setCommand(itemStack, sitStr);
        if (player.isSecondaryUseActive()) {
            if (isCommand(itemStack, sitStr)) {
                setCommand(itemStack, standStr);
                player.displayClientMessage(Component.literal("1"), true);
            } else {
                setCommand(itemStack, sitStr);
                player.displayClientMessage(Component.literal("0"), true);
            }
        } else if (isCommand(itemStack, sitStr) || isCommand(itemStack, standStr)) {
            player.startUsingItem(hand);
            levelPlaySound(level, player.blockPosition(), SoundEvents.NOTE_BLOCK_BANJO, SoundSource.PLAYERS, 1, 1);
            for (AbstractPlant plant : list) {
                if (!plant.isPlantSleeping() && plant.isTamed() && plant.isOwnedBy(player)) {
                    plant.sit(player, isCommand(itemStack, sitStr), false);
                }
            }
            if (isCommand(itemStack, sitStr)) {
                setCommand(itemStack, standStr);
                player.displayClientMessage(Component.literal("Command: Sit"), true);
            } else if (isCommand(itemStack, standStr)) {
                setCommand(itemStack, sitStr);
                player.displayClientMessage(Component.literal("Command: Stand"), true);
            }
        }
        return InteractionResultHolder.consume(itemStack);
    }

    @Override
    public @NotNull Component getName(@NotNull ItemStack stack) {
        return Component.translatable(getDescriptionId(stack)).append(Component.translatableWithFallback("item.floral_warfare.plant_megaphone.desc", " %s", getCommandText(stack)));
    }

    public Component getCommandText(ItemStack stack) {
        return getCommand(stack).equals(sitStr) ?
                Component.translatableWithFallback("plant_command.sit", "[ Sit ]") :
                Component.translatableWithFallback("plant_command.stand", "[ Stand ]");
    }

    public static void setCommand(ItemStack stack, String s) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putString("Command", s);
    }

    public static String getCommand(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getString("Command");
    }

    public static boolean isCommand(ItemStack stack, String s) { return getCommand(stack).equals(s); }

    @Override public int getUseDuration(@NotNull ItemStack stack) { return 72000; }
    @Override public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) { return UseAnim.TOOT_HORN; }
}