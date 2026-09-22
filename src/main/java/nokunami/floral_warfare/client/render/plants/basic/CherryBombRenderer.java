package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CherryBombModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCherryBombModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;

public class CherryBombRenderer<T extends CherryBomb> extends AgeablePlantRenderer<T, CherryBombModel<T>> {

    public CherryBombRenderer(EntityRendererProvider.Context context) {
        super(context, new CherryBombModel<>(context.bakeLayer(FWModelLayers.CHERRY_BOMB)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, CherryBombModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyCherryBombModel<>(context));
    }
}