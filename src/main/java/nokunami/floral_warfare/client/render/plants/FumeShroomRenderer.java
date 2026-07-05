package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.FumeShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyFumeShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import org.jetbrains.annotations.NotNull;

public class FumeShroomRenderer<T extends FumeShroom> extends AgeablePlantRenderer<T, FumeShroomModel<T>> {

    public FumeShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new FumeShroomModel<>(context.bakeLayer(FWModelLayers.FUME_SHROOM)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = (entity.isBaby() ? 2 : 0) + (entity.isPlantSleeping() || entity.blink ? 1 : 0);
//        if (entity.getSporeType() > 0) return FWTextureUtils.FUME_SHROOM_AIL[i];
//        return FWTextureUtils.FUME_SHROOM[i];
        return FWTextureUtils.ailShroom(entity, entity.getSporeType() > 0);
    }

    @Override
    public IAgeableModelProvider<T, FumeShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
//        return new BabyFumeShroomRenderer<>(rendererContext);
        return new BabyPlantModelProvider<>(new BabyFumeShroomModel<>(context));
    }
}
