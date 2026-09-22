package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.entity.BabyMoonflowerAnimation;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.MoonflowerAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MoonflowerModel;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.Moonflower;

public class BabyMoonflowerModel<T extends Moonflower> extends MoonflowerModel<T> {

	public BabyMoonflowerModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.MOONFLOWER_BABY));
	}
	
	public BabyMoonflowerModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 12).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -1, 0));

		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -5, -2.5F, 5, 5, 5), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 10).addBox(-2.5F, -5, -2.5F, 5, 5, 5), PartPose.ZERO);

		PartDefinition flower = headBase.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(48, 18).addBox(-2, -2, -2, 4, 2, 4), PartPose.offset(0, -4.75F, 0));

		PartDefinition flowerLeaf = flower.addOrReplaceChild("flowerLeaf", CubeListBuilder.create(), PartPose.offset(0, -1.25F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf1", CubeListBuilder.create().texOffs(47, 24).addBox(-1.5F, 0, -6.5F, 3, 0, 5), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, -0.7854F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf2", CubeListBuilder.create().texOffs(53, 24).addBox(-1.5F, 0, -6.5F, 3, 0, 5), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, 0.7854F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf3", CubeListBuilder.create().texOffs(47, 29).addBox(-1.5F, 0, -6.5F, 3, 0, 5), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, -2.3562F, 0));
		flowerLeaf.addOrReplaceChild("flowerLeaf4", CubeListBuilder.create().texOffs(53, 29).addBox(-1.5F, 0, -6.5F, 3, 0, 5), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, 2.3562F, 0));

		PartDefinition flowerPetals = flower.addOrReplaceChild("flowerPetals", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

		PartDefinition petal1 = flowerPetals.addOrReplaceChild("petal1", CubeListBuilder.create().texOffs(0, 20).addBox(-1.5F, -7, 0.25F, 3, 7, 1), PartPose.offsetAndRotation(0, 0, -2, 0.0873F, 0, 0));
		petal1.addOrReplaceChild("petal11", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));

		PartDefinition petal2 = flowerPetals.addOrReplaceChild("petal2", CubeListBuilder.create().texOffs(8, 20).addBox(-1.5F, -7, 0.25F, 3, 7, 1), PartPose.offsetAndRotation(2, 0, 0, 0.0873F, -1.5708F, 0));
		petal2.addOrReplaceChild("petal21", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));

		PartDefinition petal3 = flowerPetals.addOrReplaceChild("petal3", CubeListBuilder.create().texOffs(0, 28).addBox(-1.5F, -7, 0.25F, 3, 7, 1), PartPose.offsetAndRotation(0, 0, 2, 0.0873F, 3.1416F, 0));
		petal3.addOrReplaceChild("petal31", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));

		PartDefinition petal4 = flowerPetals.addOrReplaceChild("petal4", CubeListBuilder.create().texOffs(8, 28).addBox(-1.5F, -7, 0.25F, 3, 7, 1), PartPose.offsetAndRotation(-2, 0, 0, 0.0873F, 1.5708F, 0));
		petal4.addOrReplaceChild("petal41", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -4.5F, 0.25F, 0.2618F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(40, 0).addBox(-1.5F, -3, -2.25F, 3, 3, 3), PartPose.offsetAndRotation(2, -0.5F, -2, -0.0873F, -0.8727F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(52, 0).addBox(-1.5F, -3, -2.25F, 3, 3, 3), PartPose.offsetAndRotation(-2, -0.5F, -2, -0.0873F, 0.8727F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(40, 6).addBox(-1.5F, -3, -2.25F, 3, 3, 3), PartPose.offsetAndRotation(2, -0.5F, 2, -0.0873F, -2.2689F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(52, 6).addBox(-1.5F, -3, -2.25F, 3, 3, 3), PartPose.offsetAndRotation(-2, -0.5F, 2, -0.0873F, 2.2689F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.spawnAnim, MoonflowerAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, MoonflowerAnimation.idle, ageInTicks);
		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
		animate(entity.dyingAnim, BabyMoonflowerAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyMoonflowerAnimation.revive, ageInTicks);
		animate(entity.actionAnim, MoonflowerAnimation.produceSun, ageInTicks);
	}
}