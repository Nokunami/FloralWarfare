package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.TwinSunflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class TwinSunflowerModel<T extends TwinSunflower> extends AbstractBaseLeafModel<T> {
//	private final ModelPart sunflower;
//	private final ModelPart leftStem;
//	private final ModelPart leftStemPart;
//	private final ModelPart leftStemLeaves;
//	private final ModelPart leftLeftLeaf;
//	private final ModelPart rightLeftLeaf;
//	private final ModelPart leftHead;
//	private final ModelPart leftPetals;
//	private final ModelPart leftPetalsTop;
//	private final ModelPart leftPetalsTopBack;
//	private final ModelPart leftPetalsLeft;
//	private final ModelPart leftPetalsLeftBack;
//	private final ModelPart leftPetalsRight;
//	private final ModelPart leftPetalsRightBack;
//	private final ModelPart leftPetalsBottom;
//	private final ModelPart leftPetalsBottomBack;
//	private final ModelPart rightStem;
//	private final ModelPart rightStemPart;
//	private final ModelPart rightStemLeaves;
//	private final ModelPart leftRightLeaf;
//	private final ModelPart rightRightLeaf;
//	private final ModelPart rightHead;
//	private final ModelPart rightPetals;
//	private final ModelPart rightPetalsTop;
//	private final ModelPart rightPetalsTopBack;
//	private final ModelPart rightPetalsLeft;
//	private final ModelPart rightPetalsLeftBack;
//	private final ModelPart rightPetalsRight;
//	private final ModelPart rightPetalsRightBack;
//	private final ModelPart rightPetalsBottom;
//	private final ModelPart rightPetalsBottomBack;

//	private final ModelPart bone;
//	private final ModelPart stemBase;
	private final ModelPart sunflower;
	private final ModelPart leftStem;
	private final ModelPart leftStemPart;
	private final ModelPart leftStemLeaves;
	private final ModelPart leftLeftLeaf;
	private final ModelPart rightLeftLeaf;
	private final ModelPart leftNeckBase;
	private final ModelPart leftHead;
	private final ModelPart leftHeadBlink;
	private final ModelPart leftHeadAlt;
	private final ModelPart leftPetals;
	private final ModelPart leftPetalsTop;
	private final ModelPart leftPetalsLeft;
	private final ModelPart leftPetalsRight;
	private final ModelPart leftPetalsBottom;
	private final ModelPart rightStem;
	private final ModelPart rightStemPart;
	private final ModelPart rightStemLeaves;
	private final ModelPart leftRightLeaf;
	private final ModelPart rightRightLeaf;
	private final ModelPart rightNeckBase;
	private final ModelPart rightHead;
	private final ModelPart rightHeadBlink;
	private final ModelPart rightHeadAlt;
	private final ModelPart rightPetals;
	private final ModelPart rightPetalsTop;
	private final ModelPart rightPetalsLeft;
	private final ModelPart rightPetalsRight;
	private final ModelPart rightPetalsBottom;
//	private final ModelPart leaf1;
//	private final ModelPart leaf2;
//	private final ModelPart leaf3;
//	private final ModelPart leaf4;

	public TwinSunflowerModel(ModelPart root) {
		super(root);
//		sunflower = stemBase.getChild("sunflower");
//		leftStem = sunflower.getChild("leftStem");
//		leftStemPart = leftStem.getChild("leftStemPart");
//		leftStemLeaves = leftStemPart.getChild("leftStemLeaves");
//		leftLeftLeaf = leftStemLeaves.getChild("leftLeftLeaf");
//		rightLeftLeaf = leftStemLeaves.getChild("rightLeftLeaf");
//		leftHead = leftStem.getChild("leftHead");
//		leftPetals = leftHead.getChild("leftPetals");
//		leftPetalsTop = leftPetals.getChild("leftPetalsTop");
//		leftPetalsTopBack = leftPetalsTop.getChild("leftPetalsTopBack");
//		leftPetalsLeft = leftPetals.getChild("leftPetalsLeft");
//		leftPetalsLeftBack = leftPetalsLeft.getChild("leftPetalsLeftBack");
//		leftPetalsRight = leftPetals.getChild("leftPetalsRight");
//		leftPetalsRightBack = leftPetalsRight.getChild("leftPetalsRightBack");
//		leftPetalsBottom = leftPetals.getChild("leftPetalsBottom");
//		leftPetalsBottomBack = leftPetalsBottom.getChild("leftPetalsBottomBack");
//		rightStem = sunflower.getChild("rightStem");
//		rightStemPart = rightStem.getChild("rightStemPart");
//		rightStemLeaves = rightStemPart.getChild("rightStemLeaves");
//		leftRightLeaf = rightStemLeaves.getChild("leftRightLeaf");
//		rightRightLeaf = rightStemLeaves.getChild("rightRightLeaf");
//		rightHead = rightStem.getChild("rightHead");
//		rightPetals = rightHead.getChild("rightPetals");
//		rightPetalsTop = rightPetals.getChild("rightPetalsTop");
//		rightPetalsTopBack = rightPetalsTop.getChild("rightPetalsTopBack");
//		rightPetalsLeft = rightPetals.getChild("rightPetalsLeft");
//		rightPetalsLeftBack = rightPetalsLeft.getChild("rightPetalsLeftBack");
//		rightPetalsRight = rightPetals.getChild("rightPetalsRight");
//		rightPetalsRightBack = rightPetalsRight.getChild("rightPetalsRightBack");
//		rightPetalsBottom = rightPetals.getChild("rightPetalsBottom");
//		rightPetalsBottomBack = rightPetalsBottom.getChild("rightPetalsBottomBack");

		sunflower = stemBase.getChild("sunflower");
		leftStem = sunflower.getChild("leftStem");
		leftStemPart = leftStem.getChild("leftStemPart");
		leftStemLeaves = leftStemPart.getChild("leftStemLeaves");
		leftLeftLeaf = leftStemLeaves.getChild("leftLeftLeaf");
		rightLeftLeaf = leftStemLeaves.getChild("rightLeftLeaf");
		leftNeckBase = leftStem.getChild("leftNeckBase");
		leftHead = leftNeckBase.getChild("leftHead");
		leftHeadBlink = leftHead.getChild("leftHeadBlink");
		leftHeadAlt = leftHead.getChild("leftHeadAlt");
		leftPetals = leftHead.getChild("leftPetals");
		leftPetalsTop = leftPetals.getChild("leftPetalsTop");
		leftPetalsLeft = leftPetals.getChild("leftPetalsLeft");
		leftPetalsRight = leftPetals.getChild("leftPetalsRight");
		leftPetalsBottom = leftPetals.getChild("leftPetalsBottom");
		rightStem = sunflower.getChild("rightStem");
		rightStemPart = rightStem.getChild("rightStemPart");
		rightStemLeaves = rightStemPart.getChild("rightStemLeaves");
		leftRightLeaf = rightStemLeaves.getChild("leftRightLeaf");
		rightRightLeaf = rightStemLeaves.getChild("rightRightLeaf");
		rightNeckBase = rightStem.getChild("rightNeckBase");
		rightHead = rightNeckBase.getChild("rightHead");
		rightHeadBlink = rightHead.getChild("rightHeadBlink");
		rightHeadAlt = rightHead.getChild("rightHeadAlt");
		rightPetals = rightHead.getChild("rightPetals");
		rightPetalsTop = rightPetals.getChild("rightPetalsTop");
		rightPetalsLeft = rightPetals.getChild("rightPetalsLeft");
		rightPetalsRight = rightPetals.getChild("rightPetalsRight");
		rightPetalsBottom = rightPetals.getChild("rightPetalsBottom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
//		
//		PartDefinition sunflower = stemBase.addOrReplaceChild("sunflower", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
//
//		PartDefinition leftStem = sunflower.addOrReplaceChild("leftStem", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 0, 0.5F, -0.2182F, 0, 0.4363F));
//
//		PartDefinition leftStemPart = leftStem.addOrReplaceChild("leftStemPart", CubeListBuilder.create().texOffs(60, 34).addBox(-0.5F, -12, -0.5F, 1, 13, 1, noDeform), PartPose.ZERO);
//
//		PartDefinition leftStemLeaves = leftStemPart.addOrReplaceChild("leftStemLeaves", CubeListBuilder.create(), PartPose.offset(0, -5, 0));
//		leftStemLeaves.addOrReplaceChild("leftLeftLeaf", CubeListBuilder.create().texOffs(48, 34).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, 1.5708F, 0));
//		leftStemLeaves.addOrReplaceChild("rightLeftLeaf", CubeListBuilder.create().texOffs(48, 38).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, -1.5708F, 0));
//
//		PartDefinition leftHead = leftStem.addOrReplaceChild("leftHead", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -3.5F, -2, 8, 7, 2, noDeform), PartPose.offsetAndRotation(0, -12, -0.25F, 0.0436F, 0, -0.3054F));
//
//		PartDefinition leftPetals = leftHead.addOrReplaceChild("leftPetals", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));
//
//		PartDefinition leftPetalsTop = leftPetals.addOrReplaceChild("leftPetalsTop", CubeListBuilder.create().texOffs(0, 9).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, -4, -1, 0.1745F, 0, 0));
//		leftPetalsTop.addOrReplaceChild("leftPetalsTopBack", CubeListBuilder.create().texOffs(20, 9).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition leftPetalsLeft = leftPetals.addOrReplaceChild("leftPetalsLeft", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(4, -0.5F, -1, 0.1745F, 0, 1.5708F));
//		leftPetalsLeft.addOrReplaceChild("leftPetalsLeftBack", CubeListBuilder.create().texOffs(20, 12).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition leftPetalsRight = leftPetals.addOrReplaceChild("leftPetalsRight", CubeListBuilder.create().texOffs(0, 15).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(-4, -0.5F, -1, 0.1745F, 0, -1.5708F));
//		leftPetalsRight.addOrReplaceChild("leftPetalsRightBack", CubeListBuilder.create().texOffs(20, 15).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition leftPetalsBottom = leftPetals.addOrReplaceChild("leftPetalsBottom", CubeListBuilder.create().texOffs(0, 18).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, 3, -1, 0.1745F, 0, -3.1416F));
//
//		leftPetalsBottom.addOrReplaceChild("leftPetalsBottomBack", CubeListBuilder.create().texOffs(20, 18).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition rightStem = sunflower.addOrReplaceChild("rightStem", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0, -0.5F, 0.1309F, 0, -0.5672F));
//
//		PartDefinition rightStemPart = rightStem.addOrReplaceChild("rightStemPart", CubeListBuilder.create().texOffs(60, 49).addBox(-0.5F, -9, -0.5F, 1, 10, 1, noDeform), PartPose.ZERO);
//
//		PartDefinition rightStemLeaves = rightStemPart.addOrReplaceChild("rightStemLeaves", CubeListBuilder.create(), PartPose.offset(0, -3, 0));
//		rightStemLeaves.addOrReplaceChild("leftRightLeaf", CubeListBuilder.create().texOffs(48, 49).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, 1.5708F, 0));
//		rightStemLeaves.addOrReplaceChild("rightRightLeaf", CubeListBuilder.create().texOffs(48, 53).addBox(-1.5F, -1, 0.5F, 3, 1, 3, noDeform), PartPose.rotation(-0.3927F, -1.5708F, 0));
//
//		PartDefinition rightHead = rightStem.addOrReplaceChild("rightHead", CubeListBuilder.create().texOffs(0, 21).addBox(-4, -3.5F, -2, 8, 7, 2, noDeform), PartPose.offsetAndRotation(0, -9, -0.25F, -0.0873F, 0, 0.4363F));
//
//		PartDefinition rightPetals = rightHead.addOrReplaceChild("rightPetals", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));
//
//		PartDefinition rightPetalsTop = rightPetals.addOrReplaceChild("rightPetalsTop", CubeListBuilder.create().texOffs(0, 30).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, -4, -1, 0.1745F, 0, 0));
//		rightPetalsTop.addOrReplaceChild("rightPetalsTopBack", CubeListBuilder.create().texOffs(20, 30).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition rightPetalsLeft = rightPetals.addOrReplaceChild("rightPetalsLeft", CubeListBuilder.create().texOffs(0, 33).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(4, -0.5F, -1, 0.1745F, 0, 1.5708F));
//		rightPetalsLeft.addOrReplaceChild("rightPetalsLeftBack", CubeListBuilder.create().texOffs(20, 33).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition rightPetalsRight = rightPetals.addOrReplaceChild("rightPetalsRight", CubeListBuilder.create().texOffs(0, 36).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.offsetAndRotation(-4, -0.5F, -1, 0.1745F, 0, -1.5708F));
//		rightPetalsRight.addOrReplaceChild("rightPetalsRightBack", CubeListBuilder.create().texOffs(20, 36).addBox(-4.5F, -2, 0, 9, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));
//
//		PartDefinition rightPetalsBottom = rightPetals.addOrReplaceChild("rightPetalsBottom", CubeListBuilder.create().texOffs(0, 39).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.offsetAndRotation(0, 3, -1, 0.1745F, 0, -3.1416F));
//		rightPetalsBottom.addOrReplaceChild("rightPetalsBottomBack", CubeListBuilder.create().texOffs(20, 39).addBox(-5, -2, 0, 10, 3, 0, noDeform), PartPose.rotation(-0.2182F, 0, 0));

		PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(44, 28).addBox(-2.5F, -2, -2.5F, 5, 2, 5), PartPose.ZERO);
		PartDefinition sunflower = stemBase.addOrReplaceChild("sunflower", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

		PartDefinition leftStem = sunflower.addOrReplaceChild("leftStem", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 0, 0.5F, -0.1309F, 0, 0.48F));
		PartDefinition leftStemPart = leftStem.addOrReplaceChild("leftStemPart", CubeListBuilder.create().texOffs(60, 35).addBox(-0.5F, -13, -0.5F, 1, 14, 1), PartPose.ZERO);

		PartDefinition leftStemLeaves = leftStemPart.addOrReplaceChild("leftStemLeaves", CubeListBuilder.create(), PartPose.offset(0, -7.5F, 0));
		leftStemLeaves.addOrReplaceChild("leftLeftLeaf", CubeListBuilder.create().texOffs(0, 25).addBox(-1.5F, -1, 0, 3, 1, 4), PartPose.offsetAndRotation(0.5F, 0, 0, -0.3927F, 1.5708F, 0));
		leftStemLeaves.addOrReplaceChild("rightLeftLeaf", CubeListBuilder.create().texOffs(14, 25).addBox(-1.5F, -1, 0, 3, 1, 4), PartPose.offsetAndRotation(-0.5F, 0, 0, -0.3927F, -1.5708F, 0));
		PartDefinition leftNeckBase = leftStem.addOrReplaceChild("leftNeckBase", CubeListBuilder.create().texOffs(22, 18).addBox(-1.5F, -3, -1.5F, 3, 3, 3), PartPose.offsetAndRotation(0, -11.5F, 0, 0, 0, -0.2618F));

		PartDefinition leftHead = leftNeckBase.addOrReplaceChild("leftHead", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -4.5F, -2, 9, 7, 2), PartPose.offset(0.5F, -1.5F, -1.25F));
		leftHead.addOrReplaceChild("leftHeadBlink", CubeListBuilder.create().texOffs(22, 0).addBox(-5, -4.5F, -2, 9, 7, 2), PartPose.ZERO);
		leftHead.addOrReplaceChild("leftHeadAlt", CubeListBuilder.create().texOffs(22, 9).addBox(-5, -4.5F, -2, 9, 7, 2), PartPose.ZERO);

		PartDefinition leftPetals = leftHead.addOrReplaceChild("leftPetals", CubeListBuilder.create(), PartPose.offset(-0.5F, -1, 0));
		leftPetals.addOrReplaceChild("leftPetalsTop", CubeListBuilder.create().texOffs(0, 9).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(0, -3.5F, -1, 0.3491F, 0, 0));
		leftPetals.addOrReplaceChild("leftPetalsLeft", CubeListBuilder.create().texOffs(0, 13).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(4.5F, 0, -1, 0.3491F, 0, 1.5708F));
		leftPetals.addOrReplaceChild("leftPetalsRight", CubeListBuilder.create().texOffs(0, 17).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(-4.5F, 0, -1, 0.3491F, 0, -1.5708F));
		leftPetals.addOrReplaceChild("leftPetalsBottom", CubeListBuilder.create().texOffs(0, 21).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(0, 3.5F, -1, 0.3491F, 0, -3.1416F));

		PartDefinition rightStem = sunflower.addOrReplaceChild("rightStem", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0, -0.5F, 0, 0, -0.6109F));
		PartDefinition rightStemPart = rightStem.addOrReplaceChild("rightStemPart", CubeListBuilder.create().texOffs(56, 35).addBox(-0.5F, -11, -0.5F, 1, 12, 1, new CubeDeformation(-0.01F)), PartPose.ZERO);

		PartDefinition rightStemLeaves = rightStemPart.addOrReplaceChild("rightStemLeaves", CubeListBuilder.create(), PartPose.offset(0.5F, -5.5F, -0.5F));
		rightStemLeaves.addOrReplaceChild("leftRightLeaf", CubeListBuilder.create().texOffs(0, 55).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(0, 0, 0.5F, -0.3927F, 1.5708F, 0));
		rightStemLeaves.addOrReplaceChild("rightRightLeaf", CubeListBuilder.create().texOffs(12, 55).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(-1, 0, 0.5F, -0.3927F, -1.5708F, 0));

		PartDefinition rightNeckBase = rightStem.addOrReplaceChild("rightNeckBase", CubeListBuilder.create().texOffs(22, 48).addBox(-1.5F, -3, -1.5F, 3, 3, 3), PartPose.offsetAndRotation(0, -9.5F, 0, 0, 0, 0.4363F));
		PartDefinition rightHead = rightNeckBase.addOrReplaceChild("rightHead", CubeListBuilder.create().texOffs(0, 30).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.offset(0, -1.5F, -1.25F));
		rightHead.addOrReplaceChild("rightHeadBlink", CubeListBuilder.create().texOffs(22, 30).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.ZERO);
		rightHead.addOrReplaceChild("rightHeadAlt", CubeListBuilder.create().texOffs(22, 39).addBox(-4.5F, -4.5F, -2, 9, 7, 2), PartPose.ZERO);

		PartDefinition rightPetals = rightHead.addOrReplaceChild("rightPetals", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		rightPetals.addOrReplaceChild("rightPetalsTop", CubeListBuilder.create().texOffs(0, 39).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(0, -3.5F, -1, 0.3491F, 0, 0));
		rightPetals.addOrReplaceChild("rightPetalsLeft", CubeListBuilder.create().texOffs(0, 43).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(4.5F, 0, -1, 0.3491F, 0, 1.5708F));
		rightPetals.addOrReplaceChild("rightPetalsRight", CubeListBuilder.create().texOffs(0, 47).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(-4.5F, 0, -1, 0.3491F, 0, -1.5708F));
		rightPetals.addOrReplaceChild("rightPetalsBottom", CubeListBuilder.create().texOffs(0, 51).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(0, 3.5F, -1, 0.3491F, 0, -3.1416F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2182F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2182F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2182F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2182F, 2.3562F, 0));
		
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

		if (entity.canPerformActions() || !(entity.getActTick() < entity.getStartAnimDelay())) {
			float pitch = headPitch * ((float) Math.PI / 180F);
			leftHead.yRot += netHeadYaw * ((float)Math.PI / 180F);
			rightHead.yRot += netHeadYaw * ((float)Math.PI / 180F);
			if (headPitch < 0) {
				leftHead.xRot += (float) (pitch - (pitch * 0.1));
				rightHead.xRot += (float) (pitch - (pitch * 0.1));
			}
//			sunflower.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
//			if (headPitch > 0) sunflower.xRot = (float) (pitch - (pitch * 0.1));
		}
		if (entity.walkAnimation.speed() > 0.01) {
			sunflower.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			leftHead.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
			rightHead.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		super.keyFramedAnim(entity, ageInTicks);
		float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;
		float i = (float) (entity.getActionSpeed() * speed);
		animate(entity.spawnAnim, TwinSunflowerAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, TwinSunflowerAnimation.idleLeft, ageInTicks, i * 0.8F);
		animate(entity.idleAnim, TwinSunflowerAnimation.idleRight, ageInTicks, i * 0.8F);
		animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks, i);
		animate(entity.dyingAnim, TwinSunflowerAnimation.deadOrDown, ageInTicks);
		if (!entity.getMood(IS_DEPRESSED)) animate(entity.actionAnim1, TwinSunflowerAnimation.produceSun, ageInTicks, i);
		animate(entity.sleepStartAnim, TwinSunflowerAnimation.sleepStart, ageInTicks, i);
		animate(entity.sleepStopAnim, TwinSunflowerAnimation.sleepStop, ageInTicks, i);
		animate(entity.sleepIdleAnim, TwinSunflowerAnimation.sleepIdle, ageInTicks);
	}

	@Override public @NotNull ModelPart getHead() { return sunflower; }

//	@Override
//	public void extraAnim(T entity, FWModelProperties properties) {
//		super.extraAnim(entity, properties);
//		float partialTick = properties.partialTick();
//		float ageInTicks = properties.ageInTicks();
//		float limbSwing = properties.limbSwing();
//		float limbSwingAmount = properties.limbSwingAmount();
//		float bodyRot = properties.bodyRotation();
//		float bodyRotAmount = properties.bodyRotationAmount();
//		float fall = properties.fall();
//
//		idleAnim(entity, properties);
//	}

	void idleAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();

		float v = 1 - entity.getIdleTick(partialTick);

		float f = entity.getIdleAgeTick(partialTick) * 0.1F;
		float limit = 0.95F;
		float limit2 = -limit;

		float c1 = Mth.cos(f) * v;
		float c11p = limit + Math.min(limit2, c1);
		float c11n = limit2 + Math.max(limit, c1);
		float c11 = c11p + c11n;
		float c1pi = Mth.cos(f + (float) Math.PI) * v;
		float c11pip = limit + Math.min(limit2, c1pi);
		float c11pin = limit2 + Math.max(limit, c1pi);
		float c11pi = c11pip + c11pin;
		float c12 = Mth.cos(f) * (v / 2);
		float c121p = limit + Math.min(limit2, c12);
		float c121n = limit2 + Math.max(limit, c12);
		float c121 = c121p + c121n;
		float c12pi = Mth.cos(f + (float) Math.PI) * (v / 4);
		float c122p = limit + Math.min(limit2, c12);
		float c122n = limit2 + Math.max(limit, c12);
		float c122 = c122p + c122n;

		float c2 = Mth.sin(f) * v;
		float c21p = limit + Math.min(limit2, c1);
		float c21n = limit2 + Math.max(limit, c1);
		float c21 = c21p + c21n;
		float c2p = Mth.sin(f + (float) Math.PI) * v;
		float c21pi = limit + Math.min(limit2, c2p);

		float d1p = limit + Math.min(limit2, c2);

		float eased = (c11pi * 0.3F) + c12;
		leftStem.xRot += eased * 0.25F;
		leftStem.zRot += eased * 0.5F;
		leftNeckBase.zRot += eased * -0.375F;
		leftHead.zRot += eased * -0.375F;

		rightStem.xRot += eased * -0.25F;
		rightStem.zRot += eased * -0.5F;
		rightNeckBase.zRot += eased * 0.375F;
		rightHead.zRot += eased * 0.375F;
	}

	@Override
	protected void walkAnim(T entity, FWModelProperties properties, boolean invert) {
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float fall = properties.fall();

		float fallX = (float) (fall * Math.toRadians(30));

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
		leafSwing *= 0.8F;

		float s1 = Mth.cos(leafSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float s2 = Mth.sin(leafSwing) * lfsm;
		float s21 = Math.min(0, s2);
		float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
		float s21p = Math.min(0, s2p);

		float l1 = (s11 * 2) + (s11p * -0.5F);
		float r1 = (s11p * 2) + (s11 * -0.5F);

		if (!entity.getMood(IS_SAD)) {
			stemBase.y += ((s21 + s21p) * 2) + -lfsm * 2;
			stemBase.zRot -= s2 / 2;
			sunflower.zRot += s2 / 2;

			leaf1.offsetRotation(new Vector3f(-l1 + fallX, s11 / 2, s11 * 2));
			leaf2.offsetRotation(new Vector3f(-r1 + fallX, -s11p / 2, -s11p * 2));
			leaf3.offsetRotation(new Vector3f(-l1 + fallX, -s11p / 2, s11 * 2));
			leaf4.offsetRotation(new Vector3f(-r1 + fallX, s11p / 2, -s11p * 2));
		}
	}

	@Override public @Nullable List<ModelPart> blinkParts() { return ImmutableList.of(leftHeadBlink, rightHeadBlink); }

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		boolean producingSun1 = entity.getActTick() <= entity.getPostAnimDelay() && entity.isProducingSun();
		leftHeadAlt.visible = producingSun1;
		rightHeadAlt.visible = producingSun1;

		if (!entity.isPlantSleeping()) {
//            super.blink(entity, partialTick);
			blinkParts().forEach(p -> p.visible = entity.isBlinking() || !entity.isPlantAlive() || entity.getActionState().is(ActionState.PRE_ACTION) );
//			headAlt.visible = entity.getActTick() <= entity.getPostAnimDelay() && entity.isAct() || entity.hasPlantPose(PlantPose.SPAWN);
//            headAlt.visible = entity.isAct() || entity.hasPlantPose(PlantPose.SPAWN);
			boolean alt = entity.getActionState().is(ActionState.POST_ACTION);
			leftHeadAlt.visible = alt;
			rightHeadAlt.visible = alt;
		} else {
			blinkParts().forEach(p -> p.visible = true);
			leftHeadAlt.visible = false;
			rightHeadAlt.visible = false;
		}
	}
}