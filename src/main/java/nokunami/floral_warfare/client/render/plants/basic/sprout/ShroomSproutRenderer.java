package nokunami.floral_warfare.client.render.plants.basic.sprout;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ShroomSproutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;
import org.jetbrains.annotations.NotNull;

public class ShroomSproutRenderer<T extends AbstractSprout> extends PlantRenderer<T, ShroomSproutModel<T>> {

    public ShroomSproutRenderer(EntityRendererProvider.Context context) {
        super(context, new ShroomSproutModel<>(context.bakeLayer(FWModelLayers.SHROOM_SPROUT)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SHROOM_SPROUT;
    }
}
