package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.MelonPultAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

public class MelonPultModel<T extends MelonPult> extends AbstractBaseLeafModel<T> {
	protected final ModelPart headBase;
	protected final ModelPart head;
	protected final ModelPart headBlink;
	protected final ModelPart eyeBrows;
	protected final ModelPart leftBrow;
	protected final ModelPart rightBrow;
	protected final ModelPart pultArm;
	protected final ModelPart pultArmSeg;
	protected final ModelPart hand;
	protected final ModelPart projectile;
	protected final ModelPart melon;
	protected final ModelPart leafSeg1;
	protected final ModelPart leafSeg2;
	protected final ModelPart leafSeg3;
	protected final ModelPart leafSeg4;

	public MelonPultModel(ModelPart root) {
        super(root);
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		headBlink = head.getChild("headBlink");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		pultArm = headBase.getChild("pultArm");
		pultArmSeg = pultArm.getChild("pultArmSeg");
		hand = pultArmSeg.getChild("hand");
		projectile = hand.getChild("projectile");
		melon = projectile.getChild("melon");
		leafSeg1 = leaf1.getChild("leafSeg1");
		leafSeg2 = leaf2.getChild("leafSeg2");
		leafSeg3 = leaf3.getChild("leafSeg3");
		leafSeg4 = leaf4.getChild("leafSeg4");
	}

	public static LayerDefinition createBodyLayer() {
		return LayerDefinition.create(createMesh(), 128, 128);
	}

	public static MeshDefinition createMesh() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(104, 32).addBox(-3, -2, -3, 6, 2, 6), PartPose.ZERO);;
		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1.5F, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -8, -4, 12, 8, 8), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 16).addBox(-6, -8, -4, 12, 8, 8), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -4.25F, -4));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -1, 0, 3, 1, 0), PartPose.offset(2.75F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 1).addBox(-3, -1, 0, 3, 1, 0), PartPose.offset(-2.75F, 0, -0.25F));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -3, -4, 4, 3, 4), PartPose.offsetAndRotation(0, -8, 1.5F, -1.1781F, 0, 0));
		PartDefinition putlArmSeg = pultArm.addOrReplaceChild("pultArmSeg", CubeListBuilder.create().texOffs(48, 7).addBox(-1.5F, -3.999F, -1.5F, 3, 4, 3), PartPose.offset(0, -3, -2));
		PartDefinition hand = putlArmSeg.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(48, 16).addBox(-5, -2, 0, 10, 4, 10), PartPose.offsetAndRotation(0, -4, 1.5F, 1.0472F, 0, 0));
		PartDefinition projectile = hand.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 1, -0.3491F, 0, 0));
		projectile.addOrReplaceChild("melon", CubeListBuilder.create().texOffs(0, 32).addBox(-4, -6, -4, 8, 12, 8), PartPose.offset(0, -6, 4));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(110, 0).addBox(-3.5F, 0, -3.5F, 7, 0, 4), PartPose.offsetAndRotation(3, -0.5F, -2.5F, -0.2182F, -0.9599F, 0));
		leaf1.addOrReplaceChild("leafSeg1", CubeListBuilder.create().texOffs(110, 4).addBox(-3.5F, 0, -4, 7, 0, 4), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(110, 8).addBox(-3.5F, 0, -3.5F, 7, 0, 4), PartPose.offsetAndRotation(-3, -0.5F, -2.5F, -0.2182F, 0.9599F, 0));
		leaf2.addOrReplaceChild("leafSeg2", CubeListBuilder.create().texOffs(110, 12).addBox(-3.5F, 0, -4, 7, 0, 4), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(110, 16).addBox(-3.5F, 0, -3.5F, 7, 0, 4), PartPose.offsetAndRotation(3, -0.5F, 2.5F, -0.2182F, -2.1817F, 0));
		leaf3.addOrReplaceChild("leafSeg3", CubeListBuilder.create().texOffs(110, 20).addBox(-3.5F, 0, -4, 7, 0, 4), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));
		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(110, 24).addBox(-3.5F, 0, -3.5F, 7, 0, 4), PartPose.offsetAndRotation(-3, -0.5F, 2.5F, -0.2182F, 2.1817F, 0));
		leaf4.addOrReplaceChild("leafSeg4", CubeListBuilder.create().texOffs(110, 28).addBox(-3.5F, 0, -4, 7, 0, 4), PartPose.offsetAndRotation(0, 0, -3.5F, 0.48F, 0, 0));

		return meshdefinition;
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.isPlantAlive()) {
			head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.75F;
			head.xRot = headPitch * Mth.DEG_TO_RAD * 0.25F;
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.spawnAnim, MelonPultAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, MelonPultAnimation.idle, ageInTicks);
		animate(entity.leafAnim, BaseLeafAnimation.leafIdle, ageInTicks);
		animate(entity.sitAnim, MelonPultAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, MelonPultAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, MelonPultAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, MelonPultAnimation.revive, ageInTicks);
		animate(entity.pottedAnim, MelonPultAnimation.potted, ageInTicks);
		animate(entity.actionAnim1, MelonPultAnimation.pult, ageInTicks);
	}

	@Override public @NotNull ModelPart getHead() { return headBase; }

	@Override public @Nullable List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

	@Override
	protected void walkAnim(T entity, FWModelProperties properties, boolean invert) {
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float fallX = (float) (fall * Math.toRadians(30));

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);

		float s1 = Mth.cos(leafSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float s2 = Mth.sin(leafSwing) * lfsm;
		float s21 = Math.min(0, s2);
		float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
		float s21p = Math.min(0, s2p);

		stemBase.y += -lfsm * 2;
		stemBase.zRot += s2 * 0.2F;
		head.yRot += (Mth.sin(leafSwing / 2) * lfsm) * 0.2F;
		leaf1.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
		leaf2.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
		leaf3.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
		leaf4.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
	}
}