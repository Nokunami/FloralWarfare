package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CherryBombModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class CherryBombRenderer<T extends CherryBomb> extends PlantRenderer<T, CherryBombModel<T>> {

    public CherryBombRenderer(EntityRendererProvider.Context context) {
        super(context, new CherryBombModel<>(context.bakeLayer(FWModelLayers.CHERRY_BOMB)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.CHERRY_BOMB;
    }
}
