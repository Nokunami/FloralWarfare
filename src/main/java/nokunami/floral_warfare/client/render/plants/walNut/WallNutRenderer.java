package nokunami.floral_warfare.client.render.plants.walNut;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.WallnutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

public class WallNutRenderer<T extends WallNut> extends PlantRenderer<T, WallnutModel<T>> {

    public WallNutRenderer(EntityRendererProvider.Context context) {
        super(context, new WallnutModel<>(context.bakeLayer(FWModelLayers.WALL_NUT)), 0.5F);
        addLayer(new WallNutEyesLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = 0;
//        if (entity.getHealth() < (entity.getMaxHealth() / 3) * 2) i = 1;
//        if (entity.getHealth() < (entity.getMaxHealth() / 3)) i = 2;
        int i = entity.getDegradationStage();
        return FWTextureUtils.WALL_NUT[i];
    }
}
