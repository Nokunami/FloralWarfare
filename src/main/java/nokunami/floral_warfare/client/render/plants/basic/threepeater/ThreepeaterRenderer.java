package nokunami.floral_warfare.client.render.plants.basic.threepeater;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ThreepeaterModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyThreepeaterModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Threepeater;

@OnlyIn(Dist.CLIENT)
public class ThreepeaterRenderer<T extends Threepeater> extends AgeablePlantRenderer<T, ThreepeaterModel<T>> {

    public ThreepeaterRenderer(EntityRendererProvider.Context context) {
        super(context, new ThreepeaterModel<>(context.bakeLayer(FWModelLayers.THREEPEATER)), 0.5F);
    }

    @Override
    public IFWModelProvider<T, ThreepeaterModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyThreepeaterModel<>(context));
    }

//    @Override
//    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
////        float lF = Mth.lerp(partialTicks, entity.lyBodyRotO(), entity.lyBodyRot());
////        float lF1 = Mth.lerp(partialTicks, entity.lyHeadRotO(), entity.lyHeadRot());
////        float lNetHeadYaw = lF1 - lF;
////        float lHeadPitch = Mth.lerp(partialTicks, entity.lxRotO(), entity.getlxRot());
////        this.model.setLeftHead(lNetHeadYaw, lHeadPitch);
////
////        float rF = Mth.lerp(partialTicks, entity.ryBodyRotO(), entity.ryBodyRot());
////        float rF1 = Mth.lerp(partialTicks, entity.ryHeadRotO(), entity.ryHeadRot());
////        float rNetHeadYaw = rF1 - rF;
////        float rHeadPitch = Mth.lerp(partialTicks, entity.rxRotO(), entity.getrxRot());
////        this.model.setRightHead(rNetHeadYaw, rHeadPitch);
//
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
//    }
}
