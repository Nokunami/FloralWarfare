package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.DoomShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.bombard.DoomShroom;
import org.jetbrains.annotations.NotNull;

public class DoomShroomRenderer<T extends DoomShroom> extends PlantRenderer<T, DoomShroomModel<T>> {

    public DoomShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new DoomShroomModel<>(context.bakeLayer(FWModelLayers.DOOM_SHROOM)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.DOOM_SHROOM;
    }
}
