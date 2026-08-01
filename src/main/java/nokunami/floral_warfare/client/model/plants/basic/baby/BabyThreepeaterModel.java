package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.BabyThreepeaterAnimation;
import nokunami.floral_warfare.client.animations.entity.ThreepeaterAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ThreepeaterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Threepeater;
import org.jetbrains.annotations.NotNull;

public class BabyThreepeaterModel<T extends Threepeater> extends ThreepeaterModel<T> {

	public BabyThreepeaterModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.THREEPEATER_BABY)); }

	public BabyThreepeaterModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 20).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0.75F, 0.2618F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(18, 5).addBox(-0.5F, -7, -0.5F, 1, 6, 1), PartPose.offset(0, 2, 0));

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(23, 0).addBox(-1.5F, -2, -1.5F, 3, 2, 3, new CubeDeformation(0.0001F)), PartPose.offsetAndRotation(0, -4, 0, -0.2618F, 0, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -3, -2.5F, 4, 4, 5), PartPose.offset(0, -2, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 9).addBox(-2, -3, -2.5F, 4, 4, 5), PartPose.ZERO);

		PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, -2, 2.5F));
		backLeaf.addOrReplaceChild("centerBackLeaf", CubeListBuilder.create().texOffs(22, 5).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.rotation(-0.7418F, 0, 0));

		PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(13, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -2.25F));
		barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

		PartDefinition stem1 = stemBase.addOrReplaceChild("stem1", CubeListBuilder.create(), PartPose.offsetAndRotation(1, -2, 0, 0.1309F, 0, 0.9163F));
		stem1.addOrReplaceChild("stemPart1", CubeListBuilder.create().texOffs(18, 23).addBox(-0.5F, -6.5F, -0.5F, 1, 6, 1), PartPose.offset(0, 2, 0));

		PartDefinition neckBase1 = stem1.addOrReplaceChild("neckBase1", CubeListBuilder.create().texOffs(23, 18).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offsetAndRotation(0, -4, 0, 0, 0, -0.6109F));
		PartDefinition head1 = neckBase1.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 18).addBox(-2, -3, -2.25F, 4, 4, 5), PartPose.offset(0, -2, 0));
		head1.addOrReplaceChild("headBlink1", CubeListBuilder.create().texOffs(0, 27).addBox(-2, -3, -2.25F, 4, 4, 5), PartPose.ZERO);

		PartDefinition backLeaf1 = head1.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0, -2, 2.75F));
		backLeaf1.addOrReplaceChild("backLeaf11", CubeListBuilder.create().texOffs(22, 23).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(1.25F, 0, 0, -0.7418F, 0.3491F, 0.0873F));
		backLeaf1.addOrReplaceChild("backLeaf12", CubeListBuilder.create().texOffs(22, 27).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(-1.25F, 0, 0, -0.7418F, -0.3491F, -0.0873F));

		PartDefinition barrel1 = head1.addOrReplaceChild("barrel1", CubeListBuilder.create().texOffs(13, 18).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -2));
		barrel1.addOrReplaceChild("barrelTrim1", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

		PartDefinition stem2 = stemBase.addOrReplaceChild("stem2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1, -2, 0, 0.1309F, 0, -0.9163F));
		stem2.addOrReplaceChild("stemPart2", CubeListBuilder.create().texOffs(18, 41).addBox(-0.5F, -6.5F, -0.5F, 1, 6, 1), PartPose.offset(0, 2, 0));

		PartDefinition neckBase2 = stem2.addOrReplaceChild("neckBase2", CubeListBuilder.create().texOffs(23, 36).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offsetAndRotation(0, -4, 0, 0, 0, 0.6109F));
		PartDefinition head2 = neckBase2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 36).addBox(-2, -3, -2.25F, 4, 4, 5), PartPose.offset(0, -2, 0));
		head2.addOrReplaceChild("headBlink2", CubeListBuilder.create().texOffs(0, 45).addBox(-2, -3, -2.25F, 4, 4, 5), PartPose.ZERO);

		PartDefinition backLeaf2 = head2.addOrReplaceChild("backLeaf2", CubeListBuilder.create(), PartPose.offset(0, -2.5F, 2.75F));
		backLeaf2.addOrReplaceChild("backLeaf21", CubeListBuilder.create().texOffs(22, 41).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(1.25F, 0, 0, -0.7418F, 0.3491F, 0.0873F));
		backLeaf2.addOrReplaceChild("backLeaf22", CubeListBuilder.create().texOffs(22, 45).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(-1.25F, 0, 0, -0.7418F, -0.3491F, -0.0873F));
		backLeaf2.addOrReplaceChild("backLeaf23", CubeListBuilder.create().texOffs(22, 49).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(0, 2, 0, -1.2217F, 0, 0));

		PartDefinition barrel2 = head2.addOrReplaceChild("barrel2", CubeListBuilder.create().texOffs(13, 36).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -2));
		barrel2.addOrReplaceChild("barrelTrim2", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		var leftHead = entity.getHeads(0);
		var rightHead = entity.getHeads(1);
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, ThreepeaterAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, ThreepeaterAnimation.idleMid, ageInTicks, i);
		if (leftHead != null)
			animate(leftHead.idleAnim, ThreepeaterAnimation.idleLeft, ageInTicks, i);
		if (rightHead != null)
			animate(rightHead.idleAnim, ThreepeaterAnimation.idleRight, ageInTicks, i);
		animate(entity.leafAnim, ThreepeaterAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, BabyThreepeaterAnimation.deadOrDownMid, ageInTicks);
		animate(entity.dyingAnim, ThreepeaterAnimation.deadOrDownLeft, ageInTicks);
		animate(entity.dyingAnim, ThreepeaterAnimation.deadOrDownRight, ageInTicks);
		animate(entity.reviveAnim, BabyThreepeaterAnimation.reviveMid, ageInTicks);
		animate(entity.reviveAnim, ThreepeaterAnimation.reviveLeft, ageInTicks);
		animate(entity.reviveAnim, ThreepeaterAnimation.reviveRight, ageInTicks);
		animate(entity.actionAnim1, ThreepeaterAnimation.parentShoot, ageInTicks, i);
		if (leftHead != null)
			animate(leftHead.actionAnim1, ThreepeaterAnimation.leftShoot, ageInTicks, i);
		if (rightHead != null)
			animate(rightHead.actionAnim1, ThreepeaterAnimation.rightShoot, ageInTicks, i);
		if (leftHead == null)
			applyStatic(ThreepeaterAnimation.leftNull);
		if (rightHead == null)
			applyStatic(ThreepeaterAnimation.rightNull);
	}
}