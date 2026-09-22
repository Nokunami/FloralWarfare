package nokunami.floral_warfare.client.render.plants.basic.cactus;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CactusModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cactus;
import org.jetbrains.annotations.NotNull;

public class CactusRenderer<T extends Cactus> extends PlantRenderer<T, CactusModel<T>> {

    public CactusRenderer(EntityRendererProvider.Context context) {
        super(context, new CactusModel<>(context.bakeLayer(FWModelLayers.CACTUS)), 0.5F);
//        addLayer(new CactusGlowLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = !entity.canPerformActions() || entity.isBlinking() ? 1 : 0;
        return FWTextureUtils.CACTUS[i];
    }
}
