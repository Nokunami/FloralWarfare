package nokunami.floral_warfare.client.render.plants.basic.twinSunflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.TwinSunflowerModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;

public class TwinSunflowerRenderer<T extends TwinSunflower> extends PlantRenderer<T, TwinSunflowerModel<T>> {

    public TwinSunflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new TwinSunflowerModel<>(context.bakeLayer(FWModelLayers.TWIN_SUNFLOWER)), 0.5F);
        addLayer(new TwinSunflowerFaceLayer<>(this));
        addLayer(new TwinSunflowerGlowLayer<>(this));
    }
}
