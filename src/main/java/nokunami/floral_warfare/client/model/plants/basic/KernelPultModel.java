package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.KernelPultAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class KernelPultModel<T extends KernelPult> extends AbstractBaseLeafModel<T> {
	private final ModelPart headBase;
	private final ModelPart head;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart pultArm;
	private final ModelPart armSeg;
	private final ModelPart hand;
	private final ModelPart projectile;
	private final ModelPart kernel;
	private final ModelPart butter;
	private final ModelPart leafSeg1;
	private final ModelPart leafSeg2;
	private final ModelPart leafSeg3;
	private final ModelPart leafSeg4;
	private final List<ModelPart> leaves;

	public KernelPultModel(ModelPart root) {
		super(root);
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		pultArm = headBase.getChild("pultArm");
		armSeg = pultArm.getChild("armSeg");
		hand = armSeg.getChild("hand");
		projectile = hand.getChild("projectile");
		kernel = projectile.getChild("kernel");
		butter = projectile.getChild("butter");
		leafSeg1 = leaf1.getChild("leafSeg1");
		leafSeg2 = leaf2.getChild("leafSeg2");
		leafSeg3 = leaf3.getChild("leafSeg3");
		leafSeg4 = leaf4.getChild("leafSeg4");
		leaves = ImmutableList.of(leaf1, leafSeg1, leaf2, leafSeg2, leaf3, leafSeg3, leaf4, leafSeg4);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(32, 28).addBox(-4, -1, -4, 8, 1, 8, noDeform), PartPose.ZERO);
//
//		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));
//		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -10, -3.5F, 7, 10, 7, noDeform), PartPose.ZERO);
//
//		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -7, -3.5F));
//		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, -0.25F, 3, 2, 0, noDeform), PartPose.offset(0.5F, 0, -0.25F));
//		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 2).addBox(-3, -1, -0.25F, 3, 2, 0, noDeform), PartPose.offset(-0.5F, 0, -0.25F));
//		
//		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 32).addBox(-0.5F, -6.383F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, -9.5F, 0, -0.8727F, 0, 0));
//		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create().texOffs(4, 32).addBox(-0.5F, -6, -0.01F, 1, 6, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -6.375F, -0.49F, -1.1781F, 0, 0));
//		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(8, 32).addBox(-3.5F, -7, -0.75F, 7, 7, 3, noDeform), PartPose.offsetAndRotation(0, -4.125F, 0.49F, 0.5672F, 0, 0));
//
//		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -3.5F, -0.75F, 1.3963F, 0, 0));
//		projectile.addOrReplaceChild("kernel", CubeListBuilder.create().texOffs(0, 42).addBox(-1, -1.5F, -1, 2, 2, 2, noDeform), PartPose.ZERO);
//		projectile.addOrReplaceChild("butter", CubeListBuilder.create().texOffs(8, 42).addBox(-3.5F, -7.5F, -1.75F, 7, 9, 4, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0, -0.5F, -0.25F, 0, -0.7854F, 0));
//
//		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-3.5F, -4, -3, 7, 4, 3, noDeform), PartPose.offsetAndRotation(0, 0, -4, 0.8727F, 0, 0));
//		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-3.5F, -4, -3, 7, 4, 3, noDeform), PartPose.offsetAndRotation(4, 0, 0, 0.8727F, -1.5708F, 0));
//		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-3.5F, -4, -3, 7, 4, 3, noDeform), PartPose.offsetAndRotation(-4, 0, 0, 0.8727F, 1.5708F, 0));
//		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-3.5F, -4, -3, 7, 4, 3, noDeform), PartPose.offsetAndRotation(0, 0, 3.5F, 0.8727F, 3.1416F, 0));
		
		PartDefinition bone = partdefinition.getChild("bone").addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(32, 20).addBox(-4, -1, -4, 8, 1, 8), PartPose.ZERO);
		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -10, -3.5F, 7, 10, 7), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -7, -3.5F));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, -0.25F, 3, 2, 0), PartPose.offset(0.5F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 2).addBox(-3, -1, -0.25F, 3, 2, 0), PartPose.offset(-0.5F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 32).addBox(-0.5F, -6.383F, -0.5F, 1, 8, 1), PartPose.offsetAndRotation(0, -9.5F, 0, -0.8727F, 0, 0));
		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create().texOffs(4, 32).addBox(-0.5F, -6, -0.51F, 1, 6, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -6.375F, 0.01F, -1.1781F, 0, 0));
		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(8, 32).addBox(-3.5F, -7, -0.75F, 7, 7, 3), PartPose.offsetAndRotation(0, -4.125F, -0.01F, 0.5672F, 0, 0));

		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -3.5F, -0.75F, 1.3963F, 0, 0));
		projectile.addOrReplaceChild("kernel", CubeListBuilder.create().texOffs(0, 42).addBox(-1, -1.5F, -1, 2, 2, 2), PartPose.ZERO);
		projectile.addOrReplaceChild("butter", CubeListBuilder.create().texOffs(8, 42).addBox(-3.5F, -7.5F, -1.75F, 7, 9, 4, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0, -0.5F, -0.25F, 0, -0.7854F, 0));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(46, 0).addBox(-3.5F, -3, -2, 7, 3, 2), PartPose.offsetAndRotation(0, -1, -3.5F, 1.0036F, 0, 0));
		leaf1.addOrReplaceChild("leafSeg1", CubeListBuilder.create().texOffs(29, 0).addBox(-3.5F, 0, -3, 7, 0, 3)
				.texOffs(32, 3).addBox(-2.5F, -1, -3, 5, 1, 1), PartPose.offsetAndRotation(0, -3, -2, -1.1781F, 0, 0));

		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(46, 5).addBox(-3.5F, -3, -2, 7, 3, 2), PartPose.offsetAndRotation(3.5F, -1, 0, 1.0036F, -1.5708F, 0));
		leaf2.addOrReplaceChild("leafSeg2", CubeListBuilder.create().texOffs(29, 5).addBox(-3.5F, 0, -3, 7, 0, 3)
				.texOffs(32, 8).addBox(-2.5F, -1, -3, 5, 1, 1), PartPose.offsetAndRotation(0, -3, -2, -1.1781F, 0, 0));

		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(46, 10).addBox(-3.5F, -3, -2, 7, 3, 2), PartPose.offsetAndRotation(-3.5F, -1, 0, 1.0036F, 1.5708F, 0));
		leaf3.addOrReplaceChild("leafSeg3", CubeListBuilder.create().texOffs(29, 10).addBox(-3.5F, 0, -3, 7, 0, 3)
				.texOffs(32, 13).addBox(-2.5F, -1, -3, 5, 1, 1), PartPose.offsetAndRotation(0, -3, -2, -1.1781F, 0, 0));

		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(46, 15).addBox(-3.5F, -3, -2, 7, 3, 2), PartPose.offsetAndRotation(0, -1, 3.5F, 1.0036F, 3.1416F, 0));
		leaf4.addOrReplaceChild("leafSeg4", CubeListBuilder.create().texOffs(29, 15).addBox(-3.5F, 0, -3, 7, 0, 3)
				.texOffs(32, 18).addBox(-2.5F, -1, -3, 5, 1, 1), PartPose.offsetAndRotation(0, -3, -2, -1.1781F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		kernel.visible = entity.getButterAmount() <= 0;
		butter.visible = entity.getButterAmount() > 0;
		if (entity.isPlantAlive()) {
			head.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.75F;
			head.xRot += headPitch * Mth.DEG_TO_RAD * 0.25F;
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, KernelPultAnimation.spawn, ageInTicks);
		animate(entity.pottedAnim, KernelPultAnimation.potted, ageInTicks);
		animate(entity.idleAnim, KernelPultAnimation.idle, ageInTicks, i);
		animate(entity.sitAnim, KernelPultAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, KernelPultAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, KernelPultAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, KernelPultAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, entity.getButterAmount() > 0 ? KernelPultAnimation.pultButter : KernelPultAnimation.pult, ageInTicks, i);
	}

	@Override public @NotNull ModelPart getHead() { return headBase; }

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float wRot1 = (float) ((Math.max(0, Math.sin(limbSwing)) + Math.max(0, Math.sin(limbSwing))) * limbSwingAmount * 2);
		final double max = Math.max(0, Math.sin(limbSwing + Mth.PI));
		float wRot2 = (float) ((max + max) * limbSwingAmount * 2);
		float wRot3 = (float) (Math.cos(-limbSwing) * limbSwingAmount * 0.2);
		float squish = (float) (Math.cos(limbSwing) * limbSwingAmount * 0.25);

		bone.y -= wRot1;
		bone.z -= wRot2;
		bone.yScale -= squish;
		stemBase.xRot += wRot3;
		leaves.forEach(p -> p.xRot -= squish);
	}
}