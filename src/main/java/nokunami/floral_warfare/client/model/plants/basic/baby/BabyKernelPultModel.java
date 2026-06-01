package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.client.model.plants.basic.KernelPultModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;

public class BabyKernelPultModel<T extends KernelPult> extends KernelPultModel<T> {

	public BabyKernelPultModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.KERNEL_PULT_BABY));
	}

	public BabyKernelPultModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(40, 16).addBox(-3, -1, -3, 6, 1, 6), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -8, -2.5F, 5, 8, 5), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -6, -2.5F));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, -0.25F, 2, 2, 0), PartPose.offset(0.5F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 2).addBox(-2, -1, -0.25F, 2, 2, 0), PartPose.offset(-0.5F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 13).addBox(-0.5F, -4.383F, -0.5F, 1, 6, 1), PartPose.offsetAndRotation(0, -7.5F, 0, -0.8727F, 0, 0));
		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create().texOffs(4, 13).addBox(-0.5F, -3, -0.51F, 1, 3, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -4.375F, 0.01F, -1.1781F, 0, 0));
		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(8, 13).addBox(-3, -6, -0.75F, 6, 6, 2), PartPose.offsetAndRotation(0, -2.625F, -0.01F, 0.5672F, 0, 0));

		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -3.5F, -0.75F, 1.3963F, 0, 0));
		projectile.addOrReplaceChild("kernel", CubeListBuilder.create().texOffs(0, 21).addBox(-0.5F, -0.5F, -1, 1, 1, 1), PartPose.ZERO);
		projectile.addOrReplaceChild("butter", CubeListBuilder.create().texOffs(4, 21).addBox(-3, -6.5F, -1.5F, 6, 8, 3, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0, -0.5F, -0.25F, 0, -0.7854F, 0));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(50, 0).addBox(-2.5F, -2, -2, 5, 2, 2), PartPose.offsetAndRotation(0, -1, -2.5F, 1.0036F, 0, 0));
		leaf1.addOrReplaceChild("leafSeg1", CubeListBuilder.create().texOffs(36, 0).addBox(-2.5F, 0, -3, 5, 0, 3)
				.texOffs(41, 3).addBox(-0.5F, -1, -3, 1, 1, 0), PartPose.offsetAndRotation(0, -2, -2, -1.1781F, 0, 0));

		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(50, 4).addBox(-2.5F, -2, -2, 5, 2, 2), PartPose.offsetAndRotation(2.5F, -1, 0, 1.0036F, -1.5708F, 0));
		leaf2.addOrReplaceChild("leafSeg2", CubeListBuilder.create().texOffs(36, 4).addBox(-2.5F, 0, -3, 5, 0, 3)
				.texOffs(41, 7).addBox(-0.5F, -1, -3, 1, 1, 0), PartPose.offsetAndRotation(0, -2, -2, -1.1781F, 0, 0));

		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(50, 8).addBox(-2.5F, -2, -2, 5, 2, 2), PartPose.offsetAndRotation(-2.5F, -1, 0, 1.0036F, 1.5708F, 0));
		leaf3.addOrReplaceChild("leafSeg3", CubeListBuilder.create().texOffs(36, 8).addBox(-2.5F, 0, -3, 5, 0, 3)
				.texOffs(41, 11).addBox(-0.5F, -1, -3, 1, 1, 0), PartPose.offsetAndRotation(0, -2, -2, -1.1781F, 0, 0));

		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(50, 12).addBox(-2.5F, -2, -2, 5, 2, 2), PartPose.offsetAndRotation(0, -1, 2.5F, 1.0036F, 3.1416F, 0));
		leaf4.addOrReplaceChild("leafSeg4", CubeListBuilder.create().texOffs(36, 12).addBox(-2.5F, 0, -3, 5, 0, 3)
				.texOffs(41, 15).addBox(-0.5F, -1, -3, 1, 1, 0), PartPose.offsetAndRotation(0, -2, -2, -1.1781F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}