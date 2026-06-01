package nokunami.floral_warfare.client.render.plants.walNut;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.WallNutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

public class WallNutRenderer<T extends WallNut> extends PlantRenderer<T, WallNutModel<T>> {

    public WallNutRenderer(EntityRendererProvider.Context context) {
        super(context, new WallNutModel<>(context.bakeLayer(FWModelLayers.WALL_NUT)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int i = entity.getCrackiness().ordinal();
        return FWTextureUtils.WALL_NUT[i];
    }
}
