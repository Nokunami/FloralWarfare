package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.AmpliflowerAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class AmpliflowerModel<T extends Ampliflower> extends AbstractBaseLeafModel<T> implements HeadedModel {
	protected final ModelPart stem;
	protected final ModelPart stemPart;
	protected final ModelPart neckBase;
	protected final ModelPart head;
	protected final ModelPart headBlink;
	protected final ModelPart headCheer;
	protected final ModelPart ribbon;
	protected final ModelPart frontPetals;
	protected final ModelPart frontTopPetal;
	protected final ModelPart frontLeftPetal;
	protected final ModelPart frontRightPetal;
	protected final ModelPart frontBottomLeftPetal;
	protected final ModelPart frontBottomRightPetal;
	protected final ModelPart backPetals;
	protected final ModelPart backTopLeftPetal;
	protected final ModelPart backTopRightPetal;
	protected final ModelPart backBottomLeftPetal;
	protected final ModelPart backBottomRightPetal;
	protected final ModelPart backBottomPetal;
	protected final ModelPart arms;
	protected final ModelPart leftArm;
	protected final ModelPart leftArmStem;
	protected final ModelPart leftPomPom;
	protected final ModelPart rightArm;
	protected final ModelPart rightArmStem;
	protected final ModelPart rightPomPom;

	public AmpliflowerModel(ModelPart root) {
		super(root);
		stem = stemBase.getChild("stem");
		stemPart = stem.getChild("stemPart");
		neckBase = stem.getChild("neckBase");
		head = neckBase.getChild("head");
		headBlink = head.getChild("headBlink");
		headCheer = head.getChild("headCheer");
		ribbon = head.getChild("ribbon");
		frontPetals = head.getChild("frontPetals");
		frontTopPetal = frontPetals.getChild("frontTopPetal");
		frontLeftPetal = frontPetals.getChild("frontLeftPetal");
		frontRightPetal = frontPetals.getChild("frontRightPetal");
		frontBottomLeftPetal = frontPetals.getChild("frontBottomLeftPetal");
		frontBottomRightPetal = frontPetals.getChild("frontBottomRightPetal");
		backPetals = head.getChild("backPetals");
		backTopLeftPetal = backPetals.getChild("backTopLeftPetal");
		backTopRightPetal = backPetals.getChild("backTopRightPetal");
		backBottomLeftPetal = backPetals.getChild("backBottomLeftPetal");
		backBottomRightPetal = backPetals.getChild("backBottomRightPetal");
		backBottomPetal = backPetals.getChild("backBottomPetal");
		arms = stemBase.getChild("arms");
		leftArm = arms.getChild("leftArm");
		leftArmStem = leftArm.getChild("leftArmStem");
		leftPomPom = leftArm.getChild("leftPomPom");
		rightArm = arms.getChild("rightArm");
		rightArmStem = rightArm.getChild("rightArmStem");
		rightPomPom = rightArm.getChild("rightPomPom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();
		
//		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
//
//		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2182F, 0, 0));
//		stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
//				.texOffs(56, 34).addBox(-1, -12, -1, 2, 11, 2)
//				.texOffs(40, 28).addBox(-1, -14, -1, 2, 2, 2, new CubeDeformation(0.5F)), PartPose.offset(0, 2, 0));
//
//		PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3), PartPose.offsetAndRotation(0, -11, -1, 0.0873F, 0, 0));
//		head.addOrReplaceChild("ribbon", CubeListBuilder.create().texOffs(22, 0).addBox(-4, -2, 0, 8, 4, 0), PartPose.offsetAndRotation(0, -5, -3, -0.0873F, 0, -0.1745F));
//
//		PartDefinition frontPetals = head.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.ZERO);
//		PartDefinition frontTopPetal = frontPetals.addOrReplaceChild("frontTopPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4, -2, 0.1745F, 0, 0));
//		frontTopPetal.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 11).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition frontLeftPetal = frontPetals.addOrReplaceChild("frontLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, -1, -1.5F, 0.2618F, 0, 1.1781F));
//		frontLeftPetal.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 18).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition frontRightPetal = frontPetals.addOrReplaceChild("frontRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, -1, -1.5F, 0.2618F, 0, -1.1781F));
//		frontRightPetal.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 25).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition frontBottomLeftPetal = frontPetals.addOrReplaceChild("frontBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, 4, -2, 0.1745F, 0, 2.4435F));
//		frontBottomLeftPetal.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 32).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition frontBottomRightPetal = frontPetals.addOrReplaceChild("frontBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3, 4, -2, 0.1745F, 0, -2.4435F));
//		frontBottomRightPetal.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 39).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition backPetals = head.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.ZERO);
//
//		PartDefinition backTopLeftPetal = backPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3.5F, -4, -1, 0.2182F, 0, 0.5672F));
//		backTopLeftPetal.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition backTopRightPetal = backPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5F, -4, -1, 0.2182F, 0, -0.5672F));
//		backTopRightPetal.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition backBottomLeftPetal = backPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 2.5F, -1, 0, 0, 1.6581F));
//		backBottomLeftPetal.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition backBottomRightPetal = backPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 2.5F, -1, 0, 0, -1.6581F));
//		backBottomRightPetal.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition backBottomPetal = backPetals.addOrReplaceChild("backBottomPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, -1, 0.0873F, 0, -3.1416F));
//		backBottomPetal.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0), PartPose.rotation(0, 0, 0.7854F));
//
//		PartDefinition arms = stemBase.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.ZERO);
//
//		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, 0, 0, 0.7418F, 0, 0.6109F));
//		leftArm.addOrReplaceChild("leftArmStem", CubeListBuilder.create().texOffs(28, 34).addBox(-0.5F, -8, -0.5F, 1, 8, 1), PartPose.ZERO);
//		leftArm.addOrReplaceChild("leftPomPom", CubeListBuilder.create().texOffs(32, 34).addBox(-2.5F, -13, -3.5F, 6, 6, 6), PartPose.offset(-0.5F, 0, 0.5F));
//
//		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 0, 0, 0.7418F, 0, -0.6109F));
//		rightArm.addOrReplaceChild("rightArmStem", CubeListBuilder.create().texOffs(36, 47).addBox(-0.5F, -8, -0.5F, 1, 8, 1), PartPose.ZERO);
//		rightArm.addOrReplaceChild("rightPomPom", CubeListBuilder.create().texOffs(40, 47).addBox(-2.5F, -13, -3.5F, 6, 6, 6), PartPose.offset(-0.5F, 0, 0.5F));
		
		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 28).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2182F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(120, 34).addBox(-1, -12, -1, 2, 11, 2), PartPose.offset(0, 2, 0));
		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(108, 34).addBox(-1.5F, -3.5F, -1.5F, 3, 3, 3), PartPose.offset(0, -8, 0));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3), PartPose.offsetAndRotation(0, -2, -1, 0.0873F, 0, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 11).addBox(-4, -4, -3, 8, 8, 3), PartPose.ZERO);
		head.addOrReplaceChild("headCheer", CubeListBuilder.create().texOffs(0, 22).addBox(-4, -4, -3, 8, 8, 3), PartPose.ZERO);
		head.addOrReplaceChild("ribbon", CubeListBuilder.create().texOffs(22, 0).addBox(-4, -2, 0, 8, 4, 0)
				.texOffs(22, 4).addBox(-1, -1, -0.5F, 2, 2, 1, new CubeDeformation(0.25F))
				.texOffs(22, 7).addBox(0.75F, -2, -0.5F, 3, 4, 1)
				.texOffs(22, 12).addBox(-3.75F, -2, -0.5F, 3, 4, 1), PartPose.offsetAndRotation(0, -5, -3, -0.0436F, 0, -0.1745F));

		PartDefinition frontPetals = head.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition frontTopPetal = frontPetals.addOrReplaceChild("frontTopPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4, -2, 0.0436F, 0, 0));
		frontTopPetal.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 33).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontLeftPetal = frontPetals.addOrReplaceChild("frontLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, -1, -1.5F, 0.2618F, 0, 1.1781F));
		frontLeftPetal.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 40).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontRightPetal = frontPetals.addOrReplaceChild("frontRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, -1, -1.5F, 0.2618F, 0, -1.1781F));
		frontRightPetal.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 47).addBox(-4.5F, -4.5F, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontBottomLeftPetal = frontPetals.addOrReplaceChild("frontBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, 4, -2, 0.1745F, 0, 2.4435F));
		frontBottomLeftPetal.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 54).addBox(-3, -3, 0, 6, 6, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontBottomRightPetal = frontPetals.addOrReplaceChild("frontBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3, 4, -2, 0.1745F, 0, -2.4435F));
		frontBottomRightPetal.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 60).addBox(-3, -3, 0, 6, 6, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));

		PartDefinition backPetals = head.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition backTopLeftPetal = backPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3.5F, -4, -1, 0.2182F, 0, 0.5672F));
		backTopLeftPetal.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 33).addBox(-4, -4, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backTopRightPetal = backPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5F, -4, -1, 0.2182F, 0, -0.5672F));
		backTopRightPetal.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 40).addBox(-4, -4, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backBottomLeftPetal = backPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 2.5F, -1, 0, 0, 1.6581F));
		backBottomLeftPetal.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(14, 47).addBox(-4, -4, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backBottomRightPetal = backPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 2.5F, -1, 0, 0, -1.6581F));
		backBottomRightPetal.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(14, 54).addBox(-4, -4, 0, 7, 7, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backBottomPetal = backPetals.addOrReplaceChild("backBottomPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, -1, 0.0873F, 0, -3.1416F));
		backBottomPetal.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(14, 61).addBox(-3, -3, 0, 6, 6, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));

		PartDefinition arms = stemBase.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -2, 0, 0.7854F, 0, 0.8727F));
		leftArm.addOrReplaceChild("leftArmStem", CubeListBuilder.create().texOffs(100, 62).addBox(-0.5F, -9, -0.5F, 1, 9, 1), PartPose.ZERO);
		leftArm.addOrReplaceChild("leftPomPom", CubeListBuilder.create().texOffs(104, 60).addBox(-3, -6, -3, 6, 6, 6)
				.texOffs(104, 48).addBox(-3, -6, -3, 6, 6, 6, new CubeDeformation(0.25F)), PartPose.offset(0, -8, 0));

		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -2, 0, 0.7854F, 0, -0.8727F));
		rightArm.addOrReplaceChild("rightArmStem", CubeListBuilder.create().texOffs(100, 86).addBox(-0.5F, -9, -0.5F, 1, 9, 1), PartPose.ZERO);
		rightArm.addOrReplaceChild("rightPomPom", CubeListBuilder.create().texOffs(104, 84).addBox(-3, -6, -3, 6, 6, 6)
				.texOffs(104, 72).addBox(-3, -6, -3, 6, 6, 6, new CubeDeformation(0.25F)), PartPose.offset(0, -8, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(108, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions() || !(entity.getActTick() < entity.getStartAnimDelay())) {
			float pitch = headPitch * ((float) Math.PI / 180F);
			head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			if (headPitch < 0) {
				head.xRot = -0.0873F + (float) (pitch - (pitch * 0.1));
			}
			stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
			if (headPitch > 0) {
				stem.xRot = -0.2182F + (float) (pitch - (pitch * 0.1));
			}
		}
		float i = (float) (entity.getActionSpeed());
		animate(entity.spawnAnim, AmpliflowerAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, AmpliflowerAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, BaseLeafAnimation.leafIdle, ageInTicks, i);
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks, i);
//		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks, i);
		animate(entity.dyingAnim, AmpliflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, AmpliflowerAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, AmpliflowerAnimation.cheer, ageInTicks, i);
	}

	@Override public @NotNull ModelPart getHead() { return head; }

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
//		if (entity.cheerTick > 0)
		headCheer.visible = entity.cheerTick > 0;
	}
}