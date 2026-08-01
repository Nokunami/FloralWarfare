package nokunami.floral_warfare.client.gui.screens.inventory.tooltip;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.inventory.tooltip.SeedPacketTooltip;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class ClientSeedPacketTooltip implements ClientTooltipComponent {
    private final ResourceLocation ALMANAC_BACKGROUND = FloralWarfare.fwId("textures/gui/seed_packet_tooltip.png");
    private final EntityType<?> entityType;
    private final ItemStack seedPacketStack;
    private int sizeX = 20;
    private int sizeY = 10;
    List<Component> tooltipList = Lists.newArrayList();

    public ClientSeedPacketTooltip(SeedPacketTooltip tooltip) {
        entityType = tooltip.getEntityType();
        seedPacketStack = tooltip.getSeedPackStack();
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        var level = mc.level;
        if (level == null || player == null) return;

        if (entityType != null) {
            var packetPlant = entityType.create(level);
            if (packetPlant != null) {
                if (packetPlant instanceof BasePlant plant) {
                    plant.seedPacketList(player, tooltipList, seedPacketStack);
//                var sunCostText = Component.translatableWithFallback(FWIds.ItemDescriptions.sunCost, String.valueOf(plant.getSunCost()));
//                tooltip.add(sunCostText);
                }
            }
        }
        for (Component text : tooltipList) {
            int k = mc.font.width(text) + 10;
            if (k > sizeX) sizeX = k;
            sizeY += mc.font.lineHeight;
        }
    }

    @Override
    public void renderImage(Font font, int pX, int pY, GuiGraphics guiG) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        var level = mc.level;
        if (level == null || player == null) return;

        int shift = 0;

//        var packetPlant = entityType.create(level);
//        if (packetPlant != null) {
//            if (packetPlant instanceof BasePlant plant) {
//                var sunCostText = Component.translatableWithFallback(FWIds.ItemDescriptions.sunCost, String.valueOf(plant.getSunCost()));
//                tooltip.add(sunCostText);
//                /*tooltip.add(Component.translatableWithFallback("desc." + FWID + ".packet.sun_cost", "Sun Cost: ", plant.getSunCost()).withStyle(ChatFormatting.GOLD));
//                plant.getPlantFamily().forEach(plantFamily -> plantFamily.addTooltip(tooltip));
//                font.drawInBatch(, pX, pY, );*/
//
//            }
//        }
        guiG.blitNineSliced(ALMANAC_BACKGROUND, pX, pY, sizeX, sizeY + 2, 10, 10, 30, 30, 0, 0);
        for (int l1 = 0; l1 < tooltipList.size(); ++l1) {
            var component = tooltipList.get(l1);
            renderText(font, guiG, component, pX + 5, pY + 5 + shift, 16766467, true);
            shift += font.lineHeight + (l1 == 0 ? 2 : 0);
        }
    }

    public void renderText(Font font, GuiGraphics guiG, Component component, int x, int y, int color, boolean shadow) {
        guiG.drawString(font, component, x, y, color, shadow);
    }

    @Override
    public int getHeight() {
        return sizeY + 4;
    }

    @Override
    public int getWidth(@NotNull Font font) {
        return sizeX;
    }
}
