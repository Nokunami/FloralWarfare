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
import nokunami.floral_warfare.client.animations.BabyIceShroomAnimation;
import nokunami.floral_warfare.client.animations.IceShroomAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.IceShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;
import org.jetbrains.annotations.NotNull;

public class BabyIceShroomModel<T extends IceShroom> extends IceShroomModel<T> {

	public BabyIceShroomModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.ICE_SHROOM_BABY));
	}

	public BabyIceShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition iceBase = stemBase.addOrReplaceChild("iceBase", CubeListBuilder.create(), PartPose.ZERO);

		iceBase.addOrReplaceChild("frontLeftPatch", CubeListBuilder.create(), PartPose.ZERO);
		iceBase.addOrReplaceChild("frontRightPatch", CubeListBuilder.create(), PartPose.ZERO);
		iceBase.addOrReplaceChild("backLeftPatch", CubeListBuilder.create(), PartPose.ZERO);
		iceBase.addOrReplaceChild("backRightPatch", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 13).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 8.0F), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 8.0F), PartPose.ZERO);

		PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -1.0F, -6.0F, 12.0F, 1.0F, 12.0F)
		.texOffs(48, 0).addBox(-6.0F, -5.0F, -6.0F, 12.0F, 4.0F, 12.0F)
		.texOffs(48, 16).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 2.0F, 10.0F), PartPose.offset(0.0F, -6.25F, 0.0F));

		cap.addOrReplaceChild("capSeg", CubeListBuilder.create().texOffs(48, 39).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 3.0F, 8.0F)
		.texOffs(48, 28).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 3.0F, 8.0F), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions()) {
			stemBase.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
			stemBase.xRot += (headPitch * ((float)Math.PI / 180F) * 0.25F);
			cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
		}
		animate(entity.spawnAnim, BabyIceShroomAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, IceShroomAnimation.idle, ageInTicks);
		animate(entity.sitAnim, IceShroomAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, IceShroomAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, BabyIceShroomAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyIceShroomAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, IceShroomAnimation.explode, ageInTicks);
//        animate(entity.actionAnim2, IceShroomAnimation.attack, ageInTicks);
		animate(entity.sleepStartAnim, IceShroomAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, IceShroomAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, IceShroomAnimation.sleepIdle, ageInTicks);
	}
}