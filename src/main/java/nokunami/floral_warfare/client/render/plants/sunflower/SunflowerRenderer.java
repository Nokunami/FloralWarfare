package nokunami.floral_warfare.client.render.plants.sunflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.SunflowerModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SunflowerRenderer<T extends Sunflower> extends PlantRenderer<T, SunflowerModel<T>> {

    public SunflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new SunflowerModel<>(context.bakeLayer(FWModelLayers.SUNFLOWER)), 0.5F);
        addLayer(new SunflowerEyesLayer<>(this));
        addLayer(new SunflowerMouthLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SUNFLOWER;
    }
}
