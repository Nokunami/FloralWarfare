package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.TallNutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.TallNut;
import org.jetbrains.annotations.NotNull;

public class TallNutRenderer<T extends TallNut> extends PlantRenderer<T, TallNutModel<T>> {

    public TallNutRenderer(EntityRendererProvider.Context context) {
        super(context, new TallNutModel<>(context.bakeLayer(FWModelLayers.TALL_NUT)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.TALL_NUT[entity.getCrackiness().ordinal()];
    }
}
