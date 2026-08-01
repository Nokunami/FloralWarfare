package nokunami.floral_warfare.client.render.plants.splitPea;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SplitPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabySplitPeaModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyPlantModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.appease.SplitPea;

public class SplitPeaRenderer<T extends SplitPea> extends AgeablePlantRenderer<T, SplitPeaModel<T>> {

    public SplitPeaRenderer(EntityRendererProvider.Context context) {
        super(context, new SplitPeaModel<>(context.bakeLayer(FWModelLayers.SPLIT_PEA)), 0.5F);
    }

//    @Override
//    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//
//        float lF = Mth.rotLerp(partialTicks, entity.syBodyRotO(), entity.syBodyRot());
//        float lF1 = Mth.rotLerp(partialTicks, entity.syHeadRotO(), entity.syHeadRot());
//        float netHeadYaw = lF1 - lF;
//        float headPitch = Mth.lerp(partialTicks, entity.sxRotO(), entity.getsxRot());
//
//        this.model.getHeadRotations(netHeadYaw, headPitch);
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
//    }

//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        return FWTextureUtils.SPLIT_PEA;
//    }

    @Override
    public IAgeableModelProvider<T, SplitPeaModel<T>> getBabyRenderer(EntityRendererProvider.Context context) {
        return new BabyPlantModelProvider<>(new BabySplitPeaModel<>(context));
    }
}