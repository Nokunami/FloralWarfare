package nokunami.floral_warfare.client.render.plants.basic;

//@OnlyIn(Dist.CLIENT)
//public class CoffeeBeanRenderer<T extends CoffeeBean> extends PlantRenderer<T, CoffeeBeanModel<T>> {
//
//    public CoffeeBeanRenderer(EntityRendererProvider.Context context) {
//        super(context, new CoffeeBeanModel<>(context.bakeLayer(FWModelLayers.COFFEE_BEAN)), 0.45F);
//    }
//
//    @Override
//    public void render(@NotNull T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
//        poseStack.pushPose();
//        VertexConsumer decal = buffer.getBuffer(RenderType.entityDecal(FWTextureUtils.COFFEE_BEAN));
//        VertexConsumer render = buffer.getBuffer(RenderType.entityCutoutNoCull(FWTextureUtils.COFFEE_BEAN));
//        this.model.renderToBuffer(poseStack, entity.briefExistence < 40 ? decal : render, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
//        poseStack.popPose();
//    }
//
//    @Override
//    public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
//        int i = !entity.isPlantAlive() || entity.isPlantSleeping() || entity.blink ? 1 : 0;
//        return FWTextureUtils.CATTAIL[i];
//    }
//}
