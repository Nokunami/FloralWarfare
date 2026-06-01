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
import nokunami.floral_warfare.client.model.plants.basic.CabbagePultModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;

public class BabyCabbagePultModel<T extends CabbagePult> extends CabbagePultModel<T> {

	public BabyCabbagePultModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.CABBAGE_PULT_BABY));
	}

	public BabyCabbagePultModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.getChild("bone");

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 20).addBox(-2, -1, -2, 4, 1, 4), PartPose.ZERO);
		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -6, -3, 6, 6, 6), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 32).addBox(-3, -6, -3, 6, 6, 6), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -4, -3));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(-0.25F, -1, -0.25F, 2, 1, 0), PartPose.offset(1, 1, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-1.75F, -1, -0.25F, 2, 1, 0), PartPose.offset(-1, 1, 0));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 12).addBox(-0.5F, -4.383F, -0.5F, 1, 6, 1), PartPose.offsetAndRotation(0, -5.5F, 0, -0.8727F, 0, 0));
		pultArm.addOrReplaceChild("armLeaf", CubeListBuilder.create().texOffs(4, 14).addBox(0, -2.5F, -2, 0, 3, 2), PartPose.offsetAndRotation(0, -2.5F, -0.5F, 1.5708F, -0.6109F, -0.2618F));
		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create().texOffs(4, 12).addBox(-0.5F, -3, -0.51F, 1, 3, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -4.375F, 0.01F, -1.1781F, 0, 0));
		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(8, 12).addBox(-3, -5.5F, -0.75F, 6, 6, 2), PartPose.offsetAndRotation(0, -2.875F, -0.26F, 0.5672F, 0, 0));
		hand.addOrReplaceChild("projectile", CubeListBuilder.create().texOffs(0, 27).addBox(-3, -4.5F, -3, 6, 6, 6, new CubeDeformation(-1)), PartPose.offsetAndRotation(0, -2.5F, -0.75F, 1.3963F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(43, 0).addBox(-4.5F, 0, -4, 8, 0, 5), PartPose.offsetAndRotation(0, -0.5F, -2, -0.2182F, 0.0873F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(43, 5).addBox(-4.5F, 0, -4, 8, 0, 5), PartPose.offsetAndRotation(-2, -0.5F, 0, -0.2182F, 1.6581F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(43, 10).addBox(-4.5F, 0, -4, 8, 0, 5), PartPose.offsetAndRotation(2, -0.5F, 0, -0.2182F, -1.4835F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(43, 15).addBox(-4.5F, 0, -4, 8, 0, 5), PartPose.offsetAndRotation(0, -0.5F, 2, -0.2182F, -3.0543F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}