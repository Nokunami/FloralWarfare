package nokunami.floral_warfare.client.render.plants.basic.curendula;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CurendulaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyCurendulaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;

@OnlyIn(Dist.CLIENT)
public class CurendulaRenderer<T extends Curendula> extends AgeablePlantRenderer<T, CurendulaModel<T>> {

    public CurendulaRenderer(EntityRendererProvider.Context context) {
        super(context, new CurendulaModel<>(context.bakeLayer(FWModelLayers.CURENDULA)), 0.5F);
        addLayer(new CurendulaGlowLayer<>(this));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        boolean producingSun = (entity.getActTick() > entity.getDefaultDelay() - (entity.getStartAnimDelay() + 5) || entity.brightnessLayer > 0) && entity.isAct() && entity.getSupportState();
//        int i = !entity.canPerformActions() || entity.blink || producingSun ? 1 : 0;
//        return FWTextureUtils.CURENDULA[i];
//    }

    @Override
    public IFWModelProvider<T, CurendulaModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyCurendulaModel<>(context));
    }
}
