package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.entity.BabyGhostPepperAnimation;
import nokunami.floral_warfare.client.animations.entity.GhostPepperAnimation;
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

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -5, 0));

		PartDefinition stemBaseLeave = headBase.addOrReplaceChild("stemBaseLeave", CubeListBuilder.create().texOffs(52, 59).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, -5.75F, 0));

		PartDefinition stem = stemBaseLeave.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(60, 54).addBox(-0.5F, -4, -0.5F, 1, 4, 1), PartPose.offset(0, -0.25F, 0));
		stem.addOrReplaceChild("stemTip", CubeListBuilder.create().texOffs(58, 52).addBox(-2, -0.5F, -0.5F, 2, 1, 1), PartPose.offset(-0.5F, -3.5F, 0));

		PartDefinition stemLeaves = stemBaseLeave.addOrReplaceChild("stemLeaves", CubeListBuilder.create(), PartPose.ZERO);
		
		PartDefinition stemLeaf1 = stemLeaves.addOrReplaceChild("stemLeaf1", CubeListBuilder.create().texOffs(12, 59).addBox(-1.5F, -1, -1.5F, 3, 1, 2), PartPose.offsetAndRotation(1.5F, -0.5F, -1.5F, -0.1745F, -0.7854F, 0));
		stemLeaf1.addOrReplaceChild("stemLeaf11", CubeListBuilder.create().texOffs(14, 62).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -1.5F, 0.3927F, 0, 0));
		PartDefinition stemLeaf2 = stemLeaves.addOrReplaceChild("stemLeaf2", CubeListBuilder.create().texOffs(22, 59).addBox(-1.5F, -1, -1.5F, 3, 1, 2), PartPose.offsetAndRotation(-1.5F, -0.5F, -1.5F, -0.1745F, 0.7854F, 0));
		stemLeaf2.addOrReplaceChild("stemLeaf21", CubeListBuilder.create().texOffs(24, 62).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -1.5F, 0.3927F, 0, 0));
		PartDefinition stemLeaf3 = stemLeaves.addOrReplaceChild("stemLeaf3", CubeListBuilder.create().texOffs(32, 59).addBox(-1.5F, -1, -1.5F, 3, 1, 2), PartPose.offsetAndRotation(1.5F, -0.5F, 1.5F, -0.1745F, -2.3562F, 0));
		stemLeaf3.addOrReplaceChild("stemLeaf31", CubeListBuilder.create().texOffs(34, 62).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -1.5F, 0.3927F, 0, 0));
		PartDefinition stemLeaf4 = stemLeaves.addOrReplaceChild("stemLeaf4", CubeListBuilder.create().texOffs(42, 59).addBox(-1.5F, -1, -1.5F, 3, 1, 2), PartPose.offsetAndRotation(-1.5F, -0.5F, 1.5F, -0.1745F, 2.3562F, 0));
		stemLeaf4.addOrReplaceChild("stemLeaf41", CubeListBuilder.create().texOffs(44, 62).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -1.5F, 0.3927F, 0, 0));

//		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -6, -2.5F, 5, 6, 5), PartPose.ZERO);
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
		head.addOrReplaceChild("headPart", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -6, -2.5F, 5, 6, 5), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 11).addBox(-2.5F, -6, -2.5F, 5, 6, 5), PartPose.ZERO);
		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(20, 0).addBox(-2.5F, -6, -2.5F, 5, 6, 5, new CubeDeformation(0.125F)), PartPose.ZERO);

//		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 25).addBox(-2.5F, -8, -2.5F, 5, 8, 5, new CubeDeformation(0.3F)), PartPose.offset(0, 2, 0));
		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create(), PartPose.offset(0, 2, 0));
		cloth.addOrReplaceChild("clothPart", CubeListBuilder.create().texOffs(0, 25).addBox(-2.5F, -8, -2.5F, 5, 8, 5, new CubeDeformation(0.3F)), PartPose.ZERO);
		cloth.addOrReplaceChild("clothBlink", CubeListBuilder.create().texOffs(20, 25).addBox(-2.5F, -8, -2.5F, 5, 8, 5, new CubeDeformation(0.3F)), PartPose.ZERO);

		PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 11).addBox(-1.5F, -1, -1.5F, 3, 4, 3), PartPose.offsetAndRotation(0, -5, 0, 0.2618F, 0, 0));
		tail.addOrReplaceChild("tailOutline", CubeListBuilder.create().texOffs(20, 18).addBox(-1.5F, 0, -1.5F, 3, 4, 3, new CubeDeformation(0.125F)), PartPose.offset(0, -1, 0));
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(32, 11).addBox(-0.5F, -1, -0.5F, 1, 3, 1), PartPose.offsetAndRotation(0, 3, 0, 0.8727F, 0, 0));
		tailSeg.addOrReplaceChild("tailSegOutline", CubeListBuilder.create().texOffs(32, 18).addBox(-0.5F, 0, -0.5F, 1, 3, 1, new CubeDeformation(0.125F)), PartPose.offset(0, -1, 0));
		PartDefinition tailSegTip = tailSeg.addOrReplaceChild("tailSegTip", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		tailSegTip.addOrReplaceChild("tailSegTipOutline", CubeListBuilder.create(), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.spawnAnim, BabyGhostPepperAnimation.spawn, ageInTicks);
		animate(entity.actionAnim, GhostPepperAnimation.initateSpook, ageInTicks);
		animate(entity.spookIdleAnim, GhostPepperAnimation.spookIdle, ageInTicks);
		animate(entity.stopSpookAnim, GhostPepperAnimation.stopSpook, ageInTicks);
		animate(entity.sitAnim, GhostPepperAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, GhostPepperAnimation.unsit, ageInTicks);

	}
}