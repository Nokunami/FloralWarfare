package nokunami.floral_warfare.client.render.blockEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import nokunami.floral_warfare.client.model.blocks.ZenBeaconModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.id;

public class ZenBeaconRenderer<T extends ZenBeaconBlockEntity> implements BlockEntityRenderer<T> {
    private BlockEntityRendererProvider.Context context;
    private final ZenBeaconModel<T> model;

    public ZenBeaconRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
        model = new ZenBeaconModel<>(context.bakeLayer(FWModelLayers.ZEN_BEACON));
    }

    @Override
    public void render(@NotNull T blockEntity, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        VertexConsumer vertexconsumer = buffer.getBuffer(model.renderType(id("textures/block/zen_beacon.png")));
        poseStack.mulPose(Axis.XP.rotationDegrees(90));
        poseStack.mulPose(Axis.YP.rotationDegrees(90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90));
        poseStack.translate(0.5, -1.5, 0.5);
        model.setupAnim(blockEntity, blockEntity.getClientTicks() + partialTick, partialTick);
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, packedOverlay, 1, 1, 1, 1);
        poseStack.popPose();
    }
}
