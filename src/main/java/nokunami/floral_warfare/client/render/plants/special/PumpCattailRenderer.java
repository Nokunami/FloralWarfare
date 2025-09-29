package nokunami.floral_warfare.client.render.plants.special;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.PumpCattailModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.special.PumpCattail;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class PumpCattailRenderer<T extends PumpCattail> extends PlantRenderer<T, PumpCattailModel<T>> {

    public PumpCattailRenderer(EntityRendererProvider.Context context) {
        super(context, new PumpCattailModel<>(context.bakeLayer(FWModelLayers.PUMP_CATTAIL)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = !entity.isPlantAlive() || entity.isPlantSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.PUMP_CATTAIL[i];
    }
}
