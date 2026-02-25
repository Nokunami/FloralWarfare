package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.SnowPeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SnowPeaRenderer<T extends SnowPea> extends PlantRenderer<T, SnowPeaModel<T>> {

    public SnowPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowPeaModel<>(context.bakeLayer(FWModelLayers.SNOW_PEA)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SNOW_PEA[entity.blink ? 1 : 0];
    }
}
