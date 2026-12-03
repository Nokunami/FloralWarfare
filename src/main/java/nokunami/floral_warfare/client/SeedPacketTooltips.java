package nokunami.floral_warfare.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.event.GatherSeedPacketTooltipsEvent;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.ids.ItemDesc;

import static nokunami.floral_warfare.api.util.ItemUtil.getTamedDiscount;

public class SeedPacketTooltips {

    public static void defaultTooltips(GatherSeedPacketTooltipsEvent event) {
        var entity = event.getEntity();
        var player = event.getPlayer();
        var tooltip = event.getAlmanacTexts();
        var stack = event.getPacketStack();

        defaultSunCount(tooltip, stack, entity);
        defaultPlantFamily(tooltip, entity);
        healthInfo(tooltip, stack);
        gardenerOwnerInfo(tooltip, stack);
        expInfo(tooltip, stack);
        caffeinatedInfo(tooltip, stack);
        moodInfo(tooltip, stack);
        multiHead(tooltip, entity, stack);
    }

    public static void defaultSunCount(AlmanacTexts texts, ItemStack stack, Entity entity) {
        boolean hasShiftDown = Screen.hasShiftDown();
        if (entity instanceof AbstractPlant plant) {
//            texts.add(Component.translatableWithFallback("desc." + FWID + ".packet.sun_cost", "Sun Cost: ", plant.getSunCost() * getTamedDiscount(stack)).withStyle(ChatFormatting.GOLD));
            var discount = getTamedDiscount(stack);
            var cost = plant.getSunCost();
            var costWithDiscount = cost * discount;
            if (discount < 1) texts.add(Component.translatable(ItemDesc.packetSunCostDiscount.id(), Math.round(costWithDiscount), cost).withStyle(ChatFormatting.GOLD));
            else texts.add(Component.translatable(ItemDesc.packetSunCost.id(), cost).withStyle(ChatFormatting.GOLD));
        }
    }

    public static void defaultPlantFamily(AlmanacTexts texts, Entity entity) {
        AlmanacTooltips.defaultPlantFamily(texts, entity);
    }

    public static void healthInfo(AlmanacTexts texts, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("EmbeddedPlantData")) tag = tag.getCompound("EmbeddedPlantData");
        boolean hasShiftDown = Screen.hasShiftDown();

        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("MaxHealth", 99) && tag.contains("Health", 99)) {
                float rHealth = tag.getFloat("Health");
                float rMaxHealth = tag.getFloat("MaxHealth");
                int health = Math.round(tag.getFloat("Health"));
                int maxHealth = Math.round(tag.getFloat("MaxHealth"));
                var normal = Component.translatableWithFallback("desc.floral_warfare.packet.plant_health", "%s/%s", health, maxHealth).withStyle(ChatFormatting.GRAY);
                var detailed = Component.translatableWithFallback("desc.floral_warfare.packet.plant_health", "%s/%s", rHealth, rMaxHealth).withStyle(ChatFormatting.GRAY);
                texts.add(hasShiftDown ? detailed : normal);
            }
        }
    }

    public static void gardenerOwnerInfo(AlmanacTexts texts, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("EmbeddedPlantData")) tag = tag.getCompound("EmbeddedPlantData");
        boolean hasShiftDown = Screen.hasShiftDown();

        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("GardenerName"))
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener", "Grown by %s", tag.getString("GardenerName")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Gardener") && hasShiftDown)
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.gardener_uuid", "GardenerUUID: %s", tag.getUUID("Gardener")).withStyle(ChatFormatting.DARK_GRAY));
            if (tag.contains("OwnerName"))
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner", "Owner: %s", tag.getString("OwnerName")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Owner") && hasShiftDown)
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.owner_uuid", "OwnerUUID: %s", tag.getUUID("Owner")).withStyle(ChatFormatting.DARK_GRAY));
            if (tag.contains("Gardener") || tag.contains("Owner")) texts.add(Component.literal("===").withStyle(ChatFormatting.BLUE));
        }
    }

    public static void expInfo(AlmanacTexts texts, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("EmbeddedPlantData")) tag = tag.getCompound("EmbeddedPlantData");

        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("PlantExp"))
                texts.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tag.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
        }
    }

    public static void caffeinatedInfo(AlmanacTexts texts, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("EmbeddedPlantData")) tag = tag.getCompound("EmbeddedPlantData");

        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("Caffeinated"))
                texts.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.caffeinated", "Caffeinated")).withStyle(ChatFormatting.GRAY));
        }
    }

    public static void moodInfo(AlmanacTexts texts, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("EmbeddedPlantData")) tag = tag.getCompound("EmbeddedPlantData");

        if (tag.getBoolean("ModifiedPacket")) {
            if (tag.contains("Morale"))
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tag.getInt("Morale")).withStyle(ChatFormatting.GRAY));
            if (tag.contains("Personality"))
                texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tag.getString("Personality"))).withStyle(ChatFormatting.GRAY));
        }
    }

    public static void multiHead(AlmanacTexts texts, Entity entity, ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();

        if (entity instanceof IMultiHeadedEntity multiHead) {
            if (tag.getBoolean("ModifiedPacket")) {
                for (int i = 0; i < multiHead.getAllHeads().length; i++) {
                    var tagHead = (CompoundTag) tag.get("Head" + i);
                    if (tagHead != null) {
                        texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.multi_part_name", "=== %s", tagHead.contains("PartName") ? tagHead.getString("PartName") : "Head " + i).withStyle(ChatFormatting.BLUE));
                        if (tag.contains("PlantExp"))
                            texts.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tagHead.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
                        if (tag.contains("Morale"))
                            texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tagHead.getInt("Morale")).withStyle(ChatFormatting.GRAY));
                        if (tag.contains("Personality"))
                            texts.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tagHead.getString("Personality"))).withStyle(ChatFormatting.GRAY));
                    }
                }
            }
        }
    }
}
