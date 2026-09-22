package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ScaredyShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyScaredyShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;

public class ScaredyShroomRenderer<T extends ScaredyShroom> extends AgeablePlantRenderer<T, ScaredyShroomModel<T>> {

    public ScaredyShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new ScaredyShroomModel<>(context.bakeLayer(FWModelLayers.SCAREDY_SHROOM)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, ScaredyShroomModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyScaredyShroomModel<>(context));
    }
}