package nokunami.floral_warfare.client.inventory.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class AlmanacScreen extends Screen {
    public static final ResourceLocation BOOK_LOCATION = fwId("textures/gui/almanac_gui.png");
    public static int hoverTicks = 0;
    public static int showTicks = 0;
    public static int showTicksO = 0;

    public AlmanacScreen() {
        super(CommonComponents.EMPTY);
    }

    @Override
    public void tick() {
        hoverTicks++;
    }

    @Override
    public void render(@NotNull GuiGraphics guiG, int mX, int mY, float partialTick) {
        var poseStack = guiG.pose();
        renderBackground(guiG);
//        int x = (width / 2) - (152 / 2);
//        int y = (height / 2) - (192 / 2);
        int x = (width / 2);
        int y = (height / 2);
        showTicksO = showTicks;
        showTicks++;

        float slide = MathFunc.Easing.easeOutExpo.apply(getShowTicks(partialTick, 25));

        poseStack.pushPose();
//        poseStack.translate(0, (60 - (slide * 60)), 0);
//        poseStack.mulPose(Axis.XP.rotationDegrees(-((slide * 10) - 10)));
        poseStack.scale(1, (float) (1.5 - (slide * 0.5)), 1);
//        guiG.blit(BOOK_LOCATION, x, y, 16, 16, 152, 192, 512, 512);
//        guiG.drawCenteredString(font, "Suburban Almanac", x, y, 0);
        frontCover(guiG, poseStack, x, y, partialTick);

//        renderPage(guiG, poseStack, mX, mY, partialTick);

        poseStack.popPose();
        super.render(guiG, mX, mY, partialTick);
    }

    private void frontCover(GuiGraphics guiG, PoseStack poseStack, int x, int y, float partialTick) {
        float slide = MathFunc.Easing.easeOutExpo.apply(getShowTicks(partialTick, 200, 30));
        int width = 152;
        poseStack.pushPose();
        poseStack.translate(width - (slide * width), 0, 0);
        guiG.blit(BOOK_LOCATION, x, y, 16, 16, 152, 192, 512, 512);
        Component bookTitle = Component.translatableWithFallback("almanac.cover", "Suburban Almanac");
        guiG.drawString(font, bookTitle, (x + width / 2) - font.width(bookTitle) / 2, y + 50, 0, false);
        poseStack.popPose();
    }
    private void renderPage(GuiGraphics guiG, PoseStack poseStack, int mX, int mY, float partialTick) {
        int padx = 24;
        int pady = 32;
        int x = ((width / 2) - (128 / 2));
        int y = ((height / 2) - (166 / 2));

        float slide = MathFunc.Easing.easeOutExpo.apply(getShowTicks(partialTick, 50));

        poseStack.pushPose();
        poseStack.translate(0, ((slide * 60) - 60), 0);

        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1, 1, 1, slide);

        guiG.blit(BOOK_LOCATION, x, y, 192, 16, 128, 160, 512, 512);

        guiG.drawString(font, "The", x, y, 0);

        RenderSystem.disableBlend();
        poseStack.popPose();
    }

    private void renderBookmark(GuiGraphics guiG, int x, int y, ItemStack stack) {
        guiG.blit(BOOK_LOCATION, x, y, 16, 219, 36, 27, 512, 512);
        guiG.renderFakeItem(stack, x + 16, y + 5);
    }

    protected float getShowTicks(float partialTick, double ticks) {
        return getShowTicks(partialTick, ticks, 0);
    }
    protected float getShowTicks(float partialTick, double ticks, int offset) {
        return (float) Mth.clamp((Mth.lerp(partialTick, showTicksO, showTicks) - offset) / ticks, 0, 1);
    }

    @Override
    public void onClose() {
        super.onClose();
        showTicks = 0;
        showTicksO = 0;
    }
}