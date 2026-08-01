package nokunami.floral_warfare.client.events;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import nokunami.floral_warfare.FloralWarfare;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static nokunami.floral_warfare.FloralWarfare.fwId;

// Credits: Polarice3's Goety mod
// https://github.com/Polarice3/Goety-2/blob/1.20/src/main/java/com/Polarice3/Goety/client/events/BossBarEvent.java
public class RaidBarEvents {
    public static Map<UUID, ClientGardenRaidInfo> BOSS_BARS = new HashMap<>();
//    public static List<UUID> BOSS_BARS = Lists.newArrayList();
    protected static final ResourceLocation BACKGROUND = FloralWarfare.fwId("textures/gui/garden_raid_bar.png");

    public static void addBossBar(UUID id, ClientGardenRaidInfo info) { BOSS_BARS.put(id, info); }
    public static void removeBossBar(UUID id) { BOSS_BARS.remove(id); }

    @SubscribeEvent
    public static void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event){
        Minecraft minecraft = Minecraft.getInstance();
//        if (MainConfig.SpecialBossBar.get()) {
//        }
        int guiScaledWidth = minecraft.getWindow().getGuiScaledWidth();
        if (BOSS_BARS.containsKey(event.getBossEvent().getId())) {
//            Mob boss = BOSS_BARS.get(event.getBossEvent().getId());
            ClientGardenRaidInfo info = BOSS_BARS.get(event.getBossEvent().getId());
            event.setCanceled(true);
            int x = guiScaledWidth / 2 /*- 100*/;
            int y = event.getY();
            var guiG = event.getGuiGraphics();
            RenderSystem.setShaderColor(1, 1, 1, 1);
//            drawBar(event.getGuiGraphics(), x, event.getY(), event.getPartialTick());
//            Component itextcomponent = event.getBossEvent().getName();
//            int l = minecraft.font.width(itextcomponent);
//            int i1 = guiScaledWidth / 2 - l / 2;
//            event.getGuiGraphics().drawString(minecraft.font, itextcomponent, i1, event.getY() - 9, 16777215);
            gardenHealthBar(event, info, guiG, x, y, event.getPartialTick());
            waveProgressBar(event, info, guiG, x, y, event.getPartialTick());
            renderLeftPlate(info, guiG, x, y);
            renderRightPlate(info, guiG, x, y);
            if (event.getY() >= minecraft.getWindow().getGuiScaledHeight() / 3) {
                return;
            }
            event.setIncrement(16 + event.getIncrement());
        }
    }

    public static void gardenHealthBar(CustomizeGuiOverlayEvent.BossEventProgress event, ClientGardenRaidInfo info, GuiGraphics guiG, int x, int y, float partialTick) {
        int width = 160;
        int height = 14;
        int healthWidth = (int) ((width - 4) * info.getBeaconHealth());
        x -= width / 2;
        y -= 12;
        guiG.blit(BACKGROUND, x, y, 0, 0, width, height);
        guiG.blit(BACKGROUND, x + 3, y + 3, 0, height, healthWidth, height - 6);
        Minecraft minecraft = Minecraft.getInstance();
        Component healthText = Component.translatableWithFallback("floral_warfare.beacon_health", "Beacon Health");
        int l = minecraft.font.width(healthText);
//        int i1 = x / 2 - l / 2;
        int i1 = minecraft.getWindow().getGuiScaledWidth() / 2;
        event.getGuiGraphics().drawCenteredString(minecraft.font, healthText, i1, y + 3, 12776085);
//        if (event.getY() >= minecraft.getWindow().getGuiScaledHeight() / 3) {
//            return;
//        }
    }

    public static void waveProgressBar(CustomizeGuiOverlayEvent.BossEventProgress event, ClientGardenRaidInfo info, GuiGraphics guiG, int x, int y, float partialTick) {
        int width = 160;
        int height = 8;
        int healthWidth = (int) ((width - 4) * event.getBossEvent().getProgress());
        x -= width / 2;
        y += 4;
        guiG.blit(BACKGROUND, x, y, 0, 22, width, height);
        guiG.blit(BACKGROUND, x + 3, y + 3, 0, 30, healthWidth, 2);
//            Component itextcomponent = event.getBossEvent().getName();
//            int l = minecraft.font.width(itextcomponent);
//            int i1 = guiScaledWidth / 2 - l / 2;
//            event.getGuiGraphics().drawString(minecraft.font, itextcomponent, i1, event.getY() - 9, 16777215);
//            if (event.getY() >= minecraft.getWindow().getGuiScaledHeight() / 3) {
//                return;
//            }
        Minecraft minecraft = Minecraft.getInstance();
        Component healthText = event.getBossEvent().getName();
        int l = minecraft.font.width(healthText);
//        int i1 = x / 2 - l / 2;
        int i1 = minecraft.getWindow().getGuiScaledWidth() / 2;
//        guiG.drawCenteredString(minecraft.font, healthText, i1, y + 2, 16777215);
    }

    public static void renderLeftPlate(ClientGardenRaidInfo info, GuiGraphics guiG, int x, int y) {
        Minecraft mc = Minecraft.getInstance();
        String timerText = String.valueOf(Math.round(info.getTimerPercent() * 10) / 10.0);
        String waves = Math.round(info.getWave()) + "/" + Math.round(info.getTotalWaves());
        int timerTextWidth = mc.font.width(timerText), waveTextWidth = mc.font.width(waves),
        textWidth = Math.max(timerTextWidth, waveTextWidth);

        int healthWidth = 160;
        int plateWidth = 22 + textWidth;
        int plateHeight = 24;
        x -= (healthWidth / 2) + plateWidth;
        y -= 12;
        int xPad = 3;
        int yPad = 3;
        int bgX = x, bgY = y,
        timerX = x + xPad, timerY = y + yPad,
        timerTX = x + xPad + 12, timerTY = y + yPad,
        waveX = x + xPad, waveY = y + yPad + 10,
        waveTX = x + xPad + 12, waveTY = y + yPad + 10;

        renderBackground(guiG, bgX, bgY, plateWidth, plateHeight);
        renderTimerIcon(info, guiG, timerX, timerY);
        renderIcon(guiG, waveX, waveY, 28, 32);

        guiG.drawString(mc.font, timerText, timerTX, timerTY, 14809087);
        guiG.drawString(mc.font, waves, waveTX, waveTY, 14809087);
    }

    public static void renderRightPlate(ClientGardenRaidInfo info, GuiGraphics guiG, int x, int y) {
        Minecraft mc = Minecraft.getInstance();
        String timerText = String.valueOf(Math.round(info.getTimerPercent() * 10) / 10.0);
        String waves = Math.round(info.getWave()) + "/" + Math.round(info.getTotalWaves());
        int timerTextWidth = mc.font.width(timerText), waveTextWidth = mc.font.width(waves),
        textWidth = Math.max(timerTextWidth, waveTextWidth);

        int healthWidth = 160;
        int plateWidth = 22 + textWidth;
        int plateHeight = 24;
        x += (healthWidth / 2);
        y -= 12;
        int xPad = 3;
        int yPad = 3;
        int bgX = x, bgY = y,
        timerX = x + xPad, timerY = y + yPad,
        timerTX = x + xPad + 12, timerTY = y + yPad,
        waveX = x + xPad, waveY = y + yPad + 10,
        waveTX = x + xPad + 12, waveTY = y + yPad + 10;

        renderBackground(guiG, bgX, bgY, plateWidth, plateHeight);
        renderTimerIcon(info, guiG, timerX, timerY);
        renderIcon(guiG, waveX, waveY, 28, 32);

        guiG.drawString(mc.font, timerText, timerTX, timerTY, 14809087);
        guiG.drawString(mc.font, waves, waveTX, waveTY, 14809087);
    }

    public static void renderTimerIcon(ClientGardenRaidInfo info, GuiGraphics guiG, int x, int y) {
        int width = 10;
        int height = 10;
        int timer = (int) (info.getTimerPercent() * 13);
        int xOffset =
                (timer <= 1 || timer == 2 || timer == 3) ? 30 :
                (timer == 4 || timer == 5 || timer == 6) ? 20 :
                (timer == 7 || timer == 8 || timer == 9) ? 10 : 0;
        int yOffset =
                (timer <= 1 || timer == 4 || timer == 7 || timer == 10) ? 30 :
                (timer == 2 || timer == 5 || timer == 8 || timer == 11) ? 20 :
                (timer == 3 || timer == 6 || timer == 9 || timer == 12) ? 10 : 0;
        guiG.blit(BACKGROUND, x, y, 112 + xOffset, 32 + yOffset, width, height);
    }

    public static void renderBackground(GuiGraphics guiG, int x, int y, int width, int height) {
        guiG.blitNineSliced(BACKGROUND, x, y, width, height, 6, 6, 18, 18, 0, 32);
    }
    public static void renderIcon(GuiGraphics guiG, int x, int y, int pX, int pY) {
        guiG.blit(BACKGROUND, x, y, pX, pY, 10, 10);
    }
}