package nokunami.floral_warfare.client;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import nokunami.floral_warfare.client.render.FWCustomItemRenderer;

public class FWClientItemExtensions implements IClientItemExtensions {

    @Override public BlockEntityWithoutLevelRenderer getCustomRenderer() { return new FWCustomItemRenderer(); }
}
