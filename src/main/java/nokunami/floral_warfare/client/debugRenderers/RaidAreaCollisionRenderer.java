package nokunami.floral_warfare.client.debugRenderers;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class RaidAreaCollisionRenderer implements DebugRenderer.SimpleDebugRenderer {
    private final Minecraft minecraft;
    private double lastUpdateTime = Double.MIN_VALUE;
    private List<VoxelShape> shapes = Collections.emptyList();

    public RaidAreaCollisionRenderer(Minecraft mc) { minecraft = mc; }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, double camX, double camY, double camZ) {
        double d0 = (double) Util.getNanos();
        if (d0 - this.lastUpdateTime > 1.0E8D) {
            this.lastUpdateTime = d0;
//            Entity entity = this.minecraft.gameRenderer.getMainCamera().getEntity();
//            this.shapes = ImmutableList.copyOf(entity.level().getCollisions(entity, entity.getBoundingBox().inflate(6.0D)));
        }

        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.lines());

        for(VoxelShape voxelshape : this.shapes) {
            LevelRenderer.renderVoxelShape(poseStack, vertexconsumer, voxelshape, -camX, -camY, -camZ, 1, 1, 1, 1, true);
        }
    }
}
