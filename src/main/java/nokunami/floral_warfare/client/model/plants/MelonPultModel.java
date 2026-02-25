package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.MelonPultAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class MelonPultModel<T extends MelonPult> extends AbstractBaseLeafModel<T> {
	private final ModelPart headBase;
	private final ModelPart head;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart pultArm;
	private final ModelPart pultArmSeg;
	private final ModelPart hand;
	private final ModelPart projectile;
	private final ModelPart melon;

	public MelonPultModel(ModelPart root) {
        super(root);
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		pultArm = headBase.getChild("pultArm");
		pultArmSeg = pultArm.getChild("pultArmSeg");
		hand = pultArmSeg.getChild("hand");
		projectile = hand.getChild("projectile");
		melon = projectile.getChild("melon");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(ModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1.5F, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -8, -4, 12, 8, 8, noDeform), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -4.25F, -4));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, 0, 2, 1, 0, noDeform), PartPose.offset(2.75F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-2, -1, 0, 2, 1, 0, noDeform), PartPose.offset(-2.75F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -3, -4, 4, 3, 4, noDeform), PartPose.offsetAndRotation(0, -8, 1.5F, -1.1781F, 0, 0));
		PartDefinition putlArmSeg1 = pultArm.addOrReplaceChild("pultArmSeg", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -3.999F, -1.5F, 3, 4, 3, noDeform), PartPose.offset(0, -3, -2));
		PartDefinition hand = putlArmSeg1.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(0, 30).addBox(-5, -2, 0, 10, 4, 10, noDeform), PartPose.offsetAndRotation(0, -4, 1.5F, 1.0472F, 0, 0));
		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 1, -0.3491F, 0, 0));
		projectile.addOrReplaceChild("melon", CubeListBuilder.create().texOffs(0, 44).addBox(-4, -6, -4, 8, 12, 8, noDeform), PartPose.offset(0.0F, -6.0F, 4.0F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(40, 0).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, -1.0472F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(40, 9).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, 1.0472F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(40, 18).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, -2.0944F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(40, 27).addBox(-2.5F, -1, -8.5F, 5, 2, 7, noDeform), PartPose.rotation(-0.1309F, 2.0944F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.isPlantAlive()) {
			head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
			head.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
		}
		animate(entity.idleAnim, MelonPultAnimation.idle, ageInTicks);
		animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks);
		animate(entity.dyingAnim, MelonPultAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, MelonPultAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, MelonPultAnimation.pult, ageInTicks);
	}

//	@Override
//	public void resetPosRot(float partialTicks, T entity) {
//		super.resetPosRot(partialTicks, entity);
//		setPart(headBase).pos(0, -1.5, 0);
//		setZero(head);
//		setPart(eyeBrows).pos(0, -4.25, -4);
//		setPart(leftBrow).pos(2.75, 0, -0.25);
//		setPart(rightBrow).pos(-2.75, 0, -0.25);
//		setPart(pultArm).posRot(0, -8, 1.5F, -1.1781F, 0, 0);
//		setPart(pultArmSeg).pos(0, -3, -2);
//		setPart(hand).posRot(0, -4, 1.5F, 1.0472F, 0, 0);
//		setPart(projectile).posRot(0, -2, 1, -0.3491F, 0, 0);
//		setPart(melon).pos(0, -6, 4);
//		setPart(leaf1).rot(-0.1309, -1.0472, 0);
//		setPart(leaf2).rot(-0.1309, 1.0472, 0);
//		setPart(leaf3).rot(-0.1309, -2.0944, 0);
//		setPart(leaf4).rot(-0.1309, 2.0944, 0);
//	}

	@Override
	public @NotNull ModelPart getHead() {
		return head;
	}
}