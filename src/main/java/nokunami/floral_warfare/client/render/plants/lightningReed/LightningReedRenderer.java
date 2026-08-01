package nokunami.floral_warfare.client.render.plants.lightningReed;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.LightningReedModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyLightningReedModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;

public class LightningReedRenderer<T extends LightningReed> extends AgeablePlantRenderer<T, LightningReedModel<T>> {

    public LightningReedRenderer(EntityRendererProvider.Context context) {
        super(context, new LightningReedModel<>(context.bakeLayer(FWModelLayers.LIGHTNING_REED)), 0.5F);
        addLayer(new LightningReedOutlineLayer<>(this, context));
    }

    @Override
    public IAgeableModelProvider<T, LightningReedModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyLightningReedModel<>(context));
    }
}