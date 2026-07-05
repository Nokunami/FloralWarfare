package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BabyCurendulaAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.CurendulaAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CurendulaModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class BabyCurendulaModel<T extends Curendula> extends CurendulaModel<T> {

	public BabyCurendulaModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.CURENDULA_BABY));
	}

	public BabyCurendulaModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(52, 20).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.ZERO);

		PartDefinition stemVines = stemBase.addOrReplaceChild("stemVines", CubeListBuilder.create(), PartPose.ZERO);
		stemVines.addOrReplaceChild("leftVine", CubeListBuilder.create().texOffs(58, 42).addBox(-0.5F, -2.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(1.5F, -2, 0, 0, 0, -0.1745F));
		stemVines.addOrReplaceChild("rightVine", CubeListBuilder.create().texOffs(58, 39).addBox(-2.5F, -2.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(-1.5F, -2, 0, 0, 0, 0.1745F));

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.1745F, 0, 0));

		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -6, -0.5F, 1, 7, 1), PartPose.ZERO);

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(52, 25).addBox(-1, -2.25F, -1, 2, 2, 2, new CubeDeformation(0.25F)), PartPose.offset(0, -4.25F, 0));

		PartDefinition stemLeaf = neckBase.addOrReplaceChild("stemLeaf", CubeListBuilder.create(), PartPose.ZERO);
		stemLeaf.addOrReplaceChild("leftStemLeaf", CubeListBuilder.create().texOffs(48, 33).addBox(-1, 0, -1.25F, 2, 4, 2), PartPose.offsetAndRotation(1.25F, 0, 1.25F, 0.3054F, 0.4363F, 0));
		stemLeaf.addOrReplaceChild("rightStemLeaf", CubeListBuilder.create().texOffs(56, 33).addBox(-1, 0, -1.25F, 2, 4, 2), PartPose.offsetAndRotation(-1.25F, 0, 1.25F, 0.3054F, -0.4363F, 0));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -2, 6, 6, 2), PartPose.offset(0, -1.5F, -1.25F));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 32).addBox(-3, -3, -2, 6, 6, 2), PartPose.ZERO);

		PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition frontPetals = petals.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1));

		frontPetals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 8).addBox(-3, -2, 0, 6, 3, 0), PartPose.offsetAndRotation(0, -3, 0, 0.3054F, 0, 0));
		frontPetals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-3, -2, 0, 6, 3, 0), PartPose.offsetAndRotation(3, 0, 0, 0.3054F, 0, 1.5708F));
		frontPetals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 14).addBox(-3, -2, 0, 6, 3, 0), PartPose.offsetAndRotation(-3, 0, 0, 0.3054F, 0, -1.5708F));
		frontPetals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 17).addBox(-3, -2, 0, 6, 3, 0), PartPose.offsetAndRotation(0, 3, 0, 0.3054F, 0, -3.1416F));

		PartDefinition backPetals = petals.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1));

		PartDefinition topBackPetals = backPetals.addOrReplaceChild("topBackPetals", CubeListBuilder.create(), PartPose.offset(0, -3, 0));
		topBackPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create().texOffs(12, 20).addBox(-1, -2, 0, 2, 4, 0), PartPose.offsetAndRotation(3, 0, 0, 0.3054F, 0, 0.7854F));
		topBackPetals.addOrReplaceChild("backTopMidPetal", CubeListBuilder.create().texOffs(4, 20).addBox(-2, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(0, 0, 0, 0.2182F, 0, 0));
		topBackPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create().texOffs(0, 20).addBox(-1, -2, 0, 2, 4, 0), PartPose.offsetAndRotation(-3, 0, 0, 0.3054F, 0, -0.7854F));
		
		backPetals.addOrReplaceChild("leftBackPetals", CubeListBuilder.create().texOffs(0, 24).addBox(-2, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(3, 0, 0, 0.2618F, 0, 1.5708F));
		backPetals.addOrReplaceChild("rightBackPetals", CubeListBuilder.create().texOffs(8, 24).addBox(-2, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(-3, 0, 0, 0.2618F, 0, -1.5708F));

		PartDefinition bottomBackPetals = backPetals.addOrReplaceChild("bottomBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 3, 0, 0, 0, -3.1416F));
		bottomBackPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create().texOffs(12, 28).addBox(-1, -2, 0, 2, 4, 0), PartPose.offsetAndRotation(3, 0, 0, 0.3054F, 0, 0.7854F));
		bottomBackPetals.addOrReplaceChild("backBottomMidPetal", CubeListBuilder.create().texOffs(4, 28).addBox(-2, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(0, 0, 0, 0.2182F, 0, 0));
		bottomBackPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create().texOffs(0, 28).addBox(-1, -2, 0, 2, 4, 0), PartPose.offsetAndRotation(-3, 0, 0, 0.3054F, 0, -0.7854F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}
		float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;

		if (entity.canPerformActions() || !(entity.getActTick() < entity.getStartAnimDelay())) {
			float pitch = headPitch * ((float) Math.PI / 180F);
			head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			if (headPitch < 0) {
				head.xRot = (float) (pitch - (pitch * 0.1));
			}
			stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
			if (headPitch > 0) {
				stem.xRot = -0.1745F + (float) (pitch - (pitch * 0.1));
			}
		}
		if (entity.walkAnimation.speed() > 0.01) {
			stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
		animate(entity.spawnAnim, CurendulaAnimation.spawn, ageInTicks, speed);
		animate(entity.idleAnim, CurendulaAnimation.idle, ageInTicks, speed);
		if (!entity.walkAnimation.isMoving())
			animate(entity.leafAnim, CurendulaAnimation.leafIdle, ageInTicks, speed);
		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
		animate(entity.dyingAnim, BabyCurendulaAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyCurendulaAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, CurendulaAnimation.heal, ageInTicks, speed);
	}
}