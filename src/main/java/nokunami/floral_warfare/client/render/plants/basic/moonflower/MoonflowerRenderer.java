package nokunami.floral_warfare.client.render.plants.basic.moonflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MoonflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyMoonflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySunflowerModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.Moonflower;

public class MoonflowerRenderer<T extends Moonflower> extends AgeablePlantRenderer<T, MoonflowerModel<T>> {

    public MoonflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new MoonflowerModel<>(context.bakeLayer(FWModelLayers.MOONFLOWER)), 0.5F);
        addLayer(new MoonflowerLayer<>(this));
    }

    @Override
    public IFWModelProvider<T, MoonflowerModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyMoonflowerModel<>(context));
    }
}
