package nokunami.floral_warfare.client.render.plants.special;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ScatterTailModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;

public class ScatterTailRenderer<T extends ScatterTail> extends PlantRenderer<T, ScatterTailModel<T>> {

    public ScatterTailRenderer(EntityRendererProvider.Context context) {
        super(context, new ScatterTailModel<>(context.bakeLayer(FWModelLayers.SCATTER_TAIL)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = !entity.canPerformActions() || entity.isBlinking() ? 1 : 0;
//        return FWTextureUtils.SCATTER_TAIL[i];
//    }
}
