package nokunami.floral_warfare.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public abstract class FWMobRenderer<T extends AbstractPlant, M extends EntityModel<T>> extends MobRenderer<T, M> {

    public FWMobRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) { super(context, model, shadowRadius); }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTicks, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        super.render(pEntity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        if (MinecraftForge.EVENT_BUS.post(new RenderLivingEvent.Pre<>(entity, this, partialTicks, poseStack, buffer, packedLight))) return;
        poseStack.pushPose();
        model.attackTime = getAttackAnim(entity, partialTicks);

        boolean shouldSit = entity.isPassenger() && (entity.getVehicle() != null && entity.getVehicle().shouldRiderSit());
        model.riding = shouldSit;
        model.young = entity.isBaby();
        float bodyYaw = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
        float headYaw = Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot);
        float netHeadYaw = headYaw - bodyYaw;
        if (shouldSit && entity.getVehicle() instanceof LivingEntity vehicle) {
            bodyYaw = Mth.rotLerp(partialTicks, vehicle.yBodyRotO, vehicle.yBodyRot);
            netHeadYaw = headYaw - bodyYaw;
            float f3 = Mth.wrapDegrees(netHeadYaw);
            if (f3 < -85) f3 = -85;

            if (f3 >= 85) f3 = 85;

            bodyYaw = headYaw - f3;
            if (f3 * f3 > 2500) bodyYaw += f3 * 0.2F;

            netHeadYaw = headYaw - bodyYaw;
        }

        float headPitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        if (isEntityUpsideDown(entity)) {
            headPitch *= -1;
            netHeadYaw *= -1;
        }

        if (entity.hasPose(Pose.SLEEPING)) {
            Direction direction = entity.getBedOrientation();
            if (direction != null) {
                float f4 = entity.getEyeHeight(Pose.STANDING) - 0.1F;
                poseStack.translate((float) (-direction.getStepX()) * f4, 0, (float) (-direction.getStepZ()) * f4);
            }
        }

        float ageInTicks = getBob(entity, partialTicks);
        setupRotations(entity, poseStack, ageInTicks, bodyYaw, partialTicks);
        poseStack.scale(-1, -1, 1);
        scale(entity, poseStack, partialTicks);
        poseStack.translate(0, -1.501F, 0);
        float limbSwingAmount = 0, limbSwing = 0;
        if (!shouldSit && entity.isAlive()) {
            limbSwingAmount = entity.walkAnimation.speed(partialTicks);
            limbSwing = entity.walkAnimation.position(partialTicks);
            if (entity.isBaby()) limbSwing *= 3;

//            if (limbSwingAmount > 1)
//                limbSwingAmount = 1;
            limbSwingAmount = Math.min(limbSwingAmount, 1);
        }

        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        Minecraft mc = Minecraft.getInstance();
        boolean bodyVisible = isBodyVisible(entity);
        boolean flag1 = !bodyVisible && !entity.isInvisibleTo(mc.player);
        boolean flag2 = mc.shouldEntityAppearGlowing(entity);
        RenderType rendertype = getRenderType(entity, bodyVisible, flag1, flag2);
        if (rendertype != null) {
            VertexConsumer vertexconsumer = buffer.getBuffer(rendertype);
            int i = getOverlayCoords(entity, getWhiteOverlayProgress(entity, partialTicks));
            var rgb = getColors(entity);
            var a = getAlpha(entity, partialTicks);
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, i, rgb[0], rgb[1], rgb[2], flag1 ? 0.15F : a);
        }

        if (!entity.isSpectator())
            for(RenderLayer<T, M> renderlayer : layers)
                renderlayer.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);

        poseStack.popPose();
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        renderNameTags(entity, poseStack, buffer, packedLight, partialTicks);
        MinecraftForge.EVENT_BUS.post(new RenderLivingEvent.Post<>(entity, this, partialTicks, poseStack, buffer, packedLight));

        Entity leashHolder = entity.getLeashHolder();
        if (leashHolder != null)
            renderLeash(entity, partialTicks, poseStack, buffer, leashHolder);
    }

    public void renderNameTags(T entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight, float partialTicks) {
        var renderNameTagEvent = new RenderNameTagEvent(entity, entity.getDisplayName(), this, poseStack, buffer, packedLight, partialTicks);
        MinecraftForge.EVENT_BUS.post(renderNameTagEvent);
        if (renderNameTagEvent.getResult() != Event.Result.DENY && (renderNameTagEvent.getResult() == Event.Result.ALLOW || shouldShowName(entity)))
            renderNameTag(entity, renderNameTagEvent.getContent(), poseStack, buffer, packedLight);

    }

    public float[] getColors(T entity) { return new float[]{1, 1, 1}; }
    public float getAlpha(T entity, float partialTick) { return 1; }
}
