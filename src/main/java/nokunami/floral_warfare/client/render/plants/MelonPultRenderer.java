package nokunami.floral_warfare.client.render.plants;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MelonPultModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyMelonPultModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;

@OnlyIn(Dist.CLIENT)
public class MelonPultRenderer<T extends MelonPult> extends AgeablePlantRenderer<T, MelonPultModel<T>> {

    public MelonPultRenderer(EntityRendererProvider.Context context) {
        super(context, new MelonPultModel<>(context.bakeLayer(FWModelLayers.MELON_PULT)), 0.5F);
    }

    @Override
    public IAgeableModelProvider<T, MelonPultModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabyMelonPultModel<>(context));
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
//        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
//        return FWTextureUtils.MELON_PULT[i];
//    }
}