package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.SnowpeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.winter.Snowpea;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SnowpeaRenderer<T extends Snowpea> extends PlantRenderer<T, SnowpeaModel<T>> {

    public SnowpeaRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowpeaModel<>(context.bakeLayer(FWModelLayers.SNOWPEA)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SNOWPEA;
    }
}
