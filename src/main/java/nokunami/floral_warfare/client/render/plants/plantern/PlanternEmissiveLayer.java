package nokunami.floral_warfare.client.render.plants.plantern;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PlanternModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import org.jetbrains.annotations.NotNull;

public class PlanternEmissiveLayer<T extends Plantern> extends RenderLayer<T, PlanternModel<T>> {
    private final PlanternModel<T> model;

    public PlanternEmissiveLayer(RenderLayerParent<T, PlanternModel<T>> pRenderer, EntityRendererProvider.Context context) {
        super(pRenderer);
        model = new PlanternModel<>(context.bakeLayer(FWModelLayers.PLANTERN_INVERT));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.PLANTERN[3]));
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
            float leafSwing = entity.customWalkAnim.position(partialTick);
            float leafSwingAmount = entity.customWalkAnim.speed(partialTick);
            float bodyRot = entity.bodyRotation.position(partialTick);
            float bodyRotAmount = entity.bodyRotation.speed(partialTick);

            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
            getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//            model.extraAnim(entity, new FWModelProperties()
//                    .setLimbSwings(limbSwing, limbSwingAmount)
//                    .setLeafSwings(leafSwing, leafSwingAmount)
//                    .setBodyRotation(bodyRot, bodyRotAmount)
//                    .setFall(fall)
//                    .ticks(partialTick, ageInTicks));
            model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks));
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();
        }
    }
}
