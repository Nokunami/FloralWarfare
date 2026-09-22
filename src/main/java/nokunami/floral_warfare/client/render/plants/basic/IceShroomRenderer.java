package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.IceShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyIceShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.CooldownIndicatorLayer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;

public class IceShroomRenderer<T extends IceShroom> extends AgeablePlantRenderer<T, IceShroomModel<T>> {

    public IceShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new IceShroomModel<>(context.bakeLayer(FWModelLayers.ICE_SHROOM)), 0.5F);
        addLayer(new CooldownIndicatorLayer<>(this));
    }

    @Override
    public IFWModelProvider<T, IceShroomModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyIceShroomModel<>(context));
    }
}
