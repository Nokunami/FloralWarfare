package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.CabbagePultAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CabbagePultModel<T extends CabbagePult> extends AbstractBaseLeafModel<T> {
	private final ModelPart stemBase;
	private final ModelPart headBase;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart pultArm;
	private final ModelPart armLeaf;
	private final ModelPart armSeg;
	private final ModelPart hand;
	private final ModelPart projectile;
	private final List<ModelPart> leaves;

	public CabbagePultModel(ModelPart root) {
        super(root);
		stemBase = bone.getChild("stemBase");
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		headBlink = head.getChild("headBlink");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		pultArm = headBase.getChild("pultArm");
		armLeaf = pultArm.getChild("armLeaf");
		armSeg = pultArm.getChild("armSeg");
		hand = armSeg.getChild("hand");
		projectile = hand.getChild("projectile");
		leaves = ImmutableList.of(leaf1, leaf2, leaf3, leaf4);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(40, 28).addBox(-3, -1, -3, 6, 1, 6), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 39).addBox(-4, -8, -4, 8, 8, 8), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -4));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(-0.25F, -1, -0.25F, 3, 1, 0), PartPose.offset(1, 1, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-2.75F, -1, -0.25F, 3, 1, 0), PartPose.offset(-1, 1, 0));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 16).addBox(-0.5F, -6.383F, -0.5F, 1, 8, 1), PartPose.offsetAndRotation(0, -7.5F, 0, -0.8727F, 0, 0));
		pultArm.addOrReplaceChild("armLeaf", CubeListBuilder.create().texOffs(4, 20).addBox(0, -3.5F, -1.5F, 0, 4, 3), PartPose.offsetAndRotation(0, -4.5F, -0.5F, 1.5708F, -0.6109F, -0.2618F));

		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create().texOffs(4, 16).addBox(-0.5F, -6, -0.51F, 1, 6, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -6.375F, 0.01F, -1.1781F, 0, 0));
		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(10, 16).addBox(-4, -7.5F, -0.75F, 8, 8, 3), PartPose.offsetAndRotation(0, -4.125F, -0.51F, 0.5672F, 0, 0));
		hand.addOrReplaceChild("projectile", CubeListBuilder.create().texOffs(0, 27).addBox(-3, -4.5F, -3, 6, 6, 6), PartPose.offsetAndRotation(0, -3.5F, -0.75F, 1.3963F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(39, 0).addBox(-4.5F, 0, -6, 9, 0, 7), PartPose.offsetAndRotation(0, -0.5F, -3, -0.2182F, 0.0873F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(39, 7).addBox(-4.5F, 0, -6, 9, 0, 7), PartPose.offsetAndRotation(-3, -0.5F, 0, -0.2182F, 1.6581F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(39, 14).addBox(-4.5F, 0, -6, 9, 0, 7), PartPose.offsetAndRotation(3, -0.5F, 0, -0.2182F, -1.4835F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(39, 21).addBox(-4.5F, 0, -6, 9, 0, 7), PartPose.offsetAndRotation(0, -0.5F, 3, -0.2182F, -3.0543F, 0));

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
		if (entity.isPlantAlive()) {
			head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			head.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
		}
//        if (entity.walkAnimation.speed() > 0.01) {
//            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//        }
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, CabbagePultAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, CabbagePultAnimation.idle, ageInTicks, i);
		animate(entity.idleAnim, CabbagePultAnimation.armLeafIdle, ageInTicks, i);
		animate(entity.leafAnim, CabbagePultAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, CabbagePultAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, CabbagePultAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, CabbagePultAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, CabbagePultAnimation.revive, ageInTicks);
		animate(entity.pottedAnim, CabbagePultAnimation.potted, ageInTicks);
		animate(entity.actionAnim1, CabbagePultAnimation.pult, ageInTicks, i);
	}

	@Override public @NotNull ModelPart getHead() { return headBase; }

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float wRot1 = (float) ((Math.max(0, Math.sin(leafSwing)) + Math.max(0, Math.sin(leafSwing))) * leafSwingAmount * 2);
		final double max = Math.max(0, Math.sin(leafSwing + Mth.PI));
		float wRot2 = (float) ((max + max) * leafSwingAmount * 2);
		float wRot3 = (float) (Math.cos(-leafSwing) * leafSwingAmount * 0.2);
		float squish = (float) (Math.cos(leafSwing) * leafSwingAmount * 0.25);

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);

		bone.y -= wRot1;
		bone.z -= wRot2;
		bone.yScale -= squish;
		stemBase.xRot += wRot3;

		leaves.forEach(p -> p.xRot -= squish);
	}

	@Override public @Nullable List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}