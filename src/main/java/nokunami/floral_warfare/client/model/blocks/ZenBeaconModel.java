package nokunami.floral_warfare.client.model.blocks;// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import nokunami.floral_warfare.client.animations.block.ZenBeaconAnimation;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;

public class ZenBeaconModel<T extends ZenBeaconBlockEntity> extends FWBlockEntityModel<T> {
	private final ModelPart base;
	private final ModelPart baseSeg;
	private final ModelPart flowerBase;
	private final ModelPart stem;
	private final ModelPart stemPart;
	private final ModelPart stemSeg;
	private final ModelPart stemSegPart;
	private final ModelPart flowerHead;
	private final ModelPart petals;
	private final ModelPart petal1;
	private final ModelPart petal11;
	private final ModelPart petal2;
	private final ModelPart petal21;
	private final ModelPart petal3;
	private final ModelPart petal31;
	private final ModelPart petal4;
	private final ModelPart petal41;
	private final ModelPart cornerPetals;
	private final ModelPart cornerPetal1;
	private final ModelPart cornerPetal2;
	private final ModelPart cornerPetal3;
	private final ModelPart cornerPetal4;

	public ZenBeaconModel(ModelPart root) {
        super(root, RenderType::entityCutoutNoCull);
		base = root().getChild("base");
		baseSeg = base.getChild("baseSeg");
		flowerBase = baseSeg.getChild("flowerBase");
		stem = flowerBase.getChild("stem");
		stemPart = stem.getChild("stemPart");
		stemSeg = stem.getChild("stemSeg");
		stemSegPart = stemSeg.getChild("stemSegPart");
		flowerHead = stemSeg.getChild("flowerHead");
		petals = flowerHead.getChild("petals");
		petal1 = petals.getChild("petal1");
		petal11 = petal1.getChild("petal11");
		petal2 = petals.getChild("petal2");
		petal21 = petal2.getChild("petal21");
		petal3 = petals.getChild("petal3");
		petal31 = petal3.getChild("petal31");
		petal4 = petals.getChild("petal4");
		petal41 = petal4.getChild("petal41");
		cornerPetals = flowerHead.getChild("cornerPetals");
		cornerPetal1 = cornerPetals.getChild("cornerPetal1");
		cornerPetal2 = cornerPetals.getChild("cornerPetal2");
		cornerPetal3 = cornerPetals.getChild("cornerPetal3");
		cornerPetal4 = cornerPetals.getChild("cornerPetal4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 36).addBox(-8, 6, -8, 16, 2, 16)
//		.texOffs(0, 20).addBox(-6, 2, -6, 12, 4, 12), PartPose.offset(0, 16, 0));
//
//		PartDefinition flower = base.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(30, 0).addBox(-2, -14, 0, 2, 8, 2), PartPose.offset(1, 8, -1));
//
//		PartDefinition flowerhead = flower.addOrReplaceChild("flowerhead", CubeListBuilder.create().texOffs(0, 3).addBox(-2.5F, -14.5F, -0.5F, 3, 1, 3)
//		.texOffs(12, 5).addBox(-4, -15, -2, 6, 1, 6), PartPose.ZERO);
//
//		PartDefinition petals = flowerhead.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);
//
//		petals.addOrReplaceChild("petalNorth", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-1, -14, -2, 1.1781F, 0, 0));
//		petals.addOrReplaceChild("petalEast", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-4, -14, 1, 1.1781F, 1.5708F, 0));
//		petals.addOrReplaceChild("petalSouth", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-1, -14, 4, 1.1781F, 3.1416F, 0));
//		petals.addOrReplaceChild("petalWest", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(2, -14, 1, 1.1781F, -1.5708F, 0));
//
//		PartDefinition fence = base.addOrReplaceChild("fence", CubeListBuilder.create(), PartPose.ZERO);
//
//		fence.addOrReplaceChild("group7", CubeListBuilder.create()
//				.texOffs(0, 0).mirror().addBox(4, -6, -7, 3, 12, 3).mirror(false)
//				.texOffs(0, 15).addBox(-4, -4, -6, 8, 4, 1), PartPose.ZERO);
//
//		PartDefinition group6 = fence.addOrReplaceChild("group6", CubeListBuilder.create().texOffs(0, 0).addBox(-7, -6, -7, 3, 12, 3), PartPose.ZERO);
//
//		group6.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 15).addBox(-7.5F, -4, -0.5F, 8, 4, 1), PartPose.offsetAndRotation(-5.5F, 0, -3.5F, 0, 1.5708F, 0));
//
//		fence.addOrReplaceChild("group8", CubeListBuilder.create()
//				.texOffs(0, 0).addBox(-7, -6, 4, 3, 12, 3)
//				.texOffs(0, 15).mirror().addBox(-4, -4, 5, 8, 4, 1).mirror(false), PartPose.ZERO);
//
//		PartDefinition group = fence.addOrReplaceChild("group", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(4, -6, 4, 3, 12, 3).mirror(false), PartPose.ZERO);
//		group.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 15).mirror().addBox(-7.5F, -4, -0.5F, 8, 4, 1).mirror(false), PartPose.offsetAndRotation(5.5F, 0, -3.5F, 0, 1.5708F, 0));


		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition base = root.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -2.0F, -9.0F, 18.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition baseSeg = base.addOrReplaceChild("baseSeg", CubeListBuilder.create().texOffs(0, 20).addBox(-8.0F, -12.0F, -8.0F, 16.0F, 10.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition flowerBase = baseSeg.addOrReplaceChild("flowerBase", CubeListBuilder.create().texOffs(0, 46).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition stem = flowerBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 0.0F));

		PartDefinition stemPart = stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(0, 55).addBox(-1.5F, -8.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition stemSeg = stem.addOrReplaceChild("stemSeg", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition stemSegPart = stemSeg.addOrReplaceChild("stemSegPart", CubeListBuilder.create().texOffs(0, 68).addBox(-1.0F, -7.75F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition flowerHead = stemSeg.addOrReplaceChild("flowerHead", CubeListBuilder.create().texOffs(24, 46).addBox(-3.0F, -2.75F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.75F, 0.0F));

		PartDefinition petals = flowerHead.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition petal1 = petals.addOrReplaceChild("petal1", CubeListBuilder.create().texOffs(20, 55).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.75F, -3.0F));

		PartDefinition petal11 = petal1.addOrReplaceChild("petal11", CubeListBuilder.create().texOffs(21, 59).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -4.0F));

		PartDefinition petal2 = petals.addOrReplaceChild("petal2", CubeListBuilder.create().texOffs(20, 55).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -1.75F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition petal21 = petal2.addOrReplaceChild("petal21", CubeListBuilder.create().texOffs(21, 59).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -4.0F));

		PartDefinition petal3 = petals.addOrReplaceChild("petal3", CubeListBuilder.create().texOffs(20, 55).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -1.75F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition petal31 = petal3.addOrReplaceChild("petal31", CubeListBuilder.create().texOffs(21, 59).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -4.0F));

		PartDefinition petal4 = petals.addOrReplaceChild("petal4", CubeListBuilder.create().texOffs(20, 55).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.75F, 3.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition petal41 = petal4.addOrReplaceChild("petal41", CubeListBuilder.create().texOffs(21, 59).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -4.0F));

		PartDefinition cornerPetals = flowerHead.addOrReplaceChild("cornerPetals", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cornerPetal1 = cornerPetals.addOrReplaceChild("cornerPetal1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, -1.75F, -1.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r1 = cornerPetal1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 46).addBox(-1.0F, -3.0F, -3.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cornerPetal2 = cornerPetals.addOrReplaceChild("cornerPetal2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, -1.75F, -1.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r2 = cornerPetal2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 46).addBox(-1.0F, -3.0F, -3.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cornerPetal3 = cornerPetals.addOrReplaceChild("cornerPetal3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, -1.75F, 1.0F, 0.0F, -2.3562F, 0.0F));

		PartDefinition cube_r3 = cornerPetal3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 46).addBox(-1.0F, -3.0F, -3.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cornerPetal4 = cornerPetals.addOrReplaceChild("cornerPetal4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, -1.75F, 1.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition cube_r4 = cornerPetal4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 46).addBox(-1.0F, -3.0F, -3.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T blockEntity, float ageInTicks, float partialTick) {
		root().getAllParts().forEach(ModelPart::resetPose);
		animate(blockEntity.activatedAnim, ZenBeaconAnimation.activated, ageInTicks);
		animate(blockEntity.deactivatedAnim, ZenBeaconAnimation.deactivated, ageInTicks);
		animate(blockEntity.hurtAnim, ZenBeaconAnimation.hurt, ageInTicks);
//		if (!blockEntity.isActive()) {
//			flower.y += 1;
////			flowerhead.y += 1;
//			float rot = (float) Math.toRadians(-60);
//			petalNorth.xRot += rot;
//			petalEast.xRot += rot;
//			petalSouth.xRot += rot;
//			petalWest.xRot += rot;
//		}
	}
}