package nokunami.floral_warfare.client.render.plants.potatoMine;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class PotatoMineRenderer<T extends PotatoMine> extends PlantRenderer<T, PotatoMineModel<T>> {

    public PotatoMineRenderer(EntityRendererProvider.Context context) {
        super(context, new PotatoMineModel<>(context.bakeLayer(FWModelLayers.POTATO_MINE)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.POTATO_MINE;
    }
}
