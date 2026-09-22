package nokunami.floral_warfare.client.render.plants.basic.coldSnapdragon;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ColdSnapdragonModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.ColdSnapdragon;

public class ColdSnapdragonRenderer<T extends ColdSnapdragon> extends PlantRenderer<T, ColdSnapdragonModel<T>> {

    public ColdSnapdragonRenderer(EntityRendererProvider.Context context) {
        super(context, new ColdSnapdragonModel<>(context.bakeLayer(FWModelLayers.COLD_SNAPDRAGON)), 0.5F);
        addLayer(new ColdSnapdragonGlowLayer<>(this));
    }
}