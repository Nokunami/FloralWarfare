package nokunami.floral_warfare.client.render.plants.basic.sprout;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SproutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;
import nokunami.floral_warfare.common.entity.plants.sprout.LatentSprout;
import nokunami.floral_warfare.common.entity.plants.sprout.PeaSprout;
import nokunami.floral_warfare.common.entity.plants.sprout.SunSprout;
import org.jetbrains.annotations.NotNull;

public class SproutRenderer<T extends AbstractSprout> extends PlantRenderer<T, SproutModel<T>> {

    public SproutRenderer(EntityRendererProvider.Context context) {
        super(context, new SproutModel<>(context.bakeLayer(FWModelLayers.SPROUT)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        if (entity instanceof SunSprout) return FWTextureUtils.SUN_SPROUT;
        if (entity instanceof PeaSprout) return FWTextureUtils.PEA_SPROUT;
        if (entity instanceof LatentSprout) return FWTextureUtils.LATENT_SPROUT;
        return FWTextureUtils.SPROUT;
    }
}
