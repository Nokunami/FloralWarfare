package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.IceShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyIceShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.CooldownIndicatorLayer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;

public class IceShroomRenderer<T extends IceShroom> extends AgeablePlantRenderer<T, IceShroomModel<T>> {

    public IceShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new IceShroomModel<>(context.bakeLayer(FWModelLayers.ICE_SHROOM)), 0.5F);
        addLayer(new CooldownIndicatorLayer<>(this));
    }

    @Override
    public IAgeableModelProvider<T, IceShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyIceShroomModel<>(context));
    }
}
