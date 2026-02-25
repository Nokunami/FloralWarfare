package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.common.entity.plants.basic.winter.WinterMelon;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class WinterMelonModel<T extends WinterMelon> extends MelonPultModel<T> {

	public WinterMelonModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(ModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1.5F, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -8, -4, 12, 8, 8, noDeform), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -4.25F, -4));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, 0, 2, 1, 0, noDeform), PartPose.offset(2.75F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-2, -1, 0, 2, 1, 0, noDeform), PartPose.offset(-2.75F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -3, -4, 4, 3, 4, noDeform), PartPose.offsetAndRotation(0, -8, 1.5F, -1.1781F, 0, 0));
		PartDefinition pultArmSeg = pultArm.addOrReplaceChild("pultArmSeg", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -3.999F, -1.5F, 3, 4, 3, noDeform), PartPose.offset(0, -3, -2));
		PartDefinition hand = pultArmSeg.addOrReplaceChild("hand", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-5, -2, 0, 10, 8, 10, noDeform)
				.texOffs(22, 44).addBox(-5, 2, 0, 10, 0, 10, noDeform), PartPose.offsetAndRotation(0, -4, 1.5F, 1.0472F, 0, 0));
		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 1, -0.3491F, 0, 0));
		projectile.addOrReplaceChild("melon", CubeListBuilder.create().texOffs(0, 44).addBox(-4, -6, -4, 8, 12, 8, noDeform), PartPose.offset(0, -6, 4));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(40, 0).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, -1.0472F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(40, 9).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, 1.0472F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(40, 18).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, -2.0944F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(40, 27).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, 2.0944F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}