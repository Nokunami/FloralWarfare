package nokunami.floral_warfare.client.render.plants.basic.gatlingPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.GatlingPeaModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.appease.GatlingPea;

@OnlyIn(Dist.CLIENT)
public class GatlingPeaRenderer<T extends GatlingPea> extends PlantRenderer<T, GatlingPeaModel<T>> {

    public GatlingPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new GatlingPeaModel<>(context.bakeLayer(FWModelLayers.GATLING_PEA)), 0.5F);
        addLayer(new GatlingPeaHelmetLayer<>(this));
    }
}
