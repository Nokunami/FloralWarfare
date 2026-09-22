package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.WinterMelonModel;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.plants.basic.winter.WinterMelon;

public class WinterMelonRenderer<T extends WinterMelon> extends PlantRenderer<T, WinterMelonModel<T>> {

    public WinterMelonRenderer(EntityRendererProvider.Context context) {
        super(context, new WinterMelonModel<>(context.bakeLayer(FWModelLayers.WINTER_MELON)), 0.5F);
    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        boolean isAttacking = entity.isAct() && (entity.getActTick() > 51);
//        int i = !entity.canPerformActions() || entity.blink || isAttacking ? 1 : 0;
//        return FWTextureUtils.WINTER_MELON[i];
//    }
}
