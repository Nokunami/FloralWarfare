package nokunami.floral_warfare.client.render.blockEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import org.jetbrains.annotations.NotNull;

public class ZenBeaconRenderer implements BlockEntityRenderer<ZenBeaconBlockEntity> {

    @Override
    public void render(@NotNull ZenBeaconBlockEntity blockEntity, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, int packedOverlay) {
    }
}
