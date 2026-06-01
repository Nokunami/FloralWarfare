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
import nokunami.floral_warfare.client.animations.BabyMelonPultAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MelonPultModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;

public class BabyMelonPultModel<T extends MelonPult> extends MelonPultModel<T> {

	public BabyMelonPultModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.MELON_PULT_BABY));
	}
	
	public BabyMelonPultModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1.5F, 0));

		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -6, -3, 10, 6, 6), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 12).addBox(-5, -6, -3, 10, 6, 6), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -4.25F, -3));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(-1, 0, 0, 2, 1, 0), PartPose.offset(2.75F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-1, 0, 0, 2, 1, 0), PartPose.offset(-2.75F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(32, 0).addBox(-1.5F, -3, -3, 3, 3, 3), PartPose.offsetAndRotation(0, -6, 1, -1.1781F, 0, 0));
		PartDefinition pultArmSeg = pultArm.addOrReplaceChild("pultArmSeg", CubeListBuilder.create().texOffs(32, 6).addBox(-1, -3.999F, -1, 2, 4, 2), PartPose.offset(0, -3, -1.5F));
		PartDefinition hand = pultArmSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(0, 24).addBox(-4, -1, 0, 8, 3, 8), PartPose.offsetAndRotation(0, -4.25F, 0.75F, 1.0472F, 0, 0));

		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 1, -0.3491F, 0, 0));
		projectile.addOrReplaceChild("melon", CubeListBuilder.create().texOffs(0, 35).addBox(-3, -4, -3, 6, 10, 6), PartPose.offset(0, -6, 3));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(50, 0).addBox(-2.5F, 0, -3.5F, 5, 0, 4), PartPose.offsetAndRotation(2, -0.5F, -1.5F, -0.2182F, -0.9599F, 0));
		leaf1.addOrReplaceChild("leafSeg1", CubeListBuilder.create().texOffs(51, 4).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(50, 7).addBox(-2.5F, 0, -3.5F, 5, 0, 4), PartPose.offsetAndRotation(-2, -0.5F, -1.5F, -0.2182F, 0.9599F, 0));
		leaf2.addOrReplaceChild("leafSeg2", CubeListBuilder.create().texOffs(51, 11).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(50, 14).addBox(-2.5F, 0, -3.5F, 5, 0, 4), PartPose.offsetAndRotation(2, -0.5F, 1.5F, -0.2182F, -2.1817F, 0));
		leaf3.addOrReplaceChild("leafSeg3", CubeListBuilder.create().texOffs(51, 18).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(50, 21).addBox(-2.5F, 0, -3.5F, 5, 0, 4), PartPose.offsetAndRotation(-2, -0.5F, 1.5F, -0.2182F, 2.1817F, 0));
		leaf4.addOrReplaceChild("leafSeg4", CubeListBuilder.create().texOffs(51, 25).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(MelonPult entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.isPlantAlive()) {
			head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			head.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
		}
		animate(entity.spawnAnim, BabyMelonPultAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, BabyMelonPultAnimation.idle, ageInTicks);
		animate(entity.leafAnim, BaseLeafAnimation.leafIdle, ageInTicks);
		animate(entity.sitAnim, BabyMelonPultAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, BabyMelonPultAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, BabyMelonPultAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyMelonPultAnimation.revive, ageInTicks);
		animate(entity.pottedAnim, BabyMelonPultAnimation.potted, ageInTicks);
		animate(entity.actionAnim1, BabyMelonPultAnimation.pult, ageInTicks);
	}
}