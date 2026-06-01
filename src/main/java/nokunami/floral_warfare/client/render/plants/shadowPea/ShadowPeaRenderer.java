package nokunami.floral_warfare.client.render.plants.shadowPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class ShadowPeaRenderer<T extends ShadowPea> extends AgeablePlantRenderer<T, ShadowPeaModel<T>> {

    public ShadowPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new ShadowPeaModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA)), 0.5F);
        addLayer(new ShadowPeaEmissiveLayer<>(this, context));
//        addLayer(new FirePeaFireLayer<>(this, context));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int blink = entity.blink || !entity.isPlantAlive() ? 1 : 0;
        int i = (entity.isBaby() ? 2 : 0) + blink;
        return entity.isWet() ? FWTextureUtils.PEASHOOTER[i] : FWTextureUtils.FIRE_PEA[(entity.isBaby() ? 4 : 0) + blink];
    }

    @Override
    public IAgeableModelProvider<T, ShadowPeaModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return null;
    }
}