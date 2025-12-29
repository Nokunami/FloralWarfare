package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.AmpliflowerAnimation;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Ampliflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class AmpliflowerModel<T extends Ampliflower> extends AbstractBaseLeafModel<T> {
	private final ModelPart stem;
	private final ModelPart stemPart;
	private final ModelPart head;
	private final ModelPart ribbon;
	private final ModelPart frontPetals;
	private final ModelPart frontTopPetal;
	private final ModelPart frontLeftPetal;
	private final ModelPart frontRightPetal;
	private final ModelPart frontBottomLeftPetal;
	private final ModelPart frontBottomRightPetal;
	private final ModelPart backPetals;
	private final ModelPart backTopLeftPetal;
	private final ModelPart backTopRightPetal;
	private final ModelPart backBottomLeftPetal;
	private final ModelPart backBottomRightPetal;
	private final ModelPart backBottomPetal;
	private final ModelPart arms;
	private final ModelPart leftArm;
	private final ModelPart leftArmStem;
	private final ModelPart leftPomPom;
	private final ModelPart rightArm;
	private final ModelPart rightArmStem;
	private final ModelPart rightPomPom;

	public AmpliflowerModel(ModelPart root) {
		super(root);
		stem = stemBase.getChild("stem");
		stemPart = stem.getChild("stemPart");
		head = stem.getChild("head");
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
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2182F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
				.texOffs(56, 34).addBox(-1, -12, -1, 2, 11, 2, noDeform)
				.texOffs(40, 28).addBox(-1, -14, -1, 2, 2, 2, new CubeDeformation(0.5F)), PartPose.offset(0, 2, 0));

		PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3, noDeform), PartPose.offsetAndRotation(0, -11, -1, 0.0873F, 0, 0));
		head.addOrReplaceChild("ribbon", CubeListBuilder.create().texOffs(22, 0).addBox(-4, -2, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(0, -5, -3, -0.0873F, 0, -0.1745F));

		PartDefinition frontPetals = head.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition frontTopPetal = frontPetals.addOrReplaceChild("frontTopPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4, -2, 0.1745F, 0, 0));
		frontTopPetal.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 11).addBox(-4.5F, -4.5F, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition frontLeftPetal = frontPetals.addOrReplaceChild("frontLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, -1, -1.5F, 0.2618F, 0, 1.1781F));
		frontLeftPetal.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 18).addBox(-4.5F, -4.5F, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition frontRightPetal = frontPetals.addOrReplaceChild("frontRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, -1, -1.5F, 0.2618F, 0, -1.1781F));
		frontRightPetal.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 25).addBox(-4.5F, -4.5F, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition frontBottomLeftPetal = frontPetals.addOrReplaceChild("frontBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, 4, -2, 0.1745F, 0, 2.4435F));
		frontBottomLeftPetal.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 32).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition frontBottomRightPetal = frontPetals.addOrReplaceChild("frontBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3, 4, -2, 0.1745F, 0, -2.4435F));
		frontBottomRightPetal.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 39).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition backPetals = head.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition backTopLeftPetal = backPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3.5F, -4, -1, 0.2182F, 0, 0.5672F));
		backTopLeftPetal.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition backTopRightPetal = backPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5F, -4, -1, 0.2182F, 0, -0.5672F));
		backTopRightPetal.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition backBottomLeftPetal = backPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 2.5F, -1, 0, 0, 1.6581F));
		backBottomLeftPetal.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition backBottomRightPetal = backPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 2.5F, -1, 0, 0, -1.6581F));
		backBottomRightPetal.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition backBottomPetal = backPetals.addOrReplaceChild("backBottomPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, -1, 0.0873F, 0, -3.1416F));
		backBottomPetal.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(14, 18).addBox(-4, -4, 0, 7, 7, 0, noDeform), PartPose.rotation(0, 0, 0.7854F));

		PartDefinition arms = stemBase.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, 0, 0, 0.7418F, 0, 0.6109F));
		leftArm.addOrReplaceChild("leftArmStem", CubeListBuilder.create().texOffs(28, 34).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.ZERO);
		leftArm.addOrReplaceChild("leftPomPom", CubeListBuilder.create().texOffs(32, 34).addBox(-2.5F, -13, -3.5F, 6, 6, 6, noDeform), PartPose.offset(-0.5F, 0, 0.5F));

		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 0, 0, 0.7418F, 0, -0.6109F));
		rightArm.addOrReplaceChild("rightArmStem", CubeListBuilder.create().texOffs(36, 47).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.ZERO);
		rightArm.addOrReplaceChild("rightPomPom", CubeListBuilder.create().texOffs(40, 47).addBox(-2.5F, -13, -3.5F, 6, 6, 6, noDeform), PartPose.offset(-0.5F, 0, 0.5F));

//		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -0.7854F, 0));
//		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 0.7854F, 0));
//		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -2.3562F, 0));
//		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions() || !(entity.getActTick() < entity.getAnimDelay())) {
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

		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		animate(entity.idleAnim, AmpliflowerAnimation.idle, ageInTicks);
		animate(entity.dyingAnim, AmpliflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, AmpliflowerAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, AmpliflowerAnimation.cheer, ageInTicks);
	}

	@Override
	public void resetPosRot() {
		super.resetPosRot();
		setPart(stem).posRot(0, -2, 0, -0.2182F, 0, 0);
		setPart(stemPart).pos(0, 2, 0);
		setPart(head).posRot(0, -11, -1, 0.0873F, 0, 0);
		setPart(ribbon).posRot(0, -5, -3, -0.0873F, 0, -0.1745F);
		setPart(frontPetals).zero();
		setPart(frontTopPetal).posRot(0, -4, -2, 0.1745F, 0, 0);
		setPart(frontLeftPetal).posRot(4, -1, -1.5F, 0.2618F, 0, 1.1781F);
		setPart(frontRightPetal).posRot(-4, -1, -1.5F, 0.2618F, 0, -1.1781F);
		setPart(frontBottomLeftPetal).posRot(3, 4, -2, 0.1745F, 0, 2.4435F);
		setPart(frontBottomRightPetal).posRot(-3, 4, -2, 0.1745F, 0, -2.4435F);
		setPart(backPetals).zero();
		setPart(backTopLeftPetal).posRot(3.5F, -4, -1, 0.2182F, 0, 0.5672F);
		setPart(backTopRightPetal).posRot(-3.5F, -4, -1, 0.2182F, -0, -0.5672F);
		setPart(backBottomLeftPetal).posRot(4, 2.5F, -1, 0, 0, 1.6581F);
		setPart(backBottomRightPetal).posRot(-4, 2.5F, -1, 0, 0, -1.6581F);
		setPart(backBottomPetal).posRot(0, 4, -1, 0.0873F, 0, -3.1416F);
		setPart(arms).zero();
		setPart(leftArmStem).zero();
		setPart(leftArm).posRot(1.5F, 0, 0, 0.7418F, 0, 0.6109F);
		setPart(leftPomPom).pos(-0.5F, 0, 0.5F);
		setPart(rightArmStem).zero();
		setPart(rightArm).posRot(-1.5F, 0, 0, 0.7418F, 0, -0.6109F);
		setPart(rightPomPom).pos(-0.5F, 0, 0.5F);
	}
}