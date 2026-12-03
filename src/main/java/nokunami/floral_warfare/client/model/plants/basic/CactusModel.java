package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.CactusAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cactus;
import org.joml.Vector3f;

import java.util.List;

public class CactusModel<T extends Cactus> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart body;
	private final ModelPart headBase;
	private final ModelPart headPart;
	private final ModelPart headBlink;
	private final ModelPart browRidge;
	private final ModelPart barrel;
	private final ModelPart barrelTrim;
	private final ModelPart leftArm;
	private final ModelPart leftArmSeg;
	private final ModelPart rightArm;
	private final ModelPart rightArmSeg;
	private final ModelPart cactusFlower;
	private final ModelPart flowerBasePetals;
	private final ModelPart basePetal1;
	private final ModelPart basePetal2;
	private final ModelPart basePetal3;
	private final ModelPart basePetal4;
	private final ModelPart flowerPetals;
	private final ModelPart flower1;
	private final ModelPart flower2;
	private final ModelPart flower3;
	private final ModelPart flowerPetal1;
	private final ModelPart flowerPetal2;
	private final ModelPart flowerPetal3;
	private final ModelPart flowerPetal4;
	private final ModelPart feet;
	private final ModelPart leftFoot;
	private final ModelPart rightFoot;

	public CactusModel(ModelPart rootPart) {
		super(rootPart);
		this.bone = rootPart.getChild("bone");
		this.stemBase = this.bone.getChild("stemBase");
		this.body = this.stemBase.getChild("body");
		this.headBase = this.body.getChild("headBase");
		this.headPart = this.headBase.getChild("headPart");
		this.headBlink = this.headPart.getChild("headBlink");
		this.browRidge = this.headPart.getChild("browRidge");
		this.barrel = this.headPart.getChild("barrel");
		this.barrelTrim = this.barrel.getChild("barrelTrim");
		this.leftArm = this.headPart.getChild("leftArm");
		this.leftArmSeg = this.leftArm.getChild("leftArmSeg");
		this.rightArm = this.headPart.getChild("rightArm");
		this.rightArmSeg = this.rightArm.getChild("rightArmSeg");
		this.cactusFlower = this.headBase.getChild("cactusFlower");
		this.flowerBasePetals = this.cactusFlower.getChild("flowerBasePetals");
		this.basePetal1 = this.flowerBasePetals.getChild("basePetal1");
		this.basePetal2 = this.flowerBasePetals.getChild("basePetal2");
		this.basePetal3 = this.flowerBasePetals.getChild("basePetal3");
		this.basePetal4 = this.flowerBasePetals.getChild("basePetal4");
		this.flowerPetals = this.cactusFlower.getChild("flowerPetals");
		this.flower1 = this.flowerPetals.getChild("flower1");
		this.flower2 = this.flowerPetals.getChild("flower2");
		this.flower3 = this.flowerPetals.getChild("flower3");
		this.flowerPetal1 = this.flowerPetals.getChild("flowerPetal1");
		this.flowerPetal2 = this.flowerPetals.getChild("flowerPetal2");
		this.flowerPetal3 = this.flowerPetals.getChild("flowerPetal3");
		this.flowerPetal4 = this.flowerPetals.getChild("flowerPetal4");
		this.feet = this.stemBase.getChild("feet");
		this.leftFoot = this.feet.getChild("leftFoot");
		this.rightFoot = this.feet.getChild("rightFoot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
//
//		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
//
//		PartDefinition body = stemBase.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 18).addBox(-4, -8, -4, 8, 8, 8), PartPose.offset(0, -0.5F, 0));
//
//		PartDefinition leftArm = body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(0, 34).addBox(0, -2, -1.5F, 6, 4, 3), PartPose.offset(4, -4, 0));
//		leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(18, 34).addBox(-1.5F, -4, -1.5F, 3, 4, 3), PartPose.offset(4.5F, -2, 0));
//
//		PartDefinition rightArm = body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(0, 41).addBox(-6, -2, -1.5F, 6, 4, 3), PartPose.offset(-4, -6, 0));
//		rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(18, 41).addBox(-1.5F, -5, -1.5F, 3, 5, 3), PartPose.offset(-4.5F, -2, 0));
//
//		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -7, -4, 8, 8, 8, new CubeDeformation(-0.01F)), PartPose.offset(0, -8, 0));
//		head.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -0.5F, -1, 8, 1, 1), PartPose.offset(0, -4.5F, -4));
//
//		PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(24, 0).addBox(-1.5F, -1.5F, -3, 3, 3, 3), PartPose.offset(0, -1.75F, -3.5F));
//		barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(36, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 1), PartPose.offset(0.5F, 0.5F, -1.5F));
//
//		PartDefinition cactusFlower = head.addOrReplaceChild("cactusFlower", CubeListBuilder.create().texOffs(32, 6).addBox(-3, -1, -3, 6, 1, 6), PartPose.offset(0, -6.75F, 0));
//
//		PartDefinition flowerSeg = cactusFlower.addOrReplaceChild("flowerSeg", CubeListBuilder.create().texOffs(32, 13).addBox(-2, -1, -2, 4, 1, 4)
//				.texOffs(32, 18).addBox(-3, -2, -3, 6, 1, 6), PartPose.offset(0, -1, 0));
//		flowerSeg.addOrReplaceChild("flower1", CubeListBuilder.create().texOffs(56, 0)
//				.addBox(-1, -4.5F, -1, 2, 2, 2, new CubeDeformation(-0.25F))
//				.texOffs(62, 4).addBox(-0.5F, -3.5F, 0, 1, 4, 0)
//				.texOffs(60, 3).addBox(0, -3.5F, -0.5F, 0, 4, 1), PartPose.offsetAndRotation(-0.5F, -1, 0, -0.3927F, 0.1745F, -0.2618F));
//		flowerSeg.addOrReplaceChild("flower2", CubeListBuilder.create().texOffs(56, 8).addBox(-1, -4.5F, -1, 2, 2, 2, new CubeDeformation(-0.25F))
//				.texOffs(62, 12).addBox(-0.5F, -3.5F, 0, 1, 4, 0)
//				.texOffs(60, 11).addBox(0, -3.5F, -0.5F, 0, 4, 1), PartPose.offsetAndRotation(0, -1, 0, 0.4363F, 0, 0));
//		flowerSeg.addOrReplaceChild("flower3", CubeListBuilder.create().texOffs(56, 16).addBox(-1, -4.5F, -1, 2, 2, 2, new CubeDeformation(-0.25F))
//				.texOffs(62, 20).addBox(-0.5F, -3.5F, 0, 1, 4, 0)
//				.texOffs(60, 19).addBox(0, -3.5F, -0.5F, 0, 4, 1), PartPose.offsetAndRotation(0.5F, -1, 0, -0.1745F, -0.1745F, 0.2618F));
//
//		stemBase.addOrReplaceChild("leftFoot", CubeListBuilder.create().texOffs(32, 26).addBox(-2, -3, -1, 3, 3, 3), PartPose.offset(2.5F, 1, 0));
//		stemBase.addOrReplaceChild("rightFoot", CubeListBuilder.create().texOffs(32, 32).addBox(-2, -3, -1, 3, 3, 3), PartPose.offset(-1.5F, 1, 0));


		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition body = stemBase.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, 0.0F));

		PartDefinition headBase = body.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 0.0F));

		PartDefinition headPart = headBase.addOrReplaceChild("headPart", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -19.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 11.0F, 0.0F));

		PartDefinition headBlink = headPart.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 29).addBox(-5.0F, -19.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition browRidge = headPart.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(0, 58).addBox(-5.0F, -0.5F, -1.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.5F, -5.0F));

		PartDefinition barrel = headPart.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(40, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.75F, -4.5F));

		PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(40, 6).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));

		PartDefinition leftArm = headPart.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(0, 60).addBox(0.0F, -2.0F, -1.5F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -9.0F, 0.0F));

		PartDefinition leftArmSeg = leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(0, 67).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(4.5F, -2.0F, 0.0F));

		PartDefinition rightArm = headPart.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(0, 74).addBox(-6.0F, -2.0F, -1.5F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -9.0F, 0.0F));

		PartDefinition rightArmSeg = rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(0, 81).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.5F, -2.0F, 0.0F));

		PartDefinition cactusFlower = headBase.addOrReplaceChild("cactusFlower", CubeListBuilder.create().texOffs(100, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.75F, 0.0F));

		PartDefinition flowerBasePetals = cactusFlower.addOrReplaceChild("flowerBasePetals", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition basePetal1 = flowerBasePetals.addOrReplaceChild("basePetal1", CubeListBuilder.create().texOffs(114, 8).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, 1.1345F, 0.0F, 0.0F));

		PartDefinition basePetal2 = flowerBasePetals.addOrReplaceChild("basePetal2", CubeListBuilder.create().texOffs(114, 11).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 1.1345F, -1.5708F, 0.0F));

		PartDefinition basePetal3 = flowerBasePetals.addOrReplaceChild("basePetal3", CubeListBuilder.create().texOffs(114, 14).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 1.1345F, 1.5708F, 0.0F));

		PartDefinition basePetal4 = flowerBasePetals.addOrReplaceChild("basePetal4", CubeListBuilder.create().texOffs(114, 17).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 1.1345F, 3.1416F, 0.0F));

		PartDefinition flowerPetals = cactusFlower.addOrReplaceChild("flowerPetals", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition flower1 = flowerPetals.addOrReplaceChild("flower1", CubeListBuilder.create().texOffs(126, 40).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition flower2 = flowerPetals.addOrReplaceChild("flower2", CubeListBuilder.create().texOffs(126, 46).addBox(-0.5F, -5.0F, 0.0F, 1.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.5F, -1.0F, 0.0873F, 0.0F, 0.3491F));

		PartDefinition flower3 = flowerPetals.addOrReplaceChild("flower3", CubeListBuilder.create().texOffs(126, 51).addBox(-0.5F, -5.0F, 0.0F, 1.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.5F, -1.0F, 0.0873F, 0.0F, -0.3491F));

		PartDefinition flowerPetal1 = flowerPetals.addOrReplaceChild("flowerPetal1", CubeListBuilder.create().texOffs(110, 20).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -2.5F, 0.3927F, 0.0F, 0.0F));

		PartDefinition flowerPetal2 = flowerPetals.addOrReplaceChild("flowerPetal2", CubeListBuilder.create().texOffs(110, 25).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 1.0F, 0.0F, 0.3927F, -1.5708F, 0.0F));

		PartDefinition flowerPetal3 = flowerPetals.addOrReplaceChild("flowerPetal3", CubeListBuilder.create().texOffs(110, 30).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 1.0F, 0.0F, 0.3927F, 1.5708F, 0.0F));

		PartDefinition flowerPetal4 = flowerPetals.addOrReplaceChild("flowerPetal4", CubeListBuilder.create().texOffs(110, 35).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 2.5F, 0.3927F, 3.1416F, 0.0F));

		PartDefinition feet = stemBase.addOrReplaceChild("feet", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition leftFoot = feet.addOrReplaceChild("leftFoot", CubeListBuilder.create().texOffs(22, 58).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -0.5F, 0.0F));

		PartDefinition rightFoot = feet.addOrReplaceChild("rightFoot", CubeListBuilder.create().texOffs(22, 64).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -0.5F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		boolean flag = entity.getFallFlyingTicks() > 4;
//		if (!entity.isTamed()) body.y = 1.5F;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}
		if (entity.isPlantAlive()) {
//			head.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.75F;
//			head.xRot += headPitch * Mth.DEG_TO_RAD * 0.75F;
//			body.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.25F;
//			body.xRot += headPitch * Mth.DEG_TO_RAD * 0.25F;
			body.yRot += (netHeadYaw * Mth.DEG_TO_RAD) * 0.75F;
			body.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.25F;
		}
		if (entity.walkAnimation.speed() > 0.01) {
//			head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//			body.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			body.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, CactusAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, CactusAnimation.idle, ageInTicks, i);
		animate(entity.sitAnim, CactusAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, CactusAnimation.unsit, ageInTicks);
		animate(entity.dyingAnim, CactusAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, CactusAnimation.revive, ageInTicks);
		animate(entity.actionAnim, CactusAnimation.shoot, ageInTicks, i);
	}

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float wRot1 = (float) ((Math.max(0, Math.sin(limbSwing)) + Math.max(0, Math.sin(limbSwing))) * limbSwingAmount * 2);
		final double max = Math.max(0, Math.sin(limbSwing + Mth.PI));
		float wRot2 = (float) ((max + max) * limbSwingAmount * 2);
		float wRot3 = (float) (Math.cos(-limbSwing) * limbSwingAmount * 0.2);
		float squish = (float) (Math.cos(limbSwing) * limbSwingAmount * 0.25);

		float f = Math.min(0.5F, 3.0F * limbSwingAmount);
//		float f1 = limbSwing * 0.8662F;
		float f1 = limbSwing * 1;
		float f2 = Mth.cos(f1) * limbSwingAmount;
		float f2p = Mth.cos(f1 + Mth.PI) * limbSwingAmount;
		float f3 = Mth.sin(f1);
		float f3p = Mth.sin(f1 + Mth.PI);
		float f4 = Math.min(0.35F, f);

		leftFoot.y += f2;
		leftFoot.xRot += f2 / 2;
		rightFoot.y += f2p;
		rightFoot.xRot += f2p / 2;
	}
}