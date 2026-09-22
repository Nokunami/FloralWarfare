package nokunami.floral_warfare.client.render.plants.basic.sunflower;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySunflowerModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.client.render.entity.layers.FWCustomHeadLayer;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;

@OnlyIn(Dist.CLIENT)
public class SunflowerRenderer<T extends Sunflower> extends AgeablePlantRenderer<T, SunflowerModel<T>> {

    public SunflowerRenderer(EntityRendererProvider.Context context) {
        super(context, new SunflowerModel<>(context.bakeLayer(FWModelLayers.SUNFLOWER)), 0.5F);
        addLayer(new SunflowerFaceLayer<>(this));
        addLayer(new SunflowerGlowLayer<>(this));
        addLayer(new FWCustomHeadLayer<>(this, context.getModelSet(), context.getItemInHandRenderer()));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return sunflower(entity.isPlantBaby() ? (entity.blink ? 11 : 10) : 0);
//    }

    @Override
    public IFWModelProvider<T, SunflowerModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabySunflowerModel<>(context));
    }
}
