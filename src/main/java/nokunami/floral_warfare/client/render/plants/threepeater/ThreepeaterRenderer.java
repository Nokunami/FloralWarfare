package nokunami.floral_warfare.client.render.plants.threepeater;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.ThreepeaterModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.client.render.entity.PlantRenderer;
import nokunami.floral_warfare.common.entity.living.plants.appease.Threepeater;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class ThreepeaterRenderer<T extends Threepeater> extends PlantRenderer<T, ThreepeaterModel<T>> {

    public ThreepeaterRenderer(EntityRendererProvider.Context context) {
        super(context, new ThreepeaterModel<>(context.bakeLayer(FWModelLayers.THREEPEATER)), 0.5F);
    }

    @Override
    public void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

//        float f = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
//        float f1 = Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot);
//        float netHeadYaw = f1 - f;
//        float headPitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        
        float lF = Mth.rotLerp(partialTicks, entity.lyBodyRotO(), entity.lyBodyRot());

        float lF1 = Mth.rotLerp(partialTicks, entity.lyHeadRotO(), entity.lyHeadRot());
//        float lF1 = Mth.rotLerp(partialTicks, entity.leftHead.yHeadRotO, entity.leftHead.yHeadRot);
        float lNetHeadYaw = lF1 - lF;
        float lHeadPitch = Mth.lerp(partialTicks, entity.lxRotO(), entity.getlxRot());
//        float lHeadPitch = Mth.lerp(partialTicks, entity.leftHead.xRotO, entity.leftHead.getXRot());
        this.model.setLeftHead(lNetHeadYaw, lHeadPitch);

        float rF = Mth.rotLerp(partialTicks, entity.ryBodyRotO(), entity.ryBodyRot());
        float rF1 = Mth.rotLerp(partialTicks, entity.ryHeadRotO(), entity.ryHeadRot());
        float rNetHeadYaw = rF1 - rF;
        float rHeadPitch = Mth.lerp(partialTicks, entity.rxRotO(), entity.getrxRot());
        this.model.setRightHead(rNetHeadYaw, rHeadPitch);
//        this.model.getHeadRotations(entity, partialTicks);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return FWTextureUtils.THREEPEATER;
    }
}
