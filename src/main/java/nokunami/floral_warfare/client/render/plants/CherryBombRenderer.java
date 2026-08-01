package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CherryBombModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCherryBombModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;

public class CherryBombRenderer<T extends CherryBomb> extends AgeablePlantRenderer<T, CherryBombModel<T>> {

    public CherryBombRenderer(EntityRendererProvider.Context context) {
        super(context, new CherryBombModel<>(context.bakeLayer(FWModelLayers.CHERRY_BOMB)), 0.5F);
    }

    @Override
    public IAgeableModelProvider<T, CherryBombModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyCherryBombModel<>(context));
    }
}