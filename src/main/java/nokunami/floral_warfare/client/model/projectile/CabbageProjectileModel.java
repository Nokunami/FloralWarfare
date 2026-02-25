package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class CabbageProjectileModel<T extends CabbageProjectile> extends EntityModel<T> {
    private final ModelPart bone;

	public CabbageProjectileModel(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("bone", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-3, -6, -3, 6, 6, 6, new CubeDeformation(-0.5F))
                .texOffs(0, 0).addBox(-3, -6, -3, 6, 6, 6, noDeform),
                PartPose.offset(0, 3, 0));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}