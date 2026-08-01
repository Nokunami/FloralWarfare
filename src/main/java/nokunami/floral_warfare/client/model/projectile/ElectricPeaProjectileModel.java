package nokunami.floral_warfare.client.model.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.RandomSource;
import nokunami.floral_warfare.common.entity.projectile.straight.ElectricPeaProjectile;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ElectricPeaProjectileModel<T extends ElectricPeaProjectile> extends EntityModel<T> {
    private final ModelPart bone;
    private final ModelPart outline;

    public ElectricPeaProjectileModel(ModelPart root) {
        bone = root.getChild("bone");
        outline = root.getChild("outline");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

//        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create()
//                .texOffs(0, 0).addBox(-2, -4, -2, 4, 4, 4)
//                .texOffs(16, 0).addBox(-2, -4, -2, 4, 4, 4, new CubeDeformation(0.25F)),
//                PartPose.offset(0, 2, 0));
        partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -2, -2, 4, 4, 4), PartPose.ZERO);
        partdefinition.addOrReplaceChild("outline", CubeListBuilder.create().texOffs(0, 8).addBox(-2, -2, -2, 4, 4, 4, new CubeDeformation(0.25F)), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float scale = 0.6F;
        int random = (int) ((entity.getId() * ageInTicks));
        RandomSource randomSource = RandomSource.create(random);
        if (entity.tickCount % 2 == 0) {
            outline.loadPose(outline.getInitialPose());
            outline.xScale += randomSource.nextFloat() * scale;
            outline.yScale += randomSource.nextFloat() * scale;
            outline.zScale += randomSource.nextFloat() * scale;
        }
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void renderCore(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedOverlay, float alpha) {
        bone.render(poseStack, vertexConsumer, FULL_BRIGHT, packedOverlay, 1, 1, 1, alpha);
    }
    public void renderOutline(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedOverlay, float alpha) {
        outline.render(poseStack, vertexConsumer, FULL_BRIGHT, packedOverlay, 1, 1, 1, alpha);
    }
}
