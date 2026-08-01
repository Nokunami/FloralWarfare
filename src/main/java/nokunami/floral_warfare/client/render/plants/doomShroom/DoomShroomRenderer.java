package nokunami.floral_warfare.client.render.plants.doomShroom;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.DoomShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyDoomShroomModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.CooldownIndicatorLayer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;

public class DoomShroomRenderer<T extends DoomShroom> extends AgeablePlantRenderer<T, DoomShroomModel<T>> {

    public DoomShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new DoomShroomModel<>(context.bakeLayer(FWModelLayers.DOOM_SHROOM)), 0.5F);
        addLayer(new DoomShroomEyesLayer<>(this));
        addLayer(new CooldownIndicatorLayer<>(this));
    }

    @Override
    public IAgeableModelProvider<T, DoomShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyDoomShroomModel<>(context));
    }
}
