package nokunami.floral_warfare.client.render.plants.iceShroom;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.IceShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.winter.IceShroom;
import org.jetbrains.annotations.NotNull;

public class IceShroomRenderer<T extends IceShroom> extends PlantRenderer<T, IceShroomModel<T>> {

    public IceShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new IceShroomModel<>(context.bakeLayer(FWModelLayers.ICE_SHROOM)), 0.5F);
        addLayer(new IceShroomCooldownLayer<>(this, context));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.ICE_SHROOM[i];
    }
}
