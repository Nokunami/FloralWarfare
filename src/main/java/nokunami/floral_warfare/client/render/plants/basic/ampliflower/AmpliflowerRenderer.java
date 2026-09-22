package nokunami.floral_warfare.client.render.plants.basic.ampliflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.AmpliflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyAmpliflowerModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;

public class AmpliflowerRenderer<T extends Ampliflower> extends AgeablePlantRenderer<T, AmpliflowerModel<T>> {

    public AmpliflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new AmpliflowerModel<>(context.bakeLayer(FWModelLayers.AMPLIFLOWER)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, AmpliflowerModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyAmpliflowerModel<>(context));
    }
}
