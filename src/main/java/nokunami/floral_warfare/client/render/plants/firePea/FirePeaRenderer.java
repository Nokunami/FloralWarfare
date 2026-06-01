package nokunami.floral_warfare.client.render.plants.firePea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.FirePeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyFirePeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class FirePeaRenderer<T extends FirePea> extends AgeablePlantRenderer<T, FirePeaModel<T>> {

    public FirePeaRenderer(EntityRendererProvider.Context context) {
        super(context, new FirePeaModel<>(context.bakeLayer(FWModelLayers.FIRE_PEA)), 0.5F);
        addLayer(new FirePeaEmissiveLayer<>(this));
        addLayer(new FirePeaFireLayer<>(this, context));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        int blink = entity.blink || !entity.isPlantAlive() ? 1 : 0;
        int i = (entity.isBaby() ? 2 : 0) + blink;
        return entity.isWet() ? FWTextureUtils.PEASHOOTER[i] : FWTextureUtils.FIRE_PEA[(entity.isBaby() ? 4 : 0) + blink];
    }

    @Override
    public IAgeableModelProvider<T, FirePeaModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyFirePeaModel<>(context));
    }
}