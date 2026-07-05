package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.BabySnapdragonAnimation;
import nokunami.floral_warfare.client.animations.SnapdragonAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SnapdragonModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import org.jetbrains.annotations.NotNull;

public class BabySnapdragonModel<T extends Snapdragon> extends SnapdragonModel<T> {

	public BabySnapdragonModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SNAPDRAGON_BABY));
	}

	public BabySnapdragonModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
//
//		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(116, 18).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, 0, 0));
//
//		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(120, 23).addBox(-0.5F, -6.75F, -0.5F, 1, 8, 1), PartPose.offsetAndRotation(0, -2, 0, -0.6981F, 0, 0));
//
//		PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(124, 23).addBox(-0.5F, -3.99F, -1, 1, 4, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -6.75F, 0.5F, 1.2217F, 0, 0));
//
//		PartDefinition neckBase = stem2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(112, 32).addBox(-2, -6, -2, 4, 8, 4), PartPose.offset(0, -4, -0.5F));
//		neckBase.addOrReplaceChild("backHorn_r1", CubeListBuilder.create().texOffs(102, 32).addBox(-1, 0, 0, 2, 2, 3), PartPose.offsetAndRotation(0, -3, 2, -0.3927F, 0, 0));
//
//		PartDefinition leaves = neckBase.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.offset(0, 0, 0));
//		leaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(112, 44).addBox(-2, -1, -2, 2, 5, 2), PartPose.offsetAndRotation(2, 2, 2, 0.1309F, 0, -0.2182F));
//		leaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(120, 44).addBox(0, -1, -2, 2, 5, 2), PartPose.offsetAndRotation(-2, 2, 2, 0.1309F, 0, 0.2182F));
//		leaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(112, 51).addBox(-1, -1, -1, 2, 5, 2), PartPose.offsetAndRotation(1, 2, -1, -0.1745F, 0, -0.3491F));
//		leaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create().texOffs(120, 51).addBox(-1, -1, -1, 2, 5, 2), PartPose.offsetAndRotation(-1, 2, -1, -0.1745F, 0, 0.3491F));
//
//		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -10, 8, 9, 10)
//				.texOffs(-10, 23).addBox(-4, 2, -10, 8, 0, 10), PartPose.offsetAndRotation(0, -2, 1, -0.48F, 0, 0));
//
//		head.addOrReplaceChild("rightHorn_r1", CubeListBuilder.create().texOffs(28, 0).addBox(-0.975F, -3, 0, 2, 3, 2)
//				.texOffs(36, 0).addBox(4.975F, -3, 0, 2, 3, 2), PartPose.offsetAndRotation(-3, -5, -2.25F, -0.48F, 0, 0));
//
//		PartDefinition jawWebs = head.addOrReplaceChild("jawWebs", CubeListBuilder.create(), PartPose.offset(0, 3, 2));
//		jawWebs.addOrReplaceChild("leftJawWebs", CubeListBuilder.create().texOffs(58, -6).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(4, -2, -3, 0, 0.3491F, 0));
//		jawWebs.addOrReplaceChild("rightJawWebs", CubeListBuilder.create().texOffs(58, 2).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(-4, -2, -3, 0, -0.3491F, 0));
//
//		head.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(0, 20).addBox(-4, -6, -12, 8, 2, 1), PartPose.offset(0, 3, 1));
//
//		head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(44, 0).addBox(-1, -3, -2, 2, 3, 2)
//				.texOffs(42, 6).addBox(-1, -1, -2, 2, 0, 2)
//				.texOffs(44, 8).addBox(-1, -4, -5, 2, 4, 3)
//				.texOffs(54, 8).addBox(-0.5F, -6, -4, 1, 2, 1), PartPose.offset(0, 3, -10));
//
//		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 33).addBox(-4, -2.01F, -9.01F, 8, 5, 10, new CubeDeformation(0.01F))
//				.texOffs(-10, 48).addBox(-4, -0.01F, -9.01F, 8, 0, 10), PartPose.offset(0, 2, -1));
//		jaw.addOrReplaceChild("jawSeg", CubeListBuilder.create().texOffs(36, 33).addBox(-2, 0, -4, 4, 2, 4)
//				.texOffs(36, 39).addBox(-1, -2, -4, 2, 2, 4, new CubeDeformation(0.01F)), PartPose.offset(0, 0, -9));
//
//		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, -1.0472F, 0));
//		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 6).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, 1.0472F, 0));
//		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 12).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.rotation(-0.2182F, 3.1416F, 0));


		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 24).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.5236F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(116, 30).addBox(-0.5F, -2.75F, -0.5F, 1, 4, 1), PartPose.ZERO);

		PartDefinition stemSeg1 = stem.addOrReplaceChild("stemSeg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2.75F, 0, -0.3927F, 0, 0));
		stemSeg1.addOrReplaceChild("stemSegPart1", CubeListBuilder.create().texOffs(120, 30).addBox(-0.5F, -4.75F, -0.5F, 1, 5, 1, new CubeDeformation(-0.01F)), PartPose.ZERO);

		PartDefinition stemSeg2 = stemSeg1.addOrReplaceChild("stemSeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4.75F, 0, 1.4835F, 0, 0));
		stemSeg2.addOrReplaceChild("stemSegPart2", CubeListBuilder.create().texOffs(124, 30).addBox(-0.5F, -3.75F, -0.5F, 1, 4, 1), PartPose.ZERO);

		PartDefinition neckBase = stemSeg2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(112, 36).addBox(-2, -5.5F, -2, 4, 7, 4), PartPose.offset(0, -2.75F, 0));
		neckBase.addOrReplaceChild("backHorn_r1", CubeListBuilder.create().texOffs(110, 47).addBox(-1, 0, 0, 2, 2, 3), PartPose.offsetAndRotation(0, -4.5F, 2, -0.3927F, 0, 0));

		PartDefinition leaves = neckBase.addOrReplaceChild("neckLeaves", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));
		leaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(120, 47).addBox(-1.5F, -1, -1, 3, 5, 1), PartPose.offsetAndRotation(0, 2, 1.75F, 0.3054F, 0, 0));
		leaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(120, 53).addBox(-1.5F, -1, -1, 3, 5, 1), PartPose.offsetAndRotation(1.5F, 2, 0.25F, 0.3054F, 1.5708F, 0));
		leaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(120, 59).addBox(-1.5F, -1, -1, 3, 5, 1), PartPose.offsetAndRotation(-1.5F, 2, 0.25F, 0.3054F, -1.5708F, 0));

		PartDefinition headJoint = neckBase.addOrReplaceChild("headJoint", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -5.5F, 2, -0.48F, 0, 0));
		PartDefinition head = headJoint.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -2, -8, 8, 7, 8)
				.texOffs(-8, 30).addBox(-4, 4, -8, 8, 0, 8), PartPose.ZERO);
		head.addOrReplaceChild("rightHorn_r1", CubeListBuilder.create().texOffs(32, 5).addBox(-0.975F, -3, 0, 2, 3, 2)
				.texOffs(32, 0).addBox(4.975F, -3, 0, 2, 3, 2), PartPose.offsetAndRotation(-3, -2, -2, -0.48F, 0, 0));

		PartDefinition jawWebs = head.addOrReplaceChild("jawWebs", CubeListBuilder.create(), PartPose.offset(0, 4, 3.5F));
		jawWebs.addOrReplaceChild("leftJawWebs", CubeListBuilder.create().texOffs(52, -6).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(4, -1, -4.5F, 0, 0.3491F, 0));
		jawWebs.addOrReplaceChild("rightJawWebs", CubeListBuilder.create().texOffs(52, 2).addBox(0, -4, 0, 0, 8, 6), PartPose.offsetAndRotation(-4, -1, -4.5F, 0, -0.3491F, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 15).addBox(-4, -2, -8, 8, 7, 8, new CubeDeformation(0.001F)), PartPose.ZERO);

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 38).addBox(-4, -1.01F, -7.01F, 8, 4, 8, new CubeDeformation(0.01F))
				.texOffs(-8, 50).addBox(-4, -0.01F, -7.01F, 8, 0, 8), PartPose.offset(0, 4, -1));
		jaw.addOrReplaceChild("jawSeg", CubeListBuilder.create().texOffs(32, 23).addBox(-3, 0, -2.5F, 6, 2, 3)
				.texOffs(32, 28).addBox(-2, -2, -3.5F, 4, 2, 4, new CubeDeformation(0.01F)), PartPose.offset(0, 0, -7.5F));
		head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(40, 0).addBox(-2, -3, -2, 4, 3, 2)
				.texOffs(38, 5).addBox(-2, -1, -2, 4, 0, 2)
				.texOffs(40, 7).addBox(-2, -4, -4, 4, 4, 2)
				.texOffs(40, 13).addBox(-1, -6, -4, 2, 2, 2), PartPose.offset(0, 5, -8));

		head.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(32, 17).addBox(-4, 0, -1, 8, 1, 1), PartPose.offset(0, 0, -8));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, -0.8727F, 0));
		PartDefinition leaf11 = leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(100, 0).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0.25F, -6, 0.5236F, 0, 0));
		leaf11.addOrReplaceChild("leaf12", CubeListBuilder.create().texOffs(106, 3).addBox(-1.5F, 0, -1, 3, 0, 1), PartPose.offsetAndRotation(0, 0, -3, -1.4835F, 0, 0));
		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 6).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 0.8727F, 0));
		PartDefinition leaf21 = leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(100, 6).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0.25F, -6, 0.5236F, 0, 0));
		leaf21.addOrReplaceChild("leaf22", CubeListBuilder.create().texOffs(106, 9).addBox(-1.5F, 0, -1, 3, 0, 1), PartPose.offsetAndRotation(0, 0, -3, -1.4835F, 0, 0));
		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 12).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, -2.2689F, 0));
		PartDefinition leaf31 = leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(100, 12).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0.25F, -6, 0.5236F, 0, 0));
		leaf31.addOrReplaceChild("leaf32", CubeListBuilder.create().texOffs(106, 15).addBox(-1.5F, 0, -1, 3, 0, 1), PartPose.offsetAndRotation(0, 0, -3, -1.4835F, 0, 0));
		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(108, 18).addBox(-2.5F, -0.75F, -6, 5, 1, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 2.2689F, 0));
		PartDefinition leaf41 = leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(100, 18).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 0.25F, -6, 0.5236F, 0, 0));
		leaf41.addOrReplaceChild("leaf42", CubeListBuilder.create().texOffs(106, 21).addBox(-1.5F, 0, -1, 3, 0, 1), PartPose.offsetAndRotation(0, 0, -3, -1.4835F, 0, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		if (entity.blink) browRidge.y += 1;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}
		if (entity.isPlantAlive()) {
			head.yRot += netHeadYaw * ((float)Math.PI / 180F) / 2;
			head.xRot += headPitch * ((float)Math.PI / 180F);
			neckBase.yRot += netHeadYaw * ((float)Math.PI / 180F) / 2;
		}
//		if (entity.walkAnimation.speed() > 0.01) {
//			head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//			neckBase.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//		}
		animate(entity.spawnAnim, SnapdragonAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, SnapdragonAnimation.idle, ageInTicks);
//		animate(entity.leafAnim, SnapdragonAnimation.leafIdle, ageInTicks);
		animate(entity.sitAnim, SnapdragonAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, SnapdragonAnimation.unsit, ageInTicks);
		animate(entity.dyingAnim, BabySnapdragonAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabySnapdragonAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, SnapdragonAnimation.breath, ageInTicks);
	}
}