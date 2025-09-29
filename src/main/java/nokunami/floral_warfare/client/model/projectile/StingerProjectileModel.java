package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;

public class StingerProjectileModel<T extends StingerProjectile> extends EntityModel<T> {
	private final ModelPart bone;

	public StingerProjectileModel(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(8, 28).addBox(-1.0F, 9.0F, -6.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.035F))
		.texOffs(10, 29).addBox(-0.5F, 7.09F, -5.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.035F)), PartPose.offset(0.0F, 14.0F, 5.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(StingerProjectile entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}