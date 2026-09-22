package nokunami.floral_warfare.client.render.plants.basic.shadowPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;

@OnlyIn(Dist.CLIENT)
public class ShadowPeaRenderer<T extends ShadowPea> extends AgeablePlantRenderer<T, ShadowPeaModel<T>> {

    public ShadowPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new ShadowPeaModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA)), 0.5F);
        addLayer(new ShadowPeaLayer<>(this, context));
//        addLayer(new FirePeaLayer<>(this, context));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int blink = entity.isBlinking() || !entity.isPlantAlive() ? 1 : 0;
//        int i = (entity.isBaby() ? 2 : 0) + blink;
//        return entity.isWet() ? FWTextureUtils.PEASHOOTER[i] : FWTextureUtils.FIRE_PEA[(entity.isBaby() ? 4 : 0) + blink];
//    }

    @Override
    public IFWModelProvider<T, ShadowPeaModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return null;
    }
}