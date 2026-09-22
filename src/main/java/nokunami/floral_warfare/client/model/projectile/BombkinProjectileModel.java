package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.common.entity.projectile.BombkinProjectile;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

public class BombkinProjectileModel<T extends BombkinProjectile> extends EntityModel<T> {
	private final ModelPart bone;
	private final ModelPart light;

	public BombkinProjectileModel(ModelPart root) {
		bone = root.getChild("bone");
		light = bone.getChild("light");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -3, -4.5F, 9, 6, 9)
				.texOffs(0, 15).addBox(-1.5F, -7, 0, 3, 4, 0), PartPose.ZERO);

		bone.addOrReplaceChild("light", CubeListBuilder.create().texOffs(0, 19).addBox(-5.5F, -0.5F, 0, 11, 7, 0), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	public void animateFlash(PoseStack poseStack, Quaternionf quaternionf, float partialTick, float yBodyRotO, float yBodyRot) {
		poseStack.pushPose();
		float bodyRot = Mth.rotLerp(partialTick, yBodyRotO, yBodyRot);
		light.yRot = -bodyRot * Mth.DEG_TO_RAD;
		poseStack.mulPose(quaternionf);
		poseStack.popPose();
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}