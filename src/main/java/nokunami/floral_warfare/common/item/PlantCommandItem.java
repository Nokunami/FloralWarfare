package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class PlantCommandItem extends Item {
    public String sitStr = "Sit";
    public String standStr = "Stand";

    public PlantCommandItem(Properties properties) { super(properties); }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        List<AbstractPlant> list = level.getEntitiesOfClass(AbstractPlant.class, new AABB(player.blockPosition()).inflate(16));
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.getOrCreateTag().isEmpty()) setCommand(itemStack, sitStr);
        if (player.isSecondaryUseActive()) {
            if (isCommand(itemStack, sitStr)) {
                setCommand(itemStack, standStr);
                player.displayClientMessage(Component.literal("1"), true);
            } else/* if (isCommand(itemStack, standStr))*/ {
                setCommand(itemStack, sitStr);
                player.displayClientMessage(Component.literal("0"), true);
            }
        } else if (isCommand(itemStack, sitStr) || isCommand(itemStack, standStr)){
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
//        return super.use(level, player, hand);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(this.getDescriptionId(stack)).append(" Command:" +
                (isCommand(stack, sitStr) ?
        Component.literal("Sit").withStyle(ChatFormatting.BOLD).append("/Stand") :
                Component.translatableWithFallback("config.jade.plugin_floral_warfare.plant_family", "Sit").withStyle().append("/Stand").withStyle(ChatFormatting.BOLD)));
    }

    public static void setCommand(ItemStack stack, String s) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putString("Command", s);
    }

    public static String getCommand(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        return tag.getString("Command");
    }

    public static boolean isCommand(ItemStack stack, String s) {
        return getCommand(stack).equals(s);
    }
}