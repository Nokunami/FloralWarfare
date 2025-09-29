package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.CattailModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.spear.Cattail;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class CattailRenderer<T extends Cattail> extends PlantRenderer<T, CattailModel<T>> {

    public CattailRenderer(EntityRendererProvider.Context context) {
        super(context, new CattailModel<>(context.bakeLayer(FWModelLayers.CATTAIL)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = !entity.isPlantAlive() || entity.isPlantSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.CATTAIL[i];
    }
}
