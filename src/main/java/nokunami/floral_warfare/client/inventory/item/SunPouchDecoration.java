package nokunami.floral_warfare.client.inventory.item;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.IItemDecorator;
import nokunami.floral_warfare.common.item.SunPouchItem;

public class SunPouchDecoration implements IItemDecorator {

    @Override
    public boolean render(GuiGraphics guiGraphics, Font font, ItemStack stack, int xOffset, int yOffset) {
        if (stack.getItem() instanceof SunPouchItem) {

        }
        return false;
    }
}
