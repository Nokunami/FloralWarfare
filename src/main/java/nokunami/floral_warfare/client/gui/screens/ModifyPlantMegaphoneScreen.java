package nokunami.floral_warfare.client.gui.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

public class ModifyPlantMegaphoneScreen extends Screen {
    private EditBox searchBox;
    private Tabs tab = Tabs.CURRENTLY_SELECTED;

    public ModifyPlantMegaphoneScreen() {
        super(CommonComponents.EMPTY);
    }

    @Override
    protected void init() {
//        searchBox = new EditBox(font, leftPos + 82, topPos + 6, 80, 9, Component.translatable("itemGroup.search"));
        searchBox = new EditBox(font, 0, 0, 80, 9, Component.translatable("itemGroup.search"));
        searchBox.setMaxLength(50);
        searchBox.setBordered(false);
        searchBox.setVisible(false);
        searchBox.setTextColor(16777215);
        addWidget(searchBox);
    }

    private void tryRefreshInvalidatedTabs(FeatureFlagSet pEnabledFeatures, boolean pHasPermissions, HolderLookup.Provider pHolders) {
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
    }

    enum Tabs { CURRENTLY_SELECTED, REGISTRY, INVALID }
}