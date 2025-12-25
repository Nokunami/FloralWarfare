package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.ScaredyShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.ail.ScaredyShroom;
import org.jetbrains.annotations.NotNull;

public class ScaredyShroomRenderer<T extends ScaredyShroom> extends PlantRenderer<T, ScaredyShroomModel<T>> {

    public ScaredyShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new ScaredyShroomModel<>(context.bakeLayer(FWModelLayers.SCAREDY_SHROOM)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isPlantSleeping() ? 1 : 0;
        return FWTextureUtils.SCAREDY_SHROOM[i];
    }
}
