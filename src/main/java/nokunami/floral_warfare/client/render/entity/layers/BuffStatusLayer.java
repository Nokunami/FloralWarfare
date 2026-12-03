package nokunami.floral_warfare.client.render.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.client.IArmorWearer;
import nokunami.floral_warfare.client.model.buffStatus.FrozenIciclesModel;
import nokunami.floral_warfare.client.model.misc.ButteredModel;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.ModelPartUtils.setPart;
import static nokunami.floral_warfare.client.render.FWTextureUtils.buffStatusModel;
import static nokunami.floral_warfare.client.render.FWTextureUtils.entity;
import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public class BuffStatusLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final RenderLayerParent<T, M> parent;
    ButteredModel model;
    FrozenIciclesModel frozenIciclesModel;

    public BuffStatusLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        parent = renderer;
        model = new ButteredModel(context);
        frozenIciclesModel = new FrozenIciclesModel(context);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        var buffData = statusData(entity);
        if (buffData.hasBuff(FWBuffStatuses.HYPNOTIZED)) {
            var vc = buffer.getBuffer(RenderType.entityTranslucentCull(parent.getTextureLocation(entity)));
            getParentModel().renderToBuffer(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY, 0.75F, 0, 1, 0.65F);
        }
        if (buffData.hasBuff(FWBuffStatuses.BUTTERED)) {
            var parentModel = getParentModel();

            poseStack.pushPose();
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(entity("misc/buttered.png")));
//            if (parentModel instanceof HumanoidModel<?> humanoidModel) {
//                humanoidModel.body.translateAndRotate(poseStack);
//            }
//            if (parentModel instanceof HierarchicalModel<?> zombieModel) {
//                zombieModel.root().translateAndRotate(poseStack);
//            }
//            if (parentModel instanceof HeadedModel headedModel) {
//                poseStack.translate(0, -0.5, 0);
//                headedModel.getHead().translateAndRotate(poseStack);
//            }
            if (parentModel instanceof IArmorWearer armorWearer) {
                setPart(model.projectile).zero();
                armorWearer.headList().forEach(part -> {
                    poseStack.pushPose();
                    armorWearer.translateToHead(part, poseStack);
                    poseStack.translate(0, -0.75, -0.15);
                    poseStack.mulPose(Axis.YP.rotationDegrees(30));
                    model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
                    poseStack.popPose();
                });
            }

//            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();
        }
        if (buffData.hasBuff(FWBuffStatuses.CHILLED)) {
            var vc = buffer.getBuffer(RenderType.entityTranslucentCull(parent.getTextureLocation(entity)));
            var chilledBuff = buffData.getBuff(FWBuffStatuses.CHILLED.get());
            float i = chilledBuff != null ? chilledBuff.getAmplifier() + 1 : 0;
            float red = 1 - Mth.clamp((i / 7) * 0.5F, 0, 0.5F);
            float green = 1 - Mth.clamp((i / 7) * 0.5F, 0, 0.5F);
            float alpha = 1 - Mth.clamp((i / 7) * 0.5F, 0, 0.5F);
//            getParentModel().renderToBuffer(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY, red, green, 1, 0.5F);
            getParentModel().renderToBuffer(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY, red, green, 1, alpha);
        }
        if (buffData.hasBuff(FWBuffStatuses.FROZEN)) {
            VertexConsumer frozenIcicleVC = buffer.getBuffer(RenderType.entityTranslucentCull(buffStatusModel("frozen_icicles.png")));
            float size = entity.getBbWidth() * 1.25F;
            float bodyRot = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);

            poseStack.pushPose();
            poseStack.mulPose(Axis.YN.rotationDegrees(bodyRot));
            poseStack.translate(0, 1.5, 0);
            poseStack.scale(size, size, size);
            frozenIciclesModel.render(poseStack, frozenIcicleVC, packedLight);
            poseStack.popPose();
        }
    }
}