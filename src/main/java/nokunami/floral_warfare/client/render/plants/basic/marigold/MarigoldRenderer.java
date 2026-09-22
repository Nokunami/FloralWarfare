package nokunami.floral_warfare.client.render.plants.basic.marigold;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MarigoldModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyMarigoldModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.Marigold;

public class MarigoldRenderer<T extends Marigold> extends AgeablePlantRenderer<T, MarigoldModel<T>> {

    public MarigoldRenderer(EntityRendererProvider.Context context) {
        super(context, new MarigoldModel<>(context.bakeLayer(FWModelLayers.MARIGOLD)), 0.5F);
//        addLayer(new SunflowerFaceLayer<>(this));
        addLayer(new MarigoldGlowLayer<>(this));
//        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
    }

    @Override
    public IFWModelProvider<T, MarigoldModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyMarigoldModel<>(context));
    }
}
