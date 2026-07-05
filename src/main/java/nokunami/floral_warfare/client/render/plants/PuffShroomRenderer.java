package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PuffShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyPuffShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import org.jetbrains.annotations.NotNull;

public class PuffShroomRenderer<T extends PuffShroom> extends AgeablePlantRenderer<T, PuffShroomModel<T>> {

    public PuffShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new PuffShroomModel<>(context.bakeLayer(FWModelLayers.PUFF_SHROOM)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.ailShroom(entity, entity.getSporeType() > 0);
    }

    @Override
    public IAgeableModelProvider<T, PuffShroomModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyPuffShroomModel<>(context));
    }
}
