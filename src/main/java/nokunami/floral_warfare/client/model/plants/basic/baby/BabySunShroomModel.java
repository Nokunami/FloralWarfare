package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.BabySunShroomAnimation;
import nokunami.floral_warfare.client.animations.SunShroomAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SunShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;

public class BabySunShroomModel<T extends SunShroom> extends SunShroomModel<T> {

	public BabySunShroomModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SUN_SHROOM_BABY));
	}

	public BabySunShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition boneBig = stemBase.addOrReplaceChild("boneBig", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition headBig = boneBig.addOrReplaceChild("headBig", CubeListBuilder.create(), PartPose.ZERO);
		headBig.addOrReplaceChild("headBlinkBig", CubeListBuilder.create(), PartPose.ZERO);
		boneBig.addOrReplaceChild("capBig", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition boneSmall = stemBase.addOrReplaceChild("boneSmall", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition headSmall = boneSmall.addOrReplaceChild("headSmall", CubeListBuilder.create().texOffs(0, 11).addBox(-2, -4, -2, 4, 4, 4), PartPose.ZERO);
		headSmall.addOrReplaceChild("headBlinkSmall", CubeListBuilder.create().texOffs(16, 11).addBox(-2, -4, -2, 4, 4, 4), PartPose.ZERO);
		boneSmall.addOrReplaceChild("capSmall", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -4, -3.5F, 7, 4, 7), PartPose.offset(0, -3.5F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions()) {
			if (entity.isGrown()) {
				capBig.xRot += headPitch * ((float) Math.PI / 180F) * 0.15F;
				boneBig.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
				boneBig.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
			} else {
				capSmall.xRot += headPitch * ((float) Math.PI / 180F) * 0.15F;
				boneSmall.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
				boneSmall.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
			}
		}
		int i = (int) entity.getActionSpeed();
		animate(entity.spawnAnim, BabySunShroomAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, SunShroomAnimation.idle, ageInTicks, (!entity.isGrown() ? 1.67F : 1) * i);
		animate(entity.dyingAnim, BabySunShroomAnimation.deadOrDown, ageInTicks, i);
		animate(entity.reviveAnim, BabySunShroomAnimation.revive, ageInTicks, i);
		animate(entity.actionAnim1, SunShroomAnimation.produceSun, ageInTicks, i);
//		animate(entity.actionAnim2, SunShroomAnimation.small, ageInTicks, i);
//		animate(entity.actionAnim3, SunShroomAnimation.growUp, ageInTicks, i);
		animate(entity.sleepStartAnim, SunShroomAnimation.sleepStart, ageInTicks, i);
		animate(entity.sleepStopAnim, SunShroomAnimation.sleepStop, ageInTicks, i);
		animate(entity.sleepIdleAnim, SunShroomAnimation.sleepIdle, ageInTicks, i);
	}
}