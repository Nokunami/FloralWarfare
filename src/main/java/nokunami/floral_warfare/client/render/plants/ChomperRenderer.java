package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ChomperModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyChomperModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;

public class ChomperRenderer<T extends Chomper> extends AgeablePlantRenderer<T, ChomperModel<T>> {

    public ChomperRenderer(EntityRendererProvider.Context context) {
        super(context, new ChomperModel<>(context.bakeLayer(FWModelLayers.CHOMPER)), 0.5F);
    }

    @Override
    public IAgeableModelProvider<T, ChomperModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyChomperModel<>(context));
    }
}
