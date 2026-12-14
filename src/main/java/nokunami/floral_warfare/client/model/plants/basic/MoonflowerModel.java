package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.6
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
import nokunami.floral_warfare.client.animations.entity.MoonflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.Moonflower;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MoonflowerModel<T extends Moonflower> extends AbstractBaseLeafModel<T> {
	private final ModelPart headBase;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart flower;
	private final ModelPart flowerLeaf;
	private final ModelPart flowerLeaf1;
	private final ModelPart flowerLeaf2;
	private final ModelPart flowerLeaf3;
	private final ModelPart flowerLeaf4;
	private final ModelPart flowerPetals;
	private final ModelPart petal1;
	private final ModelPart petal11;
	private final ModelPart petal2;
	private final ModelPart petal21;
	private final ModelPart petal3;
	private final ModelPart petal31;
	private final ModelPart petal4;
	private final ModelPart petal41;

	public MoonflowerModel(ModelPart root) {
		super(root/*, RenderType::entityTranslucent*/);
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		headBlink = head.getChild("headBlink");
		flower = headBase.getChild("flower");
		flowerLeaf = flower.getChild("flowerLeaf");
		flowerLeaf1 = flowerLeaf.getChild("flowerLeaf1");
		flowerLeaf2 = flowerLeaf.getChild("flowerLeaf2");
		flowerLeaf3 = flowerLeaf.getChild("flowerLeaf3");
		flowerLeaf4 = flowerLeaf.getChild("flowerLeaf4");
		flowerPetals = flower.getChild("flowerPetals");
		petal1 = flowerPetals.getChild("petal1");
		petal11 = petal1.getChild("petal11");
		petal2 = flowerPetals.getChild("petal2");
		petal21 = petal2.getChild("petal21");
		petal3 = flowerPetals.getChild("petal3");
		petal31 = petal3.getChild("petal31");
		petal4 = flowerPetals.getChild("petal4");
		petal41 = petal4.getChild("petal41");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(40, 16).addBox(-3, -2, -3, 6, 2, 6), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1, 0));

		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -7, -3.5F, 7, 7, 7), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 14).addBox(-3.5F, -7, -3.5F, 7, 7, 7), PartPose.ZERO);

		PartDefinition flower = headBase.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(40, 24).addBox(-3, -2, -3, 6, 2, 6), PartPose.offset(0, -6.75F, 0));

		PartDefinition flowerLeaf = flower.addOrReplaceChild("flowerLeaf", CubeListBuilder.create(), PartPose.offset(0, -1.25F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf1", CubeListBuilder.create().texOffs(48, 32).addBox(-2.5F, 0, -7.5F, 5, 0, 6), PartPose.rotation(0.1745F, -0.7854F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf2", CubeListBuilder.create().texOffs(48, 38).addBox(-2.5F, 0, -7.5F, 5, 0, 6), PartPose.rotation(0.1745F, 0.7854F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf3", CubeListBuilder.create().texOffs(48, 44).addBox(-2.5F, 0, -7.5F, 5, 0, 6), PartPose.rotation(0.1745F, -2.3562F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf4", CubeListBuilder.create().texOffs(48, 50).addBox(-2.5F, 0, -7.5F, 5, 0, 6), PartPose.rotation(0.1745F, 2.3562F, 0));

		PartDefinition flowerPetals = flower.addOrReplaceChild("flowerPetals", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
		PartDefinition petal1 = flowerPetals.addOrReplaceChild("petal1", CubeListBuilder.create().texOffs(0, 48).addBox(-2, -5, 0, 4, 5, 1), PartPose.offsetAndRotation(0, 0, -2, 0.0873F, 0, 0));
		petal1.addOrReplaceChild("petal11", CubeListBuilder.create().texOffs(0, 32).addBox(-3, -5, -1, 6, 5, 2), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));
		PartDefinition petal2 = flowerPetals.addOrReplaceChild("petal2", CubeListBuilder.create().texOffs(10, 48).addBox(-2, -5, 0, 4, 5, 1), PartPose.offsetAndRotation(2, 0, 0, 0.0873F, -1.5708F, 0));
		petal2.addOrReplaceChild("petal21", CubeListBuilder.create().texOffs(16, 32).addBox(-3, -5, -1, 6, 5, 2), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));
		PartDefinition petal3 = flowerPetals.addOrReplaceChild("petal3", CubeListBuilder.create().texOffs(0, 54).addBox(-2, -5, 0, 4, 5, 1), PartPose.offsetAndRotation(0, 0, 2, 0.0873F, 3.1416F, 0));
		petal3.addOrReplaceChild("petal31", CubeListBuilder.create().texOffs(0, 39).addBox(-3, -5, -1, 6, 5, 2), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));
		PartDefinition petal4 = flowerPetals.addOrReplaceChild("petal4", CubeListBuilder.create().texOffs(10, 54).addBox(-2, -5, 0, 4, 5, 1), PartPose.offsetAndRotation(-2, 0, 0, 0.0873F, 1.5708F, 0));
		petal4.addOrReplaceChild("petal41", CubeListBuilder.create().texOffs(16, 39).addBox(-3, -5, -1, 6, 5, 2), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(28, 0).addBox(-2.5F, -4, -3.25F, 5, 4, 4), PartPose.offsetAndRotation(2, -0.5F, -2, -0.0873F, -0.8727F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(46, 0).addBox(-2.5F, -4, -3.25F, 5, 4, 4), PartPose.offsetAndRotation(-2, -0.5F, -2, -0.0873F, 0.8727F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(28, 8).addBox(-2.5F, -4, -3.25F, 5, 4, 4), PartPose.offsetAndRotation(2, -0.5F, 2, -0.0873F, -2.2689F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(46, 8).addBox(-2.5F, -4, -3.25F, 5, 4, 4), PartPose.offsetAndRotation(-2, -0.5F, 2, -0.0873F, 2.2689F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.canPerformActions()) {
//			float pitch = headPitch * Mth.DEG_TO_RAD;
//			headBase.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.75F;
//			headBase.xRot += -0.0873F + (float) (pitch - (pitch * 0.1));
			headBase.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.75F;
			headBase.yRot = FWModelUtils.setValue(headBase.yRot, netHeadYaw * Mth.DEG_TO_RAD, invert);
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.spawnAnim, MoonflowerAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, MoonflowerAnimation.idle, ageInTicks);
		super.keyFramedAnim(entity, ageInTicks);
		animate(entity.dyingAnim, MoonflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, MoonflowerAnimation.revive, ageInTicks);
		animate(entity.actionAnim, MoonflowerAnimation.produceSun, ageInTicks);
	}

	@Override public @NotNull ModelPart getHead() { return headBase; }

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}