package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.PuffShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.ail.PuffShroom;
import org.jetbrains.annotations.NotNull;

public class PuffShroomRenderer<T extends PuffShroom> extends PlantRenderer<T, PuffShroomModel<T>> {

    public PuffShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new PuffShroomModel<>(context.bakeLayer(FWModelLayers.PUFF_SHROOM)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isPlantSleeping() ? 1 : 0;
        if (entity.getSporeType() > 0) return FWTextureUtils.PUFF_SHROOM_AIL[i];
        return FWTextureUtils.PUFF_SHROOM[i];
    }
}
