package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BabySunflowerAnimation;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.SunflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class BabySunflowerModel<T extends Sunflower> extends SunflowerModel<T> {

	public BabySunflowerModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SUNFLOWER_BABY));
	}

	public BabySunflowerModel(ModelPart modelPart) { super(modelPart); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMeshBaby(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -6, -0.5F, 1, 7, 1), PartPose.offset(0, -0.25F, 0));

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(52, 25).addBox(-1, -2, -1, 2, 2, 2), PartPose.offset(0, -4.5F, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.offset(0, -1, -1));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 21).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.ZERO);
		head.addOrReplaceChild("headAlt", CubeListBuilder.create().texOffs(0, 30).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.ZERO);

		PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0, -1.5F, 0));
		
		petals.addOrReplaceChild("petalsTop", CubeListBuilder.create().texOffs(0, 9).addBox(-5.5F, -2, 0, 11, 3, 0), PartPose.offsetAndRotation(0, -3, -1, 0.3491F, 0, 0));
		petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -2, 0, 9, 3, 0), PartPose.offsetAndRotation(4.5F, 0.5F, -1, 0.3491F, 0, 1.5708F));
		petals.addOrReplaceChild("petalsRight", CubeListBuilder.create().texOffs(0, 15).addBox(-4.5F, -2, 0, 9, 3, 0), PartPose.offsetAndRotation(-4.5F, 0.5F, -1, 0.3491F, 0, -1.5708F));
		petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create().texOffs(0, 18).addBox(-5.5F, -2, 0, 11, 3, 0), PartPose.offsetAndRotation(0, 4, -1, 0.3491F, 0, -3.1416F));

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
			head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.75F;
			if (headPitch < 0)
				head.xRot = (float) (pitch - (pitch * 0.1));
			stem.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.25F;
			if (headPitch > 0)
				stem.xRot = (float) (pitch - (pitch * 0.1));
		}
		if (entity.walkAnimation.speed() > 0.01) {
			stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
//		float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;
		float speed = 1.25F;
		float i = (float) (entity.getActionSpeed() * speed);
		animate(entity.spawnAnim, SunflowerAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, SunflowerAnimation.idle, ageInTicks, i);
		animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks, i);
		animate(entity.dyingAnim, BabySunflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabySunflowerAnimation.revive, ageInTicks);
		animate(entity.sleepStartAnim, SunflowerAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, SunflowerAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, SunflowerAnimation.sleepIdle, ageInTicks);
	}
}