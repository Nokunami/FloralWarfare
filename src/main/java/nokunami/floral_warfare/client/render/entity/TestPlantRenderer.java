package nokunami.floral_warfare.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;

public class TestPlantRenderer<T extends Mob, M extends EntityModel<T>> extends MobRenderer<T, M> {

    public TestPlantRenderer(EntityRendererProvider.Context pContext, M pModel, float pShadowRadius) {
        super(pContext, pModel, pShadowRadius);
    }

    @Override
    public void render(T pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
        Entity entity = pEntity.getLeashHolder();
//        if (entity != null) {
//            this.renderLeash(pEntity, pPartialTicks, pPoseStack, pBuffer, entity);
//        }
    }

//    private <E extends Entity> void renderLeash(T pEntityLiving, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, E pLeashHolder) {
//        pPoseStack.pushPose();
//        Vec3 vec3 = pLeashHolder.getRopeHoldPosition(pPartialTicks);
//        double d0 = (double)(Mth.lerp(pPartialTicks, pEntityLiving.yBodyRotO, pEntityLiving.yBodyRot) * ((float)Math.PI / 180F)) + (Math.PI / 2D);
//        Vec3 vec31 = pEntityLiving.getLeashOffset(pPartialTicks);
//        double d1 = Math.cos(d0) * vec31.z + Math.sin(d0) * vec31.x;
//        double d2 = Math.sin(d0) * vec31.z - Math.cos(d0) * vec31.x;
//        double d3 = Mth.lerp((double)pPartialTicks, pEntityLiving.xo, pEntityLiving.getX()) + d1;
//        double d4 = Mth.lerp((double)pPartialTicks, pEntityLiving.yo, pEntityLiving.getY()) + vec31.y;
//        double d5 = Mth.lerp((double)pPartialTicks, pEntityLiving.zo, pEntityLiving.getZ()) + d2;
//        pPoseStack.translate(d1, vec31.y, d2);
//        float f = (float)(vec3.x - d3);
//        float f1 = (float)(vec3.y - d4);
//        float f2 = (float)(vec3.z - d5);
//        float f3 = 0.025F;
//        VertexConsumer vertexconsumer = pBuffer.getBuffer(RenderType.leash());
//        Matrix4f matrix4f = pPoseStack.last().pose();
//        float f4 = Mth.invSqrt(f * f + f2 * f2) * 0.025F / 2.0F;
//        float f5 = f2 * f4;
//        float f6 = f * f4;
//        BlockPos blockpos = BlockPos.containing(pEntityLiving.getEyePosition(pPartialTicks));
//        BlockPos blockpos1 = BlockPos.containing(pLeashHolder.getEyePosition(pPartialTicks));
//        int i = this.getBlockLightLevel(pEntityLiving, blockpos);
//        int j = this.entityRenderDispatcher.getRenderer(pLeashHolder).getBlockLightLevel(pLeashHolder, blockpos1);
//        int k = pEntityLiving.level().getBrightness(LightLayer.SKY, blockpos);
//        int l = pEntityLiving.level().getBrightness(LightLayer.SKY, blockpos1);
//
//        for(int i1 = 0; i1 <= 24; ++i1) {
//            addVertexPair(vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.025F, f5, f6, i1, false);
//        }
//
//        for(int j1 = 24; j1 >= 0; --j1) {
//            addVertexPair(vertexconsumer, matrix4f, f, f1, f2, i, j, k, l, 0.025F, 0.0F, f5, f6, j1, true);
//        }
//
//        pPoseStack.popPose();
//    }

    @Override
    public ResourceLocation getTextureLocation(T pEntity) {
        return null;
    }
}