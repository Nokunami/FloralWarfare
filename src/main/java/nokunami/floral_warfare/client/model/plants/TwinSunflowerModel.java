package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.TwinSunflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class TwinSunflowerModel<T extends TwinSunflower> extends AbstractBaseLeafModel<T> {
	private final ModelPart sunflower;
	private final ModelPart leftStem;
	private final ModelPart leftStemPart;
	private final ModelPart leftStemLeaves;
	private final ModelPart leftLeftLeaf;
	private final ModelPart rightLeftLeaf;
	private final ModelPart leftHead;
	private final ModelPart leftPetals;
	private final ModelPart leftPetalsTop;
	private final ModelPart leftPetalsTopBack;
	private final ModelPart leftPetalsLeft;
	private final ModelPart leftPetalsLeftBack;
	private final ModelPart leftPetalsRight;
	private final ModelPart leftPetalsRightBack;
	private final ModelPart leftPetalsBottom;
	private final ModelPart leftPetalsBottomBack;
	private final ModelPart rightStem;
	private final ModelPart rightStemPart;
	private final ModelPart rightStemLeaves;
	private final ModelPart leftRightLeaf;
	private final ModelPart rightRightLeaf;
	private final ModelPart rightHead;
	private final ModelPart rightPetals;
	private final ModelPart rightPetalsTop;
	private final ModelPart rightPetalsTopBack;
	private final ModelPart rightPetalsLeft;
	private final ModelPart rightPetalsLeftBack;
	private final ModelPart rightPetalsRight;
	private final ModelPart rightPetalsRightBack;
	private final ModelPart rightPetalsBottom;
	private final ModelPart rightPetalsBottomBack;

	public TwinSunflowerModel(ModelPart root) {
		super(root);
		sunflower = stemBase.getChild("sunflower");
		leftStem = sunflower.getChild("leftStem");
		leftStemPart = leftStem.getChild("leftStemPart");
		leftStemLeaves = leftStemPart.getChild("leftStemLeaves");
		leftLeftLeaf = leftStemLeaves.getChild("leftLeftLeaf");
		rightLeftLeaf = leftStemLeaves.getChild("rightLeftLeaf");
		leftHead = leftStem.getChild("leftHead");
		leftPetals = leftHead.getChild("leftPetals");
		leftPetalsTop = leftPetals.getChild("leftPetalsTop");
		leftPetalsTopBack = leftPetalsTop.getChild("leftPetalsTopBack");
		leftPetalsLeft = leftPetals.getChild("leftPetalsLeft");
		leftPetalsLeftBack = leftPetalsLeft.getChild("leftPetalsLeftBack");
		leftPetalsRight = leftPetals.getChild("leftPetalsRight");
		leftPetalsRightBack = leftPetalsRight.getChild("leftPetalsRightBack");
		leftPetalsBottom = leftPetals.getChild("leftPetalsBottom");
		leftPetalsBottomBack = leftPetalsBottom.getChild("leftPetalsBottomBack");
		rightStem = sunflower.getChild("rightStem");
		rightStemPart = rightStem.getChild("rightStemPart");
		rightStemLeaves = rightStemPart.getChild("rightStemLeaves");
		leftRightLeaf = rightStemLeaves.getChild("leftRightLeaf");
		rightRightLeaf = rightStemLeaves.getChild("rightRightLeaf");
		rightHead = rightStem.getChild("rightHead");
		rightPetals = rightHead.getChild("rightPetals");
		rightPetalsTop = rightPetals.getChild("rightPetalsTop");
		rightPetalsTopBack = rightPetalsTop.getChild("rightPetalsTopBack");
		rightPetalsLeft = rightPetals.getChild("rightPetalsLeft");
		rightPetalsLeftBack = rightPetalsLeft.getChild("rightPetalsLeftBack");
		rightPetalsRight = rightPetals.getChild("rightPetalsRight");
		rightPetalsRightBack = rightPetalsRight.getChild("rightPetalsRightBack");
		rightPetalsBottom = rightPetals.getChild("rightPetalsBottom");
		rightPetalsBottomBack = rightPetalsBottom.getChild("rightPetalsBottomBack");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
		
		PartDefinition sunflower = stemBase.addOrReplaceChild("sunflower", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

		PartDefinition leftStem = sunflower.addOrReplaceChild("leftStem", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 0, 0.5F, -0.2182F, 0, 0.4363F));

		PartDefinition leftStemPart = leftStem.addOrReplaceChild("leftStemPart", CubeListBuilder.create().texOffs(60, 34).addBox(-0.5F, -12, -0.5F, 1, 13, 1, noDeform), PartPose.offset(0, 0, 0));

		PartDefinition leftStemLeaves = leftStemPart.addOrReplaceChild("leftStemLeaves", CubeListBuilder.create(), PartPose.offset(0, -5, 0));
		leftStemLeaves.addOrReplaceChild("leftLeftLeaf", CubeListBuilder.create().texOffs(48, 34).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, 1.5708F, 0));
		leftStemLeaves.addOrReplaceChild("rightLeftLeaf", CubeListBuilder.create().texOffs(48, 38).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, -1.5708F, 0));

		PartDefinition leftHead = leftStem.addOrReplaceChild("leftHead", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -3.5F, -2, 8, 7, 2, noDeform), PartPose.offsetAndRotation(0, -12, -0.25F, 0.0436F, 0, -0.3054F));

		PartDefinition leftPetals = leftHead.addOrReplaceChild("leftPetals", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));

		PartDefinition leftPetalsTop = leftPetals.addOrReplaceChild("leftPetalsTop", CubeListBuilder.create().texOffs(0, 9).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, -4, -1, 0.1745F, 0, 0));
		leftPetalsTop.addOrReplaceChild("leftPetalsTopBack", CubeListBuilder.create().texOffs(20, 9).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition leftPetalsLeft = leftPetals.addOrReplaceChild("leftPetalsLeft", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(4, -0.5F, -1, 0.1745F, 0, 1.5708F));
		leftPetalsLeft.addOrReplaceChild("leftPetalsLeftBack", CubeListBuilder.create().texOffs(20, 12).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition leftPetalsRight = leftPetals.addOrReplaceChild("leftPetalsRight", CubeListBuilder.create().texOffs(0, 15).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(-4, -0.5F, -1, 0.1745F, 0, -1.5708F));
		leftPetalsRight.addOrReplaceChild("leftPetalsRightBack", CubeListBuilder.create().texOffs(20, 15).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition leftPetalsBottom = leftPetals.addOrReplaceChild("leftPetalsBottom", CubeListBuilder.create().texOffs(0, 18).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, 3, -1, 0.1745F, 0, -3.1416F));

		leftPetalsBottom.addOrReplaceChild("leftPetalsBottomBack", CubeListBuilder.create().texOffs(20, 18).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition rightStem = sunflower.addOrReplaceChild("rightStem", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0, -0.5F, 0.1309F, 0, -0.5672F));

		PartDefinition rightStemPart = rightStem.addOrReplaceChild("rightStemPart", CubeListBuilder.create().texOffs(60, 49).addBox(-0.5F, -9, -0.5F, 1, 10, 1, noDeform), PartPose.offset(0, 0, 0));

		PartDefinition rightStemLeaves = rightStemPart.addOrReplaceChild("rightStemLeaves", CubeListBuilder.create(), PartPose.offset(0, -3, 0));
		rightStemLeaves.addOrReplaceChild("leftRightLeaf", CubeListBuilder.create().texOffs(48, 49).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, 1.5708F, 0));
		rightStemLeaves.addOrReplaceChild("rightRightLeaf", CubeListBuilder.create().texOffs(48, 53).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, -1.5708F, 0));

		PartDefinition rightHead = rightStem.addOrReplaceChild("rightHead", CubeListBuilder.create().texOffs(0, 21).addBox(-4, -3.5F, -2, 8, 7, 2, noDeform), PartPose.offsetAndRotation(0, -9, -0.25F, -0.0873F, 0, 0.4363F));

		PartDefinition rightPetals = rightHead.addOrReplaceChild("rightPetals", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));

		PartDefinition rightPetalsTop = rightPetals.addOrReplaceChild("rightPetalsTop", CubeListBuilder.create().texOffs(0, 30).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, -4, -1, 0.1745F, 0, 0));
		rightPetalsTop.addOrReplaceChild("rightPetalsTopBack", CubeListBuilder.create().texOffs(20, 30).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition rightPetalsLeft = rightPetals.addOrReplaceChild("rightPetalsLeft", CubeListBuilder.create().texOffs(0, 33).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(4, -0.5F, -1, 0.1745F, 0, 1.5708F));
		rightPetalsLeft.addOrReplaceChild("rightPetalsLeftBack", CubeListBuilder.create().texOffs(20, 33).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition rightPetalsRight = rightPetals.addOrReplaceChild("rightPetalsRight", CubeListBuilder.create().texOffs(0, 36).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(-4, -0.5F, -1, 0.1745F, 0, -1.5708F));
		rightPetalsRight.addOrReplaceChild("rightPetalsRightBack", CubeListBuilder.create().texOffs(20, 36).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition rightPetalsBottom = rightPetals.addOrReplaceChild("rightPetalsBottom", CubeListBuilder.create().texOffs(0, 39).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, 3, -1, 0.1745F, 0, -3.1416F));
		rightPetalsBottom.addOrReplaceChild("rightPetalsBottomBack", CubeListBuilder.create().texOffs(20, 39).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		float speed = entity.isMood(IS_DEPRESSED) ? 0.6F : entity.isMood(IS_SAD) ? 0.8F : 1;
		boolean flag = entity.getFallFlyingTicks() > 4;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}

		if (entity.canPerformActions() || !(entity.getActTick() < entity.getAnimDelay())) {
			float pitch = headPitch * ((float) Math.PI / 180F);
			leftHead.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			rightHead.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			if (headPitch < 0) {
				leftHead.xRot += (float) (pitch - (pitch * 0.1));
				rightHead.xRot += (float) (pitch - (pitch * 0.1));
			}
			sunflower.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
			if (headPitch > 0)
				sunflower.xRot = (float) (pitch - (pitch * 0.1));
		}
		if (entity.walkAnimation.speed() > 0.01) {
			sunflower.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			leftHead.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			rightHead.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
		animate(entity.spawnAnim, TwinSunflowerAnimation.spawn, ageInTicks, speed);
		animate(entity.idleAnim, TwinSunflowerAnimation.idle, ageInTicks, speed);
		animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks, speed);
		animate(entity.dyingAnim, TwinSunflowerAnimation.deadOrDown, ageInTicks);
		if (!entity.isMood(IS_DEPRESSED)) animate(entity.actionAnim1, TwinSunflowerAnimation.produceSun, ageInTicks, speed);
		animate(entity.sleepStartAnim, TwinSunflowerAnimation.sleepStart, ageInTicks, speed);
		animate(entity.sleepStopAnim, TwinSunflowerAnimation.sleepStop, ageInTicks, speed);
        animate(entity.sleepIdleAnim, TwinSunflowerAnimation.sleepIdle, ageInTicks);
	}

	@Override
	public void resetPosRot(float partialTicks, T entity) {
		super.resetPosRot(partialTicks, entity);
	}

	@Override
	public @NotNull ModelPart getHead() {
		return sunflower;
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		super.extraAnim(entity, properties);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

	}
}