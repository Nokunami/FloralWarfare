package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.CattailAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CattailModel<T extends Cattail> extends AbstractBaseLeafModel<T> {
	private final ModelPart neckBase;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart hat;
	private final ModelPart leftEar;
	private final ModelPart rightEar;
	private final ModelPart tail;
	private final ModelPart tailSeg;
	private final ModelPart tailFlowerHead;
	private final ModelPart stinger;

	public CattailModel(ModelPart root) {
        super(root);
		neckBase = stemBase.getChild("neckBase");
		head = neckBase.getChild("head");
		headBlink = head.getChild("headBlink");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		hat = neckBase.getChild("hat");
		leftEar = hat.getChild("leftEar");
		rightEar = hat.getChild("rightEar");
		tail = neckBase.getChild("tail");
		tailSeg = tail.getChild("tailSeg");
		tailFlowerHead = tailSeg.getChild("tailFlowerHead");
		stinger = tailFlowerHead.getChild("stinger");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

//		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -3.5F, 8, 5, 7, noDeform)
//		.texOffs(23, 0).addBox(-2, -3, -4.5F, 4, 3, 1, noDeform), PartPose.offset(0, -2, 0));
//
//		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -5, -9, 9, 5, 9, noDeform), PartPose.offsetAndRotation(0, 0.25F, 3.5F, -0.6109F, 0, 0));
//		hat.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 12).addBox(0, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(1.5F, -5, -4.75F, 0, 0, 0.1745F));
//		hat.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(-1.5F, -5, -4.75F, 0, 0, -0.1745F));
//
//		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -3.5F));
//		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.25F, -1, -0.25F, 3, 1, 1, noDeform).mirror(false), PartPose.offset(2.5F, 1, 0));
//		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(33, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1, noDeform), PartPose.offset(-2.5F, 1, 0));
//
//		PartDefinition tail = head.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, 0, 3.5F, -0.7854F, 0, 0));
//		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create()
//                .texOffs(4, 26).addBox(-0.5F, -7.99F, -1, 1, 8, 1, new CubeDeformation(-0.01F))
//                .texOffs(8, 26).addBox(-1, -8, -1.5F, 2, 6, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -8, 0.5F, 1.3963F, 0, 0));
//		tailSeg.addOrReplaceChild("stinger", CubeListBuilder.create()
//                .texOffs(17, 29).addBox(-1, -2, 0, 2, 2, 0, noDeform)
//                .texOffs(17, 24).addBox(0, -2, -1, 0, 2, 2, noDeform)
//                .texOffs(16, 32).addBox(-0.5F, -1, -0.5F, 1, 2, 1, noDeform), PartPose.offset(0, -8, -0.5F));
//
//        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -0.7854F, 0));
//        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 0.7854F, 0));
//        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -2.3562F, 0));
//        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 2.3562F, 0));

		PartDefinition neckBase = stemBase.addOrReplaceChild("neckBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -6, -3.5F, 9, 6, 8)
				.texOffs(26, 0).addBox(-2.5F, -3, -4.5F, 5, 3, 2), PartPose.offset(0, -1.25F, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 14).addBox(-4.5F, -6, -3.5F, 9, 6, 8), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -6, -3.5F));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.25F, -1, -0.25F, 3, 1, 1).mirror(false), PartPose.offset(2.5F, 1, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1), PartPose.offset(-2.5F, 1, 0));

		PartDefinition hat = neckBase.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 28).addBox(-5, -5, -5, 10, 5, 10), PartPose.offsetAndRotation(0, -4.75F, 0.25F, -0.5236F, 0, 0));
		hat.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 28).addBox(0, -4, -0.5F, 3, 4, 1), PartPose.offsetAndRotation(2.5F, -4.75F, -0.75F, 0.5672F, 0, 0.5236F));
		hat.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 33).addBox(-3, -4, -0.5F, 3, 4, 1), PartPose.offsetAndRotation(-2.5F, -4.75F, -0.75F, 0.5672F, 0, -0.5236F));

		PartDefinition tail = neckBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 50).addBox(-1, -6, -1, 2, 6, 2), PartPose.offsetAndRotation(0, -2.75F, 4.5F, -1.1345F, 0, 0));
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(0, 43).addBox(-0.5F, -5.75F, -0.5F, 1, 6, 1, new CubeDeformation(-0.025F)), PartPose.offsetAndRotation(0, -6, 0, 1.0908F, 0, 0));
		PartDefinition tailFlowerHead = tailSeg.addOrReplaceChild("tailFlowerHead", CubeListBuilder.create().texOffs(8, 43).addBox(-1.5F, -7, -1.5F, 3, 7, 3)
				.texOffs(8, 53).addBox(-1.5F, -7, -1.5F, 3, 7, 3, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0, -5.5F, 0, 0.8727F, 0, 0));
		tailFlowerHead.addOrReplaceChild("stinger", CubeListBuilder.create().texOffs(20, 47).addBox(-2.5F, -4, 0, 5, 4, 0)
				.texOffs(20, 38).addBox(0, -4, -2.5F, 0, 4, 5)
				.texOffs(20, 51).addBox(-0.5F, -2, -0.5F, 1, 2, 1), PartPose.offset(0, -7, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(1.75F, -0.5F, -1.75F, -0.1309F, -0.8727F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(-1.75F, -0.5F, -1.75F, -0.1309F, 0.8727F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 16).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(1.75F, -0.5F, 1.75F, -0.1309F, -2.2689F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 24).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(-1.75F, -0.5F, 1.75F, -0.1309F, 2.2689F, 0));
		
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.isPlantAlive()) {
			neckBase.yRot += netHeadYaw * Mth.DEG_TO_RAD;
			neckBase.xRot += headPitch * Mth.DEG_TO_RAD * 0.5F;
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, CattailAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, CattailAnimation.idle, ageInTicks, i);
		animate(entity.idleAnim, CattailAnimation.idleTail, ageInTicks, i);
		animate(entity.leafAnim, CattailAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, CattailAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, CattailAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, CattailAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, CattailAnimation.revive, ageInTicks);
		animate(entity.pottedAnim, CattailAnimation.potted, ageInTicks);
		animate(entity.actionAnim1, CattailAnimation.shoot, ageInTicks, i);
	}

	@Override public @NotNull ModelPart getHead() { return neckBase; }

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}