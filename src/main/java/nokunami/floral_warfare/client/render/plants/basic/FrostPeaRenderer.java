package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.FrostPeaModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.FrostPea;

public class FrostPeaRenderer <T extends FrostPea> extends PlantRenderer<T, FrostPeaModel<T>> {

    public FrostPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new FrostPeaModel<>(context.bakeLayer(FWModelLayers.FROST_PEA)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.FROST_PEA[entity.blink ? 1 : 0];
//    }
}