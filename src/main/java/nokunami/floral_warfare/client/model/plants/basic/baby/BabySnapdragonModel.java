package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SnapdragonModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;

public class BabySnapdragonModel<T extends Snapdragon> extends SnapdragonModel<T> {

	public BabySnapdragonModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SNAPDRAGON_BABY));
	}

	public BabySnapdragonModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(116, 18).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, 0, 0));

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(120, 23).addBox(-0.5F, -6.75F, -0.5F, 1, 8, 1), PartPose.offsetAndRotation(0, -2, 0, -0.6981F, 0, 0));

		PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(124, 23).addBox(-0.5F, -3.99F, -1, 1, 4, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -6.75F, 0.5F, 1.2217F, 0, 0));

		PartDefinition neckBase = stem2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(112, 32).addBox(-2, -6, -2, 4, 8, 4), PartPose.offset(0, -4, -0.5F));
		neckBase.addOrReplaceChild("backHorn_r1", CubeListBuilder.create().texOffs(102, 32).addBox(-1, 0, 0, 2, 2, 3), PartPose.offsetAndRotation(0, -3, 2, -0.3927F, 0, 0));

		PartDefinition leaves = neckBase.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.offset(0, 0, 0));
		leaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(112, 44).addBox(-2, -1, -2, 2, 5, 2), PartPose.offsetAndRotation(2, 2, 2, 0.1309F, 0, -0.2182F));
		leaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(120, 44).addBox(0, -1, -2, 2, 5, 2), PartPose.offsetAndRotation(-2, 2, 2, 0.1309F, 0, 0.2182F));
		leaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(112, 51).addBox(-1, -1, -1, 2, 5, 2), PartPose.offsetAndRotation(1, 2, -1, -0.1745F, 0, -0.3491F));
		leaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create().texOffs(120, 51).addBox(-1, -1, -1, 2, 5, 2), PartPose.offsetAndRotation(-1, 2, -1, -0.1745F, 0, 0.3491F));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -10, 8, 9, 10)
				.texOffs(-10, 23).addBox(-4, 2, -10, 8, 0, 10), PartPose.offsetAndRotation(0, -2, 1, -0.48F, 0, 0));

		head.addOrReplaceChild("rightHorn_r1", CubeListBuilder.create().texOffs(28, 0).addBox(-0.975F, -3, 0, 2, 3, 2)
				.texOffs(36, 0).addBox(4.975F, -3, 0, 2, 3, 2), PartPose.offsetAndRotation(-3, -5, -2.25F, -0.48F, 0, 0));

		PartDefinition jawWebs = head.addOrReplaceChild("jawWebs", CubeListBuilder.create(), PartPose.offset(0, 3, 2));
		jawWebs.addOrReplaceChild("leftJawWebs", CubeListBuilder.create().texOffs(58, -6).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(4, -2, -3, 0, 0.3491F, 0));
		jawWebs.addOrReplaceChild("rightJawWebs", CubeListBuilder.create().texOffs(58, 2).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(-4, -2, -3, 0, -0.3491F, 0));

		head.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(0, 20).addBox(-4, -6, -12, 8, 2, 1), PartPose.offset(0, 3, 1));

		head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(44, 0).addBox(-1, -3, -2, 2, 3, 2)
				.texOffs(42, 6).addBox(-1, -1, -2, 2, 0, 2)
				.texOffs(44, 8).addBox(-1, -4, -5, 2, 4, 3)
				.texOffs(54, 8).addBox(-0.5F, -6, -4, 1, 2, 1), PartPose.offset(0, 3, -10));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 33).addBox(-4, -2.01F, -9.01F, 8, 5, 10, new CubeDeformation(0.01F))
				.texOffs(-10, 48).addBox(-4, -0.01F, -9.01F, 8, 0, 10), PartPose.offset(0, 2, -1));
		jaw.addOrReplaceChild("jawSeg", CubeListBuilder.create().texOffs(36, 33).addBox(-2, 0, -4, 4, 2, 4)
				.texOffs(36, 39).addBox(-1, -2, -4, 2, 2, 4, new CubeDeformation(0.01F)), PartPose.offset(0, 0, -9));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, -1.0472F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 6).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, 1.0472F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 12).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, 3.1416F, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
}