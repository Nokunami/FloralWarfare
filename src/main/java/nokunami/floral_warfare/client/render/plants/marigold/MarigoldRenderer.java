package nokunami.floral_warfare.client.render.plants.marigold;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MarigoldModel;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyMarigoldModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySunflowerModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.FWCustomHeadLayer;
import nokunami.floral_warfare.client.render.plants.sunflower.SunflowerFaceLayer;
import nokunami.floral_warfare.client.render.plants.sunflower.SunflowerGlowLayer;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;

public class MarigoldRenderer<T extends Marigold> extends AgeablePlantRenderer<T, MarigoldModel<T>> {

    public MarigoldRenderer(EntityRendererProvider.Context context) {
        super(context, new MarigoldModel<>(context.bakeLayer(FWModelLayers.MARIGOLD)), 0.5F);
//        addLayer(new SunflowerFaceLayer<>(this));
//        addLayer(new SunflowerGlowLayer<>(this));
//        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
    }

    @Override
    public IAgeableModelProvider<T, MarigoldModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyMarigoldModel<>(context));
    }
}
