package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.MarigoldAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.List;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class MarigoldModel<T extends Marigold> extends AbstractBaseLeafModel<T> {
	protected final ModelPart stem;
	protected final ModelPart stemPart;
	protected final ModelPart neckBase;
	protected final ModelPart head;
	protected final ModelPart headBlink;
	protected final ModelPart eyeBrows;
	protected final ModelPart leftBrow;
	protected final ModelPart rightBrow;
	protected final ModelPart petals;
	protected final ModelPart topPetals;
	protected final ModelPart leftPetals;
	protected final ModelPart rightPetals;
	protected final ModelPart bottomPetals;

	public MarigoldModel(ModelPart root) {
		super(root);
		stem = stemBase.getChild("stem");
		stemPart = stem.getChild("stemPart");
		neckBase = stem.getChild("neckBase");
		head = neckBase.getChild("head");
		headBlink = head.getChild("headBlink");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		petals = head.getChild("petals");
		topPetals = petals.getChild("topPetals");
		leftPetals = petals.getChild("leftPetals");
		rightPetals = petals.getChild("rightPetals");
		bottomPetals = petals.getChild("bottomPetals");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.0873F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 34).addBox(-1, -10, -1, 2, 11, 2), PartPose.ZERO);

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(44, 34).addBox(-1.5F, -3.25F, -1.5F, 3, 3, 3, new CubeDeformation(0.25F)), PartPose.offset(0, -8, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.5F, -2, 9, 9, 2), PartPose.offset(0, -2, -1.25F));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 27).addBox(-4.5F, -4.5F, -2, 9, 9, 2), PartPose.ZERO);
		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));

		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(20, 1).addBox(-2, -1, 0, 2, 1, 0), PartPose.offset(-1.5F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(20, 0).addBox(0, -1, 0, 2, 1, 0), PartPose.offset(1.5F, 0, -0.25F));

		PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0, 0, 1));
		petals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(0, -4.5F, -2, 0.3054F, 0, 0));
		petals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 15).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(4.5F, 0, -2, 0.3054F, 0, 1.5708F));
		petals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 19).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(-4.5F, 0, -2, 0.3054F, 0, -1.5708F));
		petals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 23).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(0, 4.5F, -2, 0.3054F, 0, -3.1416F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}

		if (entity.canPerformActions() || !(entity.getActTick() < entity.getStartAnimDelay())) {
			float pitch = headPitch * Mth.DEG_TO_RAD;
			neckBase.yRot = netHeadYaw * Mth.DEG_TO_RAD;
			if (headPitch < 0)
				neckBase.xRot = (float) (pitch - (pitch * 0.1));
		}
		if (entity.walkAnimation.speed() > 0.01) {
			neckBase.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;
		float i = (float) (entity.getActionSpeed() * speed);
		animate(entity.spawnAnim, MarigoldAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, MarigoldAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, MarigoldAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
		animate(entity.dyingAnim, MarigoldAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, MarigoldAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, MarigoldAnimation.produceCoin, ageInTicks, i);
//		animate(entity.sleepStartAnim, SunflowerAnimation.sleepStart, ageInTicks, i);
//		animate(entity.sleepStopAnim, SunflowerAnimation.sleepStop, ageInTicks, i);
//		animate(entity.sleepIdleAnim, SunflowerAnimation.sleepIdle, ageInTicks);
	}

	@Override public @NotNull ModelPart getHead() { return head; }

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}