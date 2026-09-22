package nokunami.floral_warfare.client.render.plants.basic.solarPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SolarPeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import org.jetbrains.annotations.NotNull;

public class SolarPeaRenderer<T extends SolarPea> extends PlantRenderer<T, SolarPeaModel<T>> {

    public SolarPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new SolarPeaModel<>(context.bakeLayer(FWModelLayers.SOLAR_PEA)), 0.5F);
        addLayer(new SolarPeaEmissiveLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.SOLAR_PEA[0];
    }
}
