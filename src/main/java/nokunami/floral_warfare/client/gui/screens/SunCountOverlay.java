package nokunami.floral_warfare.client.gui.screens;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.api.SunGetter;
import nokunami.floral_warfare.api.util.ItemUtil;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.item.SproutItem;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.List;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.api.util.ItemUtil.getTamedDiscount;

public class SunCountOverlay implements IGuiOverlay {
    private final ResourceLocation ALMANAC_BACKGROUND = fwId("textures/gui/sun_count_overlay.png");
    public static List<AlmanacText> almanacTextList = Lists.newArrayList();
    public static boolean receiveList = false;

    public static int hoverTicks = 0;
    public static int showTicks = 0;

    public static String sun = "0";

    @Override
    public void render(ForgeGui fGui, GuiGraphics guiG, float partialTick, int screenWidth, int screenHeight) {
        Minecraft mc = Minecraft.getInstance();
        var level = mc.level;
        if (mc.options.hideGui || mc.gameMode.getPlayerMode() == GameType.SPECTATOR || mc.player == null)
            return;

        var player = mc.player;
        var mainStack = player.getMainHandItem();
        var offStack = player.getOffhandItem();
        var packet = isHoldingPacket(mainStack) ? mainStack : isHoldingPacket(offStack) ? offStack : null;
        boolean isHoldingSeedPacket = isHoldingPacket(mainStack) || isHoldingPacket(offStack);
        boolean isShifting = mc.player.isShiftKeyDown();

        var sunCount = SunGetter.getSunFromPlayer(player);
        var requiredSun = Math.round(ItemUtil.getSunCountFromPacket(packet, level) * getTamedDiscount(packet));
        if (requiredSun > 0) sun = sunCount + "/" + requiredSun;
        var sunCountText = Component.literal(sun).withStyle(ChatFormatting.BOLD);

        if (!isHoldingSeedPacket) {
            if (showTicks > 10) showTicks = 10;
            else if (showTicks > 0) showTicks--;
            hoverTicks = 0;
            receiveList = false;
        } else {
            receiveList = true;
            if (showTicks < 30) showTicks++;
            int prevHoverTicks = hoverTicks;
            hoverTicks++;
        }

        if (showTicks > 0) {
            float ease = Mth.clamp((showTicks + partialTick) / (receiveList ? 30 : 10), 0, 1);

            float slide = Easing.easeOutBack.apply(ease);
            float bgFade = Easing.easeOutQuart.apply(ease);
            float fgFade = Easing.easeOutBack.apply(ease);
            float txtFade = receiveList ? Easing.easeInOutQuad.apply(ease) : Easing.easeOutExpo.apply(ease);

            int paperPad = 6;
            int textPad = 4;
            int paperOffset = 18;
            int sunSize = 16;

            int sizeX = (paperPad * 2) + sunSize + fGui.getFont().width(sunCountText) + 1 + textPad * 2;
            int sizeY = (paperPad * 2) + sunSize;

            int xBg = (screenWidth / 2) - (sizeX / 2);
            int yBg = screenHeight - 100;
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, bgFade);

            guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg, yBg, sizeX, sizeY, 10, 10, 30, 30, 1, 1);
            RenderSystem.disableBlend();

            var poseStack = guiG.pose();
            poseStack.pushPose();

            poseStack.translate(0, (20 - (20 * slide)), 0);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, fgFade);
            guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg + paperPad + paperOffset, yBg + paperPad, sizeX - (paperPad * 2) - paperOffset, sizeY - (paperPad * 2), 8, 8, 24, 25, 33, 1);
            RenderSystem.disableBlend();

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, txtFade);
            guiG.renderFakeItem(new ItemStack(FWItems.SUN.get()), xBg + paperPad, yBg + paperPad);

            guiG.drawString(fGui.getFont(), sunCountText, xBg + paperPad + paperOffset + textPad, yBg + paperPad + textPad, 6898986, false);
            RenderSystem.disableBlend();
            poseStack.popPose();
        }
    }

    public boolean isHoldingPacket(ItemStack stack) {
        return stack.getItem() instanceof SeedPacketItem && !(stack.getItem() instanceof SproutItem);
    }

    public int renderText(ForgeGui fGui, GuiGraphics guiG, AlmanacText almanacText, int x, int y, int lineWidth) {
        return drawWordWrap(fGui, guiG, almanacText.getComponent(), x, y, almanacText.getColor(), almanacText.hasDropShadow(), lineWidth);
    }

    public int drawWordWrap(ForgeGui fGui, GuiGraphics guiG, FormattedText pText, int x, int y, int color, boolean dropShadow, int lineWidth) {
        int shift = 0;
        for(FormattedCharSequence formattedcharsequence : fGui.getFont().split(pText, lineWidth)) {
            guiG.drawString(fGui.getFont(), formattedcharsequence, x, y, color, dropShadow);
            shift += 9;
            y += 9;
        }
        return shift;
    }

    public int getWordWrapHeight(ForgeGui fGui, FormattedText text, int width) {
        int shift = 0;
        for (FormattedCharSequence ignored : fGui.getFont().split(text, width)) shift += 9;
        return shift;
    }

    public int getWordWrapWidth(ForgeGui fGui, FormattedText text, int width, int sizeX) {
        for (FormattedCharSequence fcs : fGui.getFont().split(text, width)) {
            int k = fGui.getFont().width(fcs);
            if (k > sizeX) sizeX = k;
//            shift += fGui.getFont().width(fcs);
        }
        return sizeX;
    }
}