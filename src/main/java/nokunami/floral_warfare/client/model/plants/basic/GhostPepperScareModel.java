package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;

public class GhostPepperScareModel<T extends GhostPepper> extends GhostPepperModel<T> {
	private final ModelPart eyes;
	private final ModelPart leftEye;
	private final ModelPart rightEye;

	public GhostPepperScareModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.GHOST_PEPPER_SCARE));
	}

	public GhostPepperScareModel(ModelPart root) {
		super(root);
		eyes = head.getChild("eyes");
		leftEye = eyes.getChild("leftEye");
		rightEye = eyes.getChild("rightEye");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -7, 0));

		PartDefinition stemBaseLeave = headBase.addOrReplaceChild("stemBaseLeave", CubeListBuilder.create().texOffs(52, 59).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, -10.75F, 0));

		PartDefinition stem = stemBaseLeave.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(60, 53).addBox(-0.5F, -5, -0.5F, 1, 5, 1), PartPose.offset(0, -0.25F, 0));
		stem.addOrReplaceChild("stemTip", CubeListBuilder.create().texOffs(58, 51).addBox(-2, -0.5F, -0.5F, 2, 1, 1), PartPose.offset(-0.5F, -4.5F, 0));

		PartDefinition stemLeaves = stemBaseLeave.addOrReplaceChild("stemLeaves", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));

		PartDefinition stemLeaf1 = stemLeaves.addOrReplaceChild("stemLeaf1", CubeListBuilder.create().texOffs(0, 51).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(1.5F, -1, -1.5F, -0.2182F, -0.7854F, 0));
		stemLeaf1.addOrReplaceChild("stemLeaf11", CubeListBuilder.create().texOffs(5, 55).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf2 = stemLeaves.addOrReplaceChild("stemLeaf2", CubeListBuilder.create().texOffs(14, 51).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(-1.5F, -1, -1.5F, -0.2182F, 0.7854F, 0));
		stemLeaf2.addOrReplaceChild("stemLeaf21", CubeListBuilder.create().texOffs(19, 55).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf3 = stemLeaves.addOrReplaceChild("stemLeaf3", CubeListBuilder.create().texOffs(28, 51).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(1.5F, -1, 1.5F, -0.2182F, -2.3562F, 0));
		stemLeaf3.addOrReplaceChild("stemLeaf31", CubeListBuilder.create().texOffs(33, 55).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf4 = stemLeaves.addOrReplaceChild("stemLeaf4", CubeListBuilder.create().texOffs(42, 51).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(-1.5F, -1, 1.5F, -0.2182F, 2.3562F, 0));
		stemLeaf4.addOrReplaceChild("stemLeaf41", CubeListBuilder.create().texOffs(47, 55).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));

//		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -11, -4, 8, 11, 8), PartPose.ZERO);
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
		head.addOrReplaceChild("headPart", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -11, -4, 8, 11, 8), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create(), PartPose.ZERO);
		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(32, 0).addBox(-4, -11, -4, 8, 11, 8, new CubeDeformation(0.125F)), PartPose.ZERO);

		PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(0, -8.5F, -4));
		eyes.addOrReplaceChild("leftEye", CubeListBuilder.create().texOffs(32, 28).addBox(-1, -1.5F, -1, 3, 3, 3, new CubeDeformation(-0.25F)), PartPose.offset(-4, 0, 0));
		eyes.addOrReplaceChild("rightEye", CubeListBuilder.create().texOffs(44, 28).addBox(-2, -1.5F, -1, 3, 3, 3, new CubeDeformation(-0.25F)), PartPose.offset(4, 0, 0));

//		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 28).addBox(-4, -12, -4, 8, 15, 8, new CubeDeformation(0.25F)), PartPose.offset(0, 1, 0));
		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
		cloth.addOrReplaceChild("clothPart", CubeListBuilder.create().texOffs(0, 28).addBox(-4, -12, -4, 8, 15, 8, new CubeDeformation(0.25F)), PartPose.ZERO);
		cloth.addOrReplaceChild("clothBlink", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 19).addBox(-2.5F, -1, -2.5F, 5, 4, 5), PartPose.offsetAndRotation(0, -7, 0, 0.2618F, 0, 0));
		tail.addOrReplaceChild("tailOutline", CubeListBuilder.create().texOffs(32, 19).addBox(-2.5F, -1, -2.5F, 5, 4, 5, new CubeDeformation(0.125F)), PartPose.ZERO);
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(20, 19).addBox(-1.5F, -1, -1.5F, 3, 4, 3), PartPose.offsetAndRotation(0, 3, 0, 0.6981F, 0, 0));
		tailSeg.addOrReplaceChild("tailSegOutline", CubeListBuilder.create().texOffs(52, 19).addBox(-1.5F, 0, -1.5F, 3, 4, 3, new CubeDeformation(0.125F)), PartPose.offset(0, -1, 0));
		PartDefinition tailSegTip = tailSeg.addOrReplaceChild("tailSegTip", CubeListBuilder.create().texOffs(15, 19).addBox(-0.5F, 0, -0.5F, 1, 3, 1), PartPose.offsetAndRotation(0, 3, 0, 0.9599F, 0, 0));
		tailSegTip.addOrReplaceChild("tailSegTipOutline", CubeListBuilder.create().texOffs(47, 19).addBox(-0.5F, 0, -0.5F, 1, 3, 1, new CubeDeformation(0.125F)), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}