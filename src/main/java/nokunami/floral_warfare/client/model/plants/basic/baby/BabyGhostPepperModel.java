package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;

public class BabyGhostPepperModel<T extends GhostPepper> extends GhostPepperModel<T> {

	public BabyGhostPepperModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.GHOST_PEPPER_BABY));
	}

	public BabyGhostPepperModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -7, -3, 6, 7, 6), PartPose.offset(0, -5, 0));
		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(32, 0).addBox(-3, -7, -3, 6, 7, 6, new CubeDeformation(0.125F)), PartPose.ZERO);

		PartDefinition stemBaseLeave = head.addOrReplaceChild("stemBaseLeave", CubeListBuilder.create().texOffs(56, 33).addBox(-1, -2, -1, 2, 2, 2), PartPose.offset(0, -7, 0));
		stemBaseLeave.addOrReplaceChild("stem", CubeListBuilder.create()
				.texOffs(60, 37).addBox(-0.5F, -4, -0.5F, 1, 4, 1)
				.texOffs(56, 37).addBox(-1.5F, -4, -0.5F, 1, 1, 1), PartPose.ZERO);

		PartDefinition stemLeaves = stemBaseLeave.addOrReplaceChild("stemLeaves", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));

		PartDefinition stemLeaf1 = stemLeaves.addOrReplaceChild("stemLeaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, -0.7854F, 0));
		stemLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 21).addBox(0.25F, 0, -2.25F, 2, 1, 2), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf2 = stemLeaves.addOrReplaceChild("stemLeaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, 0.7854F, 0));
		stemLeaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(56, 24).addBox(0.25F, 0, -2.25F, 2, 1, 2), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf3 = stemLeaves.addOrReplaceChild("stemLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, -2.3562F, 0));
		stemLeaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(56, 27).addBox(0.25F, 0, -2.25F, 2, 1, 2), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf4 = stemLeaves.addOrReplaceChild("stemLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, 2.3562F, 0));
		stemLeaf4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(56, 30).addBox(0.25F, 0, -2.25F, 2, 1, 2), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));

		head.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 21).addBox(-3, -8, -3, 6, 8, 6, new CubeDeformation(0.3F)), PartPose.offset(0, 1, 0));

		PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 13).addBox(-2, 0, -2, 4, 3, 4), PartPose.offsetAndRotation(0, -6, 0, 0.2618F, 0, 0));
		tail.addOrReplaceChild("tailOutline", CubeListBuilder.create().texOffs(32, 13).addBox(-2, 0, -2, 4, 3, 4, new CubeDeformation(0.125F)), PartPose.ZERO);

		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(16, 13).addBox(-1, -1, -1, 2, 4, 2), PartPose.offsetAndRotation(0, 3, 0, 0.5672F, 0, 0));
		tailSeg.addOrReplaceChild("tailSegOutline", CubeListBuilder.create().texOffs(48, 13).addBox(-1, -1, -1, 2, 4, 2, new CubeDeformation(0.125F)), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}