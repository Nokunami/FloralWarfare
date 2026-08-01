package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.entity.BabyScaredyShroomAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.ScaredyShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;

public class BabyScaredyShroomModel<T extends ScaredyShroom> extends ScaredyShroomModel<T> {

	public BabyScaredyShroomModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SCAREDY_SHROOM_BABY));
	}

	public BabyScaredyShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -8.5F, -2.5F));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 14).addBox(0, -2, 0, 2, 2, 0), PartPose.offsetAndRotation(0.5F, 0, -0.25F, 0, 0, 0.2618F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -2, 0, 2, 2, 0), PartPose.offsetAndRotation(-0.5F, 0, -0.25F, 0, 0, -0.2618F));

		PartDefinition base = head.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -10, -2, 4, 10, 4), PartPose.offset(0, 0, 0));
		base.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(26, 0).addBox(-2, -10, -2, 4, 10, 4), PartPose.offset(0, 0, 0));
		base.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -1, 3, 3, 2), PartPose.offset(0, -4.5F, -2.5F));
		head.addOrReplaceChild("scared", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -4, -2, 4, 4, 4, new CubeDeformation(-0.001F)), PartPose.offset(0, -6, 0));

		PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 28).addBox(-5, -3, -5, 10, 3, 10)
				.texOffs(0, 41).addBox(-3, -2, -4.975F, 6, 2, 8), PartPose.offsetAndRotation(0, -7, 0, -0.2182F, 0, 0));
		cap.addOrReplaceChild("capBase", CubeListBuilder.create().texOffs(0, 14).addBox(-4, -5, -4, 8, 6, 8), PartPose.offsetAndRotation(0, -2.75F, 0, -0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.canPerformActions()) {
			bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
			bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
			cap.xRot += -0.2182F + headPitch * ((float)Math.PI / 180F) * 0.15F;
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, BabyScaredyShroomAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, BabyScaredyShroomAnimation.idle, ageInTicks, i);
		animate(entity.dyingAnim, BabyScaredyShroomAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyScaredyShroomAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, BabyScaredyShroomAnimation.shoot, ageInTicks, i);
		animate(entity.hidingAnim, BabyScaredyShroomAnimation.hideStart, ageInTicks);
		animate(entity.unhideAnim, BabyScaredyShroomAnimation.hideStop, ageInTicks);
		animate(entity.sleepStartAnim, BabyScaredyShroomAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, BabyScaredyShroomAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, BabyScaredyShroomAnimation.sleepIdle, ageInTicks);
	}
}