package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.GloomShroomModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.ail.GloomShroom;

public class GloomShroomRenderer<T extends GloomShroom> extends PlantRenderer<T, GloomShroomModel<T>> {

    public GloomShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new GloomShroomModel<>(context.bakeLayer(FWModelLayers.GLOOM_SHROOM)), 0.5F);
    }
}