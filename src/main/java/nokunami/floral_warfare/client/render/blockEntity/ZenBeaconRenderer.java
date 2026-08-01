package nokunami.floral_warfare.client.render.blockEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.client.model.blocks.ZenBeaconModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.block.ZenBeaconBlock;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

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
        VertexConsumer vertexconsumer = buffer.getBuffer(model.renderType(FloralWarfare.fwId("textures/block/zen_beacon.png")));
        poseStack.mulPose(Axis.XP.rotationDegrees(90));
        poseStack.mulPose(Axis.YP.rotationDegrees(90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90));
        poseStack.translate(0.5, -1.5, 0.5);
        model.setupAnim(blockEntity, blockEntity.getClientTicks() + partialTick, partialTick);

        float i = 1 - (((float) blockEntity.getBeaconHurtTick() / 10) * 0.6F);
        i = MathFunc.Easing.easeInOutQuad.apply(i);
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, i, i, 1);
        poseStack.popPose();
    }

    public int getHurtOverlay(T blockEntity, float whiteOverlayProgress) {
//        return OverlayTexture.pack(OverlayTexture.u(whiteOverlayProgress), OverlayTexture.v(blockEntity.getBeaconHurtTick() > 0));
        int i = (int) (((float) blockEntity.getBeaconHurtTick() / 10) * 7);
        return OverlayTexture.pack(OverlayTexture.u(whiteOverlayProgress), 10 - i);
    }

    protected float getWhiteOverlayProgress(T blockEntity, float partialTicks) {
        return 0.0F;
    }

    @Override
    public boolean shouldRender(T blockEntity, Vec3 cameraPos) {
//        return Vec3.atCenterOf(blockEntity.getBlockPos()).add(0, 0.5, 0).closerThan(cameraPos, getViewDistance());
        return blockEntity.getBlockState().getValue(ZenBeaconBlock.HALF) == DoubleBlockHalf.LOWER;
    }
}