package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.WallNutModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyWallNutModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

public class WallNutRenderer<T extends WallNut> extends AgeablePlantRenderer<T, WallNutModel<T>> {

    public WallNutRenderer(EntityRendererProvider.Context context) {
        super(context, new WallNutModel<>(context.bakeLayer(FWModelLayers.WALL_NUT)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.wallNut(entity, entity.getCrackiness().ordinal());
    }

    @Override
    public IFWModelProvider<T, WallNutModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyWallNutModel<>(context));
    }
}
