package nokunami.floral_warfare.client.render.plants.basic.sprout;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SproutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SunSproutRenderer<T extends AbstractSprout> extends PlantRenderer<T, SproutModel<T>> {

    public SunSproutRenderer(EntityRendererProvider.Context context) {
        super(context, new SproutModel<>(context.bakeLayer(FWModelLayers.SPROUT)), 0.25F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SUN_SPROUT;
    }
}
