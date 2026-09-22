package nokunami.floral_warfare.client.render.plants.warfare.warfareSunflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.warfare.WarfareSunflowerModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.evolvedPlants.WarfareSunflower;

public class WarfareSunflowerRenderer<T extends WarfareSunflower> extends /*Ageable*/PlantRenderer<T, WarfareSunflowerModel<T>> {

    public WarfareSunflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new WarfareSunflowerModel<>(context.bakeLayer(FWModelLayers.WARFARE_SUNFLOWER)), 0.5F);
//        addLayer(new SunflowerFaceLayer<>(this));
//        addLayer(new SunflowerGlowLayer<>(this));
//        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
    }

//    @Override
//    public IFWModelProvider<T, SunflowerModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
//        return new BabyModelProvider<>(new BabySunflowerModel<>(context));
//    }
}
