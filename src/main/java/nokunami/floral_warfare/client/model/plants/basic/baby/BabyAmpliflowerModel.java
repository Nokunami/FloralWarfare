package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.AmpliflowerAnimation;
import nokunami.floral_warfare.client.animations.BabyAmpliflowerAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.AmpliflowerModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Ampliflower;
import org.jetbrains.annotations.NotNull;

public class BabyAmpliflowerModel<T extends Ampliflower> extends AmpliflowerModel<T> {

	public BabyAmpliflowerModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.AMPLIFLOWER_BABY)); }

	public BabyAmpliflowerModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(52, 20).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2182F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -10, -0.5F, 1, 9, 1), PartPose.offset(0, 2, 0));
		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(52, 25).addBox(-1, -2.5F, -1, 2, 2, 2), PartPose.offset(0, -6, 0));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -2, 6, 6, 2), PartPose.offsetAndRotation(0, -1.5F, -0.75F, 0.0873F, 0, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 8).addBox(-3, -3, -2, 6, 6, 2), PartPose.ZERO);
		head.addOrReplaceChild("headCheer", CubeListBuilder.create().texOffs(0, 16).addBox(-3, -3, -2, 6, 6, 2), PartPose.ZERO);
		head.addOrReplaceChild("ribbon", CubeListBuilder.create().texOffs(16, 0).addBox(-4, -2, 0, 8, 4, 0)
				.texOffs(16, 4).addBox(-1, -1, -0.5F, 2, 2, 1, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0, -4, -2, -0.0436F, 0, -0.1745F));

		PartDefinition frontPetals = head.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition frontTopPetal = frontPetals.addOrReplaceChild("frontTopPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -3, -1, 0.0436F, 0, 0));
		frontTopPetal.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 24).addBox(-2.5F, -2.5F, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontLeftPetal = frontPetals.addOrReplaceChild("frontLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, -1, -0.75F, 0.2618F, 0, 1.1781F));
		frontLeftPetal.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 29).addBox(-2.5F, -2.5F, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontRightPetal = frontPetals.addOrReplaceChild("frontRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3, -1, -0.75F, 0.2618F, 0, -1.1781F));
		frontRightPetal.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 34).addBox(-2.5F, -2.5F, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontBottomLeftPetal = frontPetals.addOrReplaceChild("frontBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, 3, -1, 0.1745F, 0, 2.4435F));
		frontBottomLeftPetal.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 39).addBox(-1, -1, 0, 4, 4, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition frontBottomRightPetal = frontPetals.addOrReplaceChild("frontBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-3, 3, -1, 0.1745F, 0, -2.4435F));
		frontBottomRightPetal.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 43).addBox(-1, -1, 0, 4, 4, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));

		PartDefinition backPetals = head.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition backTopLeftPetal = backPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5F, -3, -0.5F, 0.2182F, 0, 0.5672F));
		backTopLeftPetal.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(10, 24).addBox(-2, -2, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backTopRightPetal = backPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5F, -3, -0.5F, 0.2182F, 0, -0.5672F));
		backTopRightPetal.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(10, 29).addBox(-2, -2, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backBottomLeftPetal = backPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(3, 2.5F, -0.5F, 0, 0, 1.6581F));
		backBottomLeftPetal.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(10, 34).addBox(-2, -2, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));
		PartDefinition backBottomRightPetal = backPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 2.5F, -0.5F, 0, 0, -1.6581F));
		backBottomRightPetal.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(10, 39).addBox(-2, -2, 0, 5, 5, 0), PartPose.offsetAndRotation(0, 1, 0, 0, 0, 0.7854F));
		PartDefinition backBottomPetal = backPetals.addOrReplaceChild("backBottomPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, -0.5F, 0.0873F, 0, -3.1416F));
		backBottomPetal.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(10, 44).addBox(-1, -1, 0, 4, 4, 0), PartPose.offsetAndRotation(0, 0, 0, 0, 0, 0.7854F));

		PartDefinition arms = stemBase.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -2, 0, 0.7854F, 0, 0.8727F));
		leftArm.addOrReplaceChild("leftArmStem", CubeListBuilder.create().texOffs(44, 40).addBox(-0.5F, -7, -0.5F, 1, 7, 1), PartPose.ZERO);
		leftArm.addOrReplaceChild("leftPomPom", CubeListBuilder.create().texOffs(48, 40).addBox(-2, -4, -2, 4, 4, 4)
				.texOffs(48, 32).addBox(-2, -4, -2, 4, 4, 4, new CubeDeformation(0.25F)), PartPose.offset(0, -6, 0));

		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -2, 0, 0.7854F, 0, -0.8727F));
		rightArm.addOrReplaceChild("rightArmStem", CubeListBuilder.create().texOffs(44, 56).addBox(-0.5F, -7, -0.5F, 1, 7, 1), PartPose.ZERO);
		rightArm.addOrReplaceChild("rightPomPom", CubeListBuilder.create().texOffs(48, 56).addBox(-2, -4, -2, 4, 4, 4)
				.texOffs(48, 48).addBox(-2, -4, -2, 4, 4, 4, new CubeDeformation(0.25F)), PartPose.offset(0, -6, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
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
		animate(entity.idleAnim, BabyAmpliflowerAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, BaseLeafAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
		animate(entity.dyingAnim, BabyAmpliflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyAmpliflowerAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, AmpliflowerAnimation.cheer, ageInTicks, i);
	}
}