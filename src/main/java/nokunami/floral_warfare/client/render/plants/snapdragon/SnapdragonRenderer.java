package nokunami.floral_warfare.client.render.plants.snapdragon;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SnapdragonModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySnapdragonModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;

import static nokunami.floral_warfare.client.render.FWTextureUtils.genericPlant;

public class SnapdragonRenderer<T extends Snapdragon> extends AgeablePlantRenderer<T, SnapdragonModel<T>> {

    public SnapdragonRenderer(EntityRendererProvider.Context context) {
        super(context, new SnapdragonModel<>(context.bakeLayer(FWModelLayers.SNAPDRAGON)), 0.5F);
        addLayer(new SnapdragonGlowLayer<>(this));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = (!entity.canPerformActions() || entity.blink ? 1 : 0) + (entity.isBaby() ? 2 : 0);
//        return FWTextureUtils.SNAPDRAGON[i];
//        return genericPlant(entity);
//    }

    @Override
    public IAgeableModelProvider<T, SnapdragonModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabySnapdragonModel<>(context));
    }
}
