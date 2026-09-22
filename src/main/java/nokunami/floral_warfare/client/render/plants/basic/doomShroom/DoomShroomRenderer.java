package nokunami.floral_warfare.client.render.plants.basic.doomShroom;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.DoomShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyDoomShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.CooldownIndicatorLayer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;

public class DoomShroomRenderer<T extends DoomShroom> extends AgeablePlantRenderer<T, DoomShroomModel<T>> {

    public DoomShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new DoomShroomModel<>(context.bakeLayer(FWModelLayers.DOOM_SHROOM)), 0.5F);
        addLayer(new DoomShroomEyesLayer<>(this));
        addLayer(new CooldownIndicatorLayer<>(this));
    }

    @Override
    public IFWModelProvider<T, DoomShroomModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyDoomShroomModel<>(context));
    }
}
