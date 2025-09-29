package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.FumeShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.ail.FumeShroom;
import org.jetbrains.annotations.NotNull;

public class FumeShroomRenderer<T extends FumeShroom> extends PlantRenderer<T, FumeShroomModel<T>> {

    public FumeShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new FumeShroomModel<>(context.bakeLayer(FWModelLayers.FUME_SHROOM)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isPlantSleeping() ? 1 : 0;
        return FWTextureUtils.FUME_SHROOM[i];
    }
}
