package nokunami.floral_warfare.client.render.plants.iceShroom;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.IceShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.CooldownIndicatorLayer;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;
import org.jetbrains.annotations.NotNull;

public class IceShroomRenderer<T extends IceShroom> extends PlantRenderer<T, IceShroomModel<T>> {

    public IceShroomRenderer(EntityRendererProvider.Context context) {
        super(context, new IceShroomModel<>(context.bakeLayer(FWModelLayers.ICE_SHROOM)), 0.5F);
        addLayer(new CooldownIndicatorLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.isSleeping() || entity.blink ? 1 : 0;
        return FWTextureUtils.ICE_SHROOM[i];
    }
}
