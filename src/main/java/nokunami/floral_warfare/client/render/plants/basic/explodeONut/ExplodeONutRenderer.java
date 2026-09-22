package nokunami.floral_warfare.client.render.plants.basic.explodeONut;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.WallNutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.ExplodeONut;
import org.jetbrains.annotations.NotNull;

public class ExplodeONutRenderer<T extends ExplodeONut> extends PlantRenderer<T, WallNutModel<T>> {

    public ExplodeONutRenderer(EntityRendererProvider.Context context) {
        super(context, new WallNutModel<>(context.bakeLayer(FWModelLayers.WALL_NUT)), 0.5F);
        addLayer(new ExplodeONutEmissiveLayer<>(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.EXPLODE_O_NUT[entity.getCrackiness().ordinal()];
        return FWTextureUtils.wallNut(entity, entity.getCrackiness().ordinal());
    }
}
