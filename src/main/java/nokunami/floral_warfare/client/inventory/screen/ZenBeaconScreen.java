package nokunami.floral_warfare.client.inventory.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import nokunami.floral_warfare.common.inventory.menu.ZenBeaconMenu;
import org.jetbrains.annotations.NotNull;

public class ZenBeaconScreen extends AbstractContainerScreen<ZenBeaconMenu> {

    public ZenBeaconScreen(ZenBeaconMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    @Override
    protected void renderBg(@NotNull GuiGraphics guiG, float partialTick, int mouseX, int mouseY) {
    }
}
