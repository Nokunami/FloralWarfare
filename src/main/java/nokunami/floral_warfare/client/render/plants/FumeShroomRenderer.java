package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.FumeShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import org.jetbrains.annotations.NotNull;

public class FumeShroomRenderer<T extends FumeShroom> extends PlantRenderer<T, FumeShroomModel<T>> {

    public FumeShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new FumeShroomModel<>(context.bakeLayer(FWModelLayers.FUME_SHROOM)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        boolean attacking = (entity.getActTick() > entity.getDefaultActionDelay() - (entity.getAnimDelay() + 5)) && entity.isAggressive();
        boolean attacking = (entity.getActTick() > entity.getDefaultActionDelay() - (entity.getAnimDelay() + 15)) && entity.isAggressive();
        int i = entity.isPlantSleeping() || attacking ? 1 : 0;
        if (entity.getSporeType() > 0) return FWTextureUtils.FUME_SHROOM_AIL[i];
        return FWTextureUtils.FUME_SHROOM[i];
    }
}
