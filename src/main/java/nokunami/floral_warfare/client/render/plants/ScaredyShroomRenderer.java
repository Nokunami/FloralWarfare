package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ScaredyShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyScaredyShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;

public class ScaredyShroomRenderer<T extends ScaredyShroom> extends AgeablePlantRenderer<T, ScaredyShroomModel<T>> {

    public ScaredyShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new ScaredyShroomModel<>(context.bakeLayer(FWModelLayers.SCAREDY_SHROOM)), 0.5F);
    }

    @Override
    public IAgeableModelProvider<T, ScaredyShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyScaredyShroomModel<>(context));
    }
}