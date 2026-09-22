package nokunami.floral_warfare.client.gui.screens;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.TooltipRenderUtil;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.common.almanac.AlmanacTextHolder;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;
import nokunami.floral_warfare.common.almanac.TextStyles;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.server.GatherAlmanacToolTipC2SPacket;
import nokunami.floral_warfare.common.registries.FWItems;
import org.joml.Vector2ic;

import java.util.List;

public class AlmanacTooltipOverlay implements IGuiOverlay {
    private final ResourceLocation ALMANAC_BACKGROUND = FloralWarfare.fwId("textures/gui/almanac_info_overlay.png");
    public static List<Component> almanacTextList = Lists.newArrayList();
    public static AlmanacTexts almanacTexts = new AlmanacTexts(TextStyles.BROWN);
    public static boolean receiveList = false;

    public static int hoverTicks = 0;
    public static int showTicks = 0;
    public static Entity lastHovered = null;


    @Override
    public void render(ForgeGui fGui, GuiGraphics guiG, float partialTick, int screenWidth, int screenHeight) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.gameMode.getPlayerMode() == GameType.SPECTATOR || mc.player == null)
            return;

        var player = mc.player;
        boolean isHoldingAlmanac = player.getMainHandItem().is(FWItems.ALMANAC.get()) || player.getOffhandItem().is(FWItems.ALMANAC.get());
        HitResult hitResult = mc.hitResult;
        ClientLevel world = mc.level;
        boolean isShifting = mc.player.isShiftKeyDown();

        if (!(hitResult instanceof EntityHitResult result) /*|| !(result.getEntity() instanceof IAlmanacHoverInfo)*/ || !isHoldingAlmanac) {
            lastHovered = null;
            if (showTicks > 10) showTicks = 10;
            else if (showTicks > 0) showTicks--;
            hoverTicks = 0;
            receiveList = false;
        } else {
            var entity = result.getEntity();
            FWNet.sendToServer(new GatherAlmanacToolTipC2SPacket(entity));
            receiveList = true;
            if (showTicks < 30) showTicks++;
            int prevHoverTicks = hoverTicks;
            hoverTicks++;
            lastHovered = entity;
        }

        if (showTicks > 0) {
            float ease = Mth.clamp((showTicks + partialTick) / (receiveList ? 30 : 10), 0, 1);

            float slide = Easing.easeOutBack.apply(ease);
            float bgFade = Easing.easeOutQuart.apply(ease);
            float fgFade = Easing.easeOutBack.apply(ease);
            float txtFade = receiveList ? Easing.easeInOutQuad.apply(ease) : Easing.easeOutExpo.apply(ease);

//            if (!almanacTextList.isEmpty()) {
//                int x = screenWidth / 2;
//                int y = screenHeight / 2;
//                int xBg = x + 50;
//                int yBg = y - 11;
//                int yBgS = (int) ((y - 11) - (20 - (20 * slide)));
//
//                RenderSystem.enableBlend();
//                RenderSystem.defaultBlendFunc();
//                RenderSystem.setShaderColor(1, 1, 1, bgFade);
//                if (!almanacTextList.isEmpty()) {
//                    int sizeX = 20;
//                    int sizeY = 10;
//
//                    int shift = 0;
//                    int amount = almanacTextList.size();
//                    int lineWidth = x - 72;
//
////                List<ClientTooltipComponent> components = ForgeHooksClient.gatherTooltipComponents(ItemStack.EMPTY, tooltips, xBg + 5, yBg + 5, guiG.guiHeight(), fGui.getFont());
////                RenderTooltipEvent.Pre preEvent = ForgeHooksClient.onRenderTooltipPre(ItemStack.EMPTY, guiG, xBg + 5, yBg + 5, guiG.guiWidth(), guiG.guiHeight(), components, fGui.getFont(), DefaultTooltipPositioner.INSTANCE);
//
//                    for (Component text : almanacTextList) {
////                        int k = fGui.getFont().width(text.getComponent()) + 9;
////                        if (k > sizeX) sizeX = k;
////                        sizeY += fGui.getFont().lineHeight;
//                        sizeX = getWordWrapWidth(fGui, text, lineWidth, sizeX) + 9;
//                        sizeY += getWordWrapHeight(fGui, text, lineWidth);
//                    }
//                    guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg, yBg, sizeX, sizeY + 2, 10, 10, 30, 30, 1, 1);
//                    RenderSystem.disableBlend();
//
//                    var poseStack = guiG.pose();
//                    poseStack.pushPose();
//
//                    poseStack.translate(0, (20 - (20 * slide)), 0);
//                    RenderSystem.enableBlend();
//                    RenderSystem.defaultBlendFunc();
//                    RenderSystem.setShaderColor(1, 1, 1, fgFade);
//                    guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg + 3, yBg + 3, sizeX - 6, sizeY - 4, 8, 8, 24, 25, 33, 1);
//                    RenderSystem.disableBlend();
//
//                    RenderSystem.enableBlend();
//                    RenderSystem.defaultBlendFunc();
//                    RenderSystem.setShaderColor(1, 1, 1, txtFade);
//                    for (int l1 = 0; l1 < amount; ++l1) {
//                        var component = almanacTextList.get(l1);
////                        renderText(fGui, guiG, component, xBg + 5, yBgS + 5 + shift, 100);
////                        shift += fGui.getFont().lineHeight + (l1 == 0 ? 2 : 0);
//                        shift += renderText(fGui, guiG, component, xBg + 5, yBg + 5 + shift, lineWidth);
//                    }
//                    RenderSystem.disableBlend();
//                    poseStack.popPose();
//                }
//            }
            renderAlmanacTooltip(fGui, guiG, partialTick, screenWidth, screenHeight);
        }
    }

    public int renderText(ForgeGui fGui, GuiGraphics guiG, Component almanacText, int x, int y, int lineWidth) {
//        guiG.drawString(fGui.getFont(), almanacText.getComponent(), x, y, almanacText.getColor(), almanacText.hasDropShadow());
//        guiG.drawWordWrap(fGui.getFont(), almanacText.getComponent(), x, y, 100, almanacText.getColor());
        return drawWordWrap(fGui, guiG, almanacText, x, y, lineWidth);
    }

    public int drawWordWrap(ForgeGui fGui, GuiGraphics guiG, Component pText, int x, int y/*, int color, boolean dropShadow*/, int lineWidth) {
        int shift = 0;
        for(FormattedCharSequence formattedcharsequence : fGui.getFont().split(pText, lineWidth)) {
//            guiG.drawString(fGui.getFont(), formattedcharsequence, x, y, color, dropShadow);
            var color = pText.getStyle().getColor() != null ? pText.getStyle().getColor().getValue() : 0;
            guiG.drawString(fGui.getFont(), formattedcharsequence, x, y, color);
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

    public void renderAlmanacTooltip(ForgeGui fGui, GuiGraphics guiG, float partialTick, int screenWidth, int screenHeight) {
        float ease = Mth.clamp((showTicks + partialTick) / (receiveList ? 30 : 10), 0, 1);

        float slide = Easing.easeOutBack.apply(ease);
        float bgFade = Easing.easeOutQuart.apply(ease);
        float fgFade = Easing.easeOutBack.apply(ease);
        float txtFade = receiveList ? Easing.easeInOutQuad.apply(ease) : Easing.easeOutExpo.apply(ease);

//        if (!almanacTextList.isEmpty()) {
//            int x = screenWidth / 2;
//            int y = screenHeight / 2;
//            int xBg = x + 50;
//            int yBg = y - 11;
//            int yBgS = (int) ((y - 11) - (20 - (20 * slide)));
//
//            RenderSystem.enableBlend();
//            RenderSystem.defaultBlendFunc();
//            RenderSystem.setShaderColor(1, 1, 1, bgFade);
//            if (!almanacTextList.isEmpty()) {
//                int sizeX = 20;
//                int sizeY = 10;
//
//                int shift = 0;
//                int amount = almanacTextList.size();
//                int lineWidth = x - 72;
//
////                List<ClientTooltipComponent> components = ForgeHooksClient.gatherTooltipComponents(ItemStack.EMPTY, tooltips, xBg + 5, yBg + 5, guiG.guiHeight(), fGui.getFont());
////                RenderTooltipEvent.Pre preEvent = ForgeHooksClient.onRenderTooltipPre(ItemStack.EMPTY, guiG, xBg + 5, yBg + 5, guiG.guiWidth(), guiG.guiHeight(), components, fGui.getFont(), DefaultTooltipPositioner.INSTANCE);
//
//                for (Component text : almanacTextList) {
////                        int k = fGui.getFont().width(text.getComponent()) + 9;
////                        if (k > sizeX) sizeX = k;
////                        sizeY += fGui.getFont().lineHeight;
//                    sizeX = getWordWrapWidth(fGui, text, lineWidth, sizeX) + 9;
//                    sizeY += getWordWrapHeight(fGui, text, lineWidth);
//                }
//                guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg, yBg, sizeX, sizeY + 2, 10, 10, 30, 30, 1, 1);
//                RenderSystem.disableBlend();
//
//                var poseStack = guiG.pose();
//                poseStack.pushPose();
//
//                poseStack.translate(0, (20 - (20 * slide)), 0);
//                RenderSystem.enableBlend();
//                RenderSystem.defaultBlendFunc();
//                RenderSystem.setShaderColor(1, 1, 1, fgFade);
//                guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg + 3, yBg + 3, sizeX - 6, sizeY - 4, 8, 8, 24, 25, 33, 1);
//                RenderSystem.disableBlend();
//
//                RenderSystem.enableBlend();
//                RenderSystem.defaultBlendFunc();
//                RenderSystem.setShaderColor(1, 1, 1, txtFade);
//                for (int l1 = 0; l1 < amount; ++l1) {
//                    var component = almanacTextList.get(l1);
////                        renderText(fGui, guiG, component, xBg + 5, yBgS + 5 + shift, 100);
////                        shift += fGui.getFont().lineHeight + (l1 == 0 ? 2 : 0);
//                    shift += renderText(fGui, guiG, component, xBg + 5, yBg + 5 + shift, lineWidth);
//                }
//                RenderSystem.disableBlend();
//                poseStack.popPose();
//            }
//        }
        if (!almanacTexts.isEmpty()) {
            int x = screenWidth / 2;
            int y = screenHeight / 2;
            int xBg = x + 50;
            int yBg = y - 11;
//            int yBgS = (int) ((y - 11) - (20 - (20 * slide)));

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, bgFade);
            int sizeX = 20;
            int sizeY = 10;

            int shift = 0;
            int amount = almanacTexts.getTexts().size();
            int lineWidth = x - 72;

//                List<ClientTooltipComponent> components = ForgeHooksClient.gatherTooltipComponents(ItemStack.EMPTY, tooltips, xBg + 5, yBg + 5, guiG.guiHeight(), fGui.getFont());
//                RenderTooltipEvent.Pre preEvent = ForgeHooksClient.onRenderTooltipPre(ItemStack.EMPTY, guiG, xBg + 5, yBg + 5, guiG.guiWidth(), guiG.guiHeight(), components, fGui.getFont(), DefaultTooltipPositioner.INSTANCE);

            for (AlmanacTextHolder holder : almanacTexts.getTexts()) {
//                        int k = fGui.getFont().width(holder.getComponent()) + 9;
//                        if (k > sizeX) sizeX = k;
//                        sizeY += fGui.getFont().lineHeight;
                int k = getWordWrapWidth1(fGui, holder.getComponent(), lineWidth, sizeX);
                if (k > sizeX) sizeX = k;
                sizeY += getWordWrapHeight1(fGui, holder.getComponent(), lineWidth);
            }
            guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg, yBg, sizeX + 9, sizeY + 2, 10, 10, 30, 30, 1, 1);
            RenderSystem.disableBlend();

            var poseStack = guiG.pose();
            poseStack.pushPose();

            poseStack.translate(0, (20 - (20 * slide)), 0);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, fgFade);
            guiG.blitNineSliced(ALMANAC_BACKGROUND, xBg + 3, yBg + 3, sizeX + 3, sizeY - 4, 8, 8, 24, 25, 33, 1);
            RenderSystem.disableBlend();

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.setShaderColor(1, 1, 1, txtFade);
            for (int l1 = 0; l1 < amount; ++l1) {
                var holder = almanacTexts.getTexts().get(l1);
                shift += renderText1(fGui, guiG, holder, xBg + 5, yBg + 5 + shift, lineWidth);
            }
            RenderSystem.disableBlend();
            poseStack.popPose();
        }
    }

    public int renderText1(ForgeGui fGui, GuiGraphics guiG, AlmanacTextHolder holder, int x, int y, int lineWidth) {
        return drawWordWrap1(fGui, guiG, holder, x, y, lineWidth);
    }

    public int drawWordWrap1(ForgeGui fGui, GuiGraphics guiG, AlmanacTextHolder holder, int x, int y, int lineWidth) {
        int shift = 0;
        var component = holder.getComponent();
        var properties = holder.getProperties();
        for(FormattedCharSequence formattedcharsequence : fGui.getFont().split(component, lineWidth)) {
            guiG.drawString(fGui.getFont(), formattedcharsequence, x, y, holder.getColor(), properties.shadow());
            shift += 9;
            y += 9;
        }
        return shift;
    }

    public int getWordWrapHeight1(ForgeGui fGui, FormattedText text, int width) {
        int shift = 0;
        for (FormattedCharSequence ignored : fGui.getFont().split(text, width)) shift += 9;
        return shift;
    }

    public int getWordWrapWidth1(ForgeGui fGui, FormattedText text, int width, int sizeX) {
        for (FormattedCharSequence fcs : fGui.getFont().split(text, width)) {
            int k = fGui.getFont().width(fcs);
            if (k > sizeX) sizeX = k;
//            shift += fGui.getFont().width(fcs);
        }
        return sizeX;
    }

    private void renderTooltipInternal(GuiGraphics guiG, Font pFont, List<ClientTooltipComponent> pComponents, int pMouseX, int pMouseY, ClientTooltipPositioner pTooltipPositioner) {
        var tooltipStack = ItemStack.EMPTY;
        var pose = guiG.pose();
        if (!pComponents.isEmpty()) {
            RenderTooltipEvent.Pre preEvent = ForgeHooksClient.onRenderTooltipPre(tooltipStack, guiG, pMouseX, pMouseY, guiG.guiWidth(), guiG.guiHeight(), pComponents, pFont, pTooltipPositioner);
            if (preEvent.isCanceled()) return;
            int i = 0;
            int j = pComponents.size() == 1 ? -2 : 0;

            for(ClientTooltipComponent clienttooltipcomponent : pComponents) {
                int k = clienttooltipcomponent.getWidth(preEvent.getFont());
                if (k > i) i = k;

                j += clienttooltipcomponent.getHeight();
            }

            int i2 = i;
            int j2 = j;
            Vector2ic vector2ic = pTooltipPositioner.positionTooltip(guiG.guiWidth(), guiG.guiHeight(), preEvent.getX(), preEvent.getY(), i2, j2);
            int l = vector2ic.x();
            int i1 = vector2ic.y();
            pose.pushPose();
            int j1 = 400;
            guiG.drawManaged(() -> {
                RenderTooltipEvent.Color colorEvent = ForgeHooksClient.onRenderTooltipColor(tooltipStack, guiG, l, i1, preEvent.getFont(), pComponents);
                TooltipRenderUtil.renderTooltipBackground(guiG, l, i1, i2, j2, j1, colorEvent.getBackgroundStart(), colorEvent.getBackgroundEnd(), colorEvent.getBorderStart(), colorEvent.getBorderEnd());
            });
            pose.translate(0.0F, 0.0F, j1);
            int k1 = i1;

            for(int l1 = 0; l1 < pComponents.size(); ++l1) {
                ClientTooltipComponent clienttooltipcomponent1 = pComponents.get(l1);
                clienttooltipcomponent1.renderText(preEvent.getFont(), l, k1, pose.last().pose(), guiG.bufferSource());
                k1 += clienttooltipcomponent1.getHeight() + (l1 == 0 ? 2 : 0);
            }

            k1 = i1;

            for(int k2 = 0; k2 < pComponents.size(); ++k2) {
                ClientTooltipComponent clienttooltipcomponent2 = pComponents.get(k2);
                clienttooltipcomponent2.renderImage(preEvent.getFont(), l, k1, guiG);
                k1 += clienttooltipcomponent2.getHeight() + (k2 == 0 ? 2 : 0);
            }

            pose.popPose();
        }
    }
}