package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.entity.BabyChomperAnimation;
import nokunami.floral_warfare.client.animations.entity.ChomperAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ChomperModel;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;

public class BabyChomperModel<T extends Chomper> extends ChomperModel<T> {

	public BabyChomperModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.CHOMPER_BABY));
	}

	public BabyChomperModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 20).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition stemPart = stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(124, 39).addBox(-0.5F, -5.01F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.025F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition stemSeg1 = stem.addOrReplaceChild("stemSeg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -4.75F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition stemSegPart1 = stemSeg1.addOrReplaceChild("stemSegPart1", CubeListBuilder.create().texOffs(124, 33).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.25F, 0.0F));

		PartDefinition stemSeg2 = stemSeg1.addOrReplaceChild("stemSeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -4.75F, 0.0F, 1.7453F, 0.0F, 0.0F));

		PartDefinition stemSegPart2 = stemSeg2.addOrReplaceChild("stemSegPart2", CubeListBuilder.create().texOffs(124, 26).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.025F)), PartPose.offset(0.0F, 0.25F, 0.0F));

		PartDefinition neckBase = stemSeg2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(110, 47).addBox(-3.0F, -2.5F, -2.5F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.75F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition neckLeaves = neckBase.addOrReplaceChild("neckLeaves", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition neckLeaf1 = neckLeaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(117, 56).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.5236F, 0.0F, 0.0F));

		PartDefinition neckLeaf2 = neckLeaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(117, 61).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5F, 0.0F, 0.5236F, 0.0F, 1.5708F));

		PartDefinition neckLeaf3 = neckLeaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(117, 66).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0.5236F, 0.0F, -1.5708F));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(36, 10).addBox(0.0F, -8.0F, -8.0F, 0.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-5.0F, -4.0F, -8.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 24).addBox(-6.0F, -1.0F, -9.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(-5.0F, 0.0F, -8.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(-0.001F)), PartPose.offset(0.0F, 0.5F, -2.25F));

		PartDefinition tongue = neckBase.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(34, 24).addBox(-1.0F, -1.0F, -5.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -2.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition tongueSeg = tongue.addOrReplaceChild("tongueSeg", CubeListBuilder.create().texOffs(43, 24).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -5.0F));

		PartDefinition jaw = neckBase.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 12).addBox(-5.0F, 0.0F, -8.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(-0.0001F))
		.texOffs(0, 35).addBox(-6.0F, -0.025F, -9.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(-0.025F))
		.texOffs(36, 9).addBox(-5.0F, -0.75F, -8.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.5F, -2.25F, 0.3927F, 0.0F, 0.0F));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(112, 0).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -2.0F, -0.3927F, -0.8727F, 0.0F));

		PartDefinition leaf11 = leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(105, 0).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition leaf12 = leaf11.addOrReplaceChild("leaf12", CubeListBuilder.create().texOffs(111, 3).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(112, 0).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -2.0F, -0.3927F, 0.8727F, 0.0F));

		PartDefinition leaf21 = leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(105, 0).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition leaf22 = leaf21.addOrReplaceChild("leaf22", CubeListBuilder.create().texOffs(111, 3).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(112, 0).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 2.0F, -0.3927F, -2.2689F, 0.0F));

		PartDefinition leaf31 = leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(105, 0).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition leaf32 = leaf31.addOrReplaceChild("leaf32", CubeListBuilder.create().texOffs(111, 3).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(112, 0).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 2.0F, -0.3927F, 2.2689F, 0.0F));

		PartDefinition leaf41 = leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(105, 0).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition leaf42 = leaf41.addOrReplaceChild("leaf42", CubeListBuilder.create().texOffs(111, 3).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.6109F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, ChomperAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, entity.isAttackMode() ? ChomperAnimation.idleAlt : ChomperAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, ChomperAnimation.leafIdle, ageInTicks, i);

		animate(entity.dyingAnim, BabyChomperAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyChomperAnimation.revive, ageInTicks);
		animate(entity.sitAnim, ChomperAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, ChomperAnimation.unSit, ageInTicks);
		animate(entity.pottedAnim, ChomperAnimation.potted, ageInTicks);

		animate(entity.actionAnim, entity.getChompState() > 1 ? ChomperAnimation.chompEat : ChomperAnimation.chompBite, ageInTicks, i);
		animate(entity.jawIdleAnim, entity.isAttackMode() ? ChomperAnimation.jawIdleAlt : ChomperAnimation.jawIdle, ageInTicks, i);
		animate(entity.chewingAnim, BabyChomperAnimation.jawChewing, ageInTicks, i);
		animate(entity.swallowAnim, ChomperAnimation.finishedChewing, ageInTicks, i);
	}
}