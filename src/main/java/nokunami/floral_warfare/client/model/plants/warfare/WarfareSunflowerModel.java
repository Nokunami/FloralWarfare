package nokunami.floral_warfare.client.model.plants.warfare;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.misc.LegNode;
import nokunami.floral_warfare.common.entity.plants.evolvedPlants.WarfareSunflower;

public class WarfareSunflowerModel<T extends WarfareSunflower> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart backPetals;
	private final ModelPart leftTopBackPetal;
	private final ModelPart rightTopBackPetal;
	private final ModelPart arms;
	private final ModelPart leftArm;
	private final ModelPart leftBud;
	private final ModelPart leftBudHead;
	private final ModelPart leftBudLeaf1;
	private final ModelPart leftBudLeaf2;
	private final ModelPart leftBudLeaf3;
	private final ModelPart leftBudLeaf4;
	private final ModelPart rightArm;
	private final ModelPart rightBud;
	private final ModelPart rightBudHead;
	private final ModelPart rightBudLeaf1;
	private final ModelPart rightBudLeaf2;
	private final ModelPart rightBudLeaf3;
	private final ModelPart rightBudLeaf4;
	private final ModelPart stemSeg;
	private final ModelPart stemPart;
	private final ModelPart neckBase;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart petals;
	private final ModelPart petalsTop;
	private final ModelPart petalTopLeft;
	private final ModelPart petalTopLeftSeg;
	private final ModelPart petalTopMid;
	private final ModelPart petalTopMidSeg;
	private final ModelPart petalTopRight;
	private final ModelPart petalTopRightSeg;
	private final ModelPart petalsLeft;
	private final ModelPart petalLeftTop;
	private final ModelPart petalLeftTopSeg;
	private final ModelPart petalLeftBottom;
	private final ModelPart petalLeftBottomSeg;
	private final ModelPart petalsRight;
	private final ModelPart petalRightTop;
	private final ModelPart petalRightTopSeg;
	private final ModelPart petalRightBottom;
	private final ModelPart petalRightBottomSeg;
	private final ModelPart petalsBottom;
	private final ModelPart petalBottomLeft;
	private final ModelPart petalBottomLeftSeg;
	private final ModelPart petalBottomMid;
	private final ModelPart petalBottomMidSeg2;
	private final ModelPart petalBottomRight;
	private final ModelPart petalBottomRightSeg;
	private final ModelPart petalsOther;
	private final ModelPart petalsOtherTop;
	private final ModelPart petalsOtherLeft;
	private final ModelPart petalsOtherRight;
	private final ModelPart petalsOtherBottom;
	private final ModelPart leaf1;
	private final ModelPart leafPart1;
	private final ModelPart leafSeg1;
	private final ModelPart root1;
	private final ModelPart leaf2;
	private final ModelPart leafPart2;
	private final ModelPart leafSeg2;
	private final ModelPart root2;
	private final ModelPart leaf3;
	private final ModelPart leafPart3;
	private final ModelPart leafSeg3;
	private final ModelPart root3;
	private final ModelPart leaf4;
	private final ModelPart leafPart4;
	private final ModelPart leafSeg4;
	private final ModelPart root4;

	public WarfareSunflowerModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		stem = stemBase.getChild("stem");
		backPetals = stem.getChild("backPetals");
		leftTopBackPetal = backPetals.getChild("leftTopBackPetal");
		rightTopBackPetal = backPetals.getChild("rightTopBackPetal");
		arms = stem.getChild("arms");
		leftArm = arms.getChild("leftArm");
		leftBud = leftArm.getChild("leftBud");
		leftBudHead = leftBud.getChild("leftBudHead");
		leftBudLeaf1 = leftBud.getChild("leftBudLeaf1");
		leftBudLeaf2 = leftBud.getChild("leftBudLeaf2");
		leftBudLeaf3 = leftBud.getChild("leftBudLeaf3");
		leftBudLeaf4 = leftBud.getChild("leftBudLeaf4");
		rightArm = arms.getChild("rightArm");
		rightBud = rightArm.getChild("rightBud");
		rightBudHead = rightBud.getChild("rightBudHead");
		rightBudLeaf1 = rightBud.getChild("rightBudLeaf1");
		rightBudLeaf2 = rightBud.getChild("rightBudLeaf2");
		rightBudLeaf3 = rightBud.getChild("rightBudLeaf3");
		rightBudLeaf4 = rightBud.getChild("rightBudLeaf4");
		stemSeg = stem.getChild("stemSeg");
		stemPart = stemSeg.getChild("stemPart");
		neckBase = stemSeg.getChild("neckBase");
		head = neckBase.getChild("head");
		headBlink = head.getChild("headBlink");
		petals = head.getChild("petals");
		petalsTop = petals.getChild("petalsTop");
		petalTopLeft = petalsTop.getChild("petalTopLeft");
		petalTopLeftSeg = petalTopLeft.getChild("petalTopLeftSeg");
		petalTopMid = petalsTop.getChild("petalTopMid");
		petalTopMidSeg = petalTopMid.getChild("petalTopMidSeg");
		petalTopRight = petalsTop.getChild("petalTopRight");
		petalTopRightSeg = petalTopRight.getChild("petalTopRightSeg");
		petalsLeft = petals.getChild("petalsLeft");
		petalLeftTop = petalsLeft.getChild("petalLeftTop");
		petalLeftTopSeg = petalLeftTop.getChild("petalLeftTopSeg");
		petalLeftBottom = petalsLeft.getChild("petalLeftBottom");
		petalLeftBottomSeg = petalLeftBottom.getChild("petalLeftBottomSeg");
		petalsRight = petals.getChild("petalsRight");
		petalRightTop = petalsRight.getChild("petalRightTop");
		petalRightTopSeg = petalRightTop.getChild("petalRightTopSeg");
		petalRightBottom = petalsRight.getChild("petalRightBottom");
		petalRightBottomSeg = petalRightBottom.getChild("petalRightBottomSeg");
		petalsBottom = petals.getChild("petalsBottom");
		petalBottomLeft = petalsBottom.getChild("petalBottomLeft");
		petalBottomLeftSeg = petalBottomLeft.getChild("petalBottomLeftSeg");
		petalBottomMid = petalsBottom.getChild("petalBottomMid");
		petalBottomMidSeg2 = petalBottomMid.getChild("petalBottomMidSeg2");
		petalBottomRight = petalsBottom.getChild("petalBottomRight");
		petalBottomRightSeg = petalBottomRight.getChild("petalBottomRightSeg");
		petalsOther = head.getChild("petalsOther");
		petalsOtherTop = petalsOther.getChild("petalsOtherTop");
		petalsOtherLeft = petalsOther.getChild("petalsOtherLeft");
		petalsOtherRight = petalsOther.getChild("petalsOtherRight");
		petalsOtherBottom = petalsOther.getChild("petalsOtherBottom");
		leaf1 = stemBase.getChild("leaf1");
		leafPart1 = leaf1.getChild("leafPart1");
		leafSeg1 = leafPart1.getChild("leafSeg1");
		root1 = leaf1.getChild("root1");
		leaf2 = stemBase.getChild("leaf2");
		leafPart2 = leaf2.getChild("leafPart2");
		leafSeg2 = leafPart2.getChild("leafSeg2");
		root2 = leaf2.getChild("root2");
		leaf3 = stemBase.getChild("leaf3");
		leafPart3 = leaf3.getChild("leafPart3");
		leafSeg3 = leafPart3.getChild("leafSeg3");
		root3 = leaf3.getChild("root3");
		leaf4 = stemBase.getChild("leaf4");
		leafPart4 = leaf4.getChild("leafPart4");
		leafSeg4 = leafPart4.getChild("leafSeg4");
		root4 = leaf4.getChild("root4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2, -5, -2, 4, 4, 4), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(56, 36).addBox(-1, -8, -1, 2, 9, 2, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0, -5, 0, -0.48F, 0, 0));

		PartDefinition backPetals = stem.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, -8, 0));
		backPetals.addOrReplaceChild("leftTopBackPetal", CubeListBuilder.create().texOffs(54, 53).addBox(0, -3, 0, 4, 3, 1), PartPose.offsetAndRotation(1, 0, 0, -1.309F, -0.3491F, 0.4363F));
		backPetals.addOrReplaceChild("rightTopBackPetal", CubeListBuilder.create().texOffs(54, 57).addBox(-4, -3, 0, 4, 3, 1), PartPose.offsetAndRotation(-1, 0, 0, -1.309F, 0.3491F, -0.4363F));

		PartDefinition arms = stem.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 0));

		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(44, 28).addBox(-0.5F, 0, -0.5F, 1, 3, 1), PartPose.offsetAndRotation(1, 0, 0, 0, 0, -0.9599F));

		PartDefinition leftBud = leftArm.addOrReplaceChild("leftBud", CubeListBuilder.create(), PartPose.offset(0, 3, 0));
		leftBud.addOrReplaceChild("leftBudHead", CubeListBuilder.create().texOffs(36, 28).addBox(-1, 0, -1, 2, 2, 2), PartPose.offset(0, -0.5F, 0));
		leftBud.addOrReplaceChild("leftBudLeaf1", CubeListBuilder.create().texOffs(34, 32).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(0, 0.5F, -1, 0.7854F, 0, 0));
		leftBud.addOrReplaceChild("leftBudLeaf2", CubeListBuilder.create().texOffs(38, 32).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(1, 0.5F, 0, 0.7854F, -1.5708F, 0));
		leftBud.addOrReplaceChild("leftBudLeaf3", CubeListBuilder.create().texOffs(34, 34).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(0, 0.5F, 1, 0.7854F, 3.1416F, 0));
		leftBud.addOrReplaceChild("leftBudLeaf4", CubeListBuilder.create().texOffs(38, 34).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(-1, 0.5F, 0, 0.7854F, 1.5708F, 0));

		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(44, 36).addBox(-0.5F, 0, -0.5F, 1, 3, 1), PartPose.offsetAndRotation(-1, 0, 0, 0, 0, 0.9599F));
		PartDefinition rightBud = rightArm.addOrReplaceChild("rightBud", CubeListBuilder.create(), PartPose.offset(0, 3, 0));
		rightBud.addOrReplaceChild("rightBudHead", CubeListBuilder.create().texOffs(36, 36).addBox(-1, 0, -1, 2, 2, 2), PartPose.offset(0, -0.5F, 0));
		rightBud.addOrReplaceChild("rightBudLeaf1", CubeListBuilder.create().texOffs(34, 40).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(0, 0.5F, -1, 0.7854F, 0, 0));
		rightBud.addOrReplaceChild("rightBudLeaf2", CubeListBuilder.create().texOffs(38, 40).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(1, 0.5F, 0, 0.7854F, -1.5708F, 0));
		rightBud.addOrReplaceChild("rightBudLeaf3", CubeListBuilder.create().texOffs(34, 42).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(0, 0.5F, 1, 0.7854F, 3.1416F, 0));
		rightBud.addOrReplaceChild("rightBudLeaf4", CubeListBuilder.create().texOffs(38, 42).addBox(-1, 0, -2, 2, 0, 2), PartPose.offsetAndRotation(-1, 0.5F, 0, 0.7854F, 1.5708F, 0));

		PartDefinition stemSeg = stem.addOrReplaceChild("stemSeg", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -8, 1, 1.0036F, 0, 0));
		stemSeg.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(48, 36).addBox(-1, -5, -1, 2, 5, 2), PartPose.offset(0, 0, -1));

		PartDefinition neckBase = stemSeg.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(52, 47).addBox(-1.5F, -3, -1.5F, 3, 3, 3), PartPose.offsetAndRotation(0, -4, -1, -0.5672F, 0, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -5.5F, -2, 11, 9, 2), PartPose.offsetAndRotation(0, -1.5F, -1.25F, -0.0436F, 0, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -5.5F, -2, 11, 9, 2), PartPose.ZERO);

		PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));

		PartDefinition petalsTop = petals.addOrReplaceChild("petalsTop", CubeListBuilder.create(), PartPose.offset(0, -5, -1));

		PartDefinition petalTopLeft = petalsTop.addOrReplaceChild("petalTopLeft", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, -1.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(4.25F, 0, 0, 0.48F, 0, 0.3927F));
		petalTopLeft.addOrReplaceChild("petalTopLeftSeg", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -1.5F, 0, -0.829F, 0, 0));

		PartDefinition petalTopMid = petalsTop.addOrReplaceChild("petalTopMid", CubeListBuilder.create().texOffs(6, 29).addBox(-2.5F, -2.5F, 0, 5, 3, 0), PartPose.offsetAndRotation(0, 0, 0, 0.3491F, 0, 0));
		petalTopMid.addOrReplaceChild("petalTopMidSeg", CubeListBuilder.create().texOffs(6, 27).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2.5F, 0, -0.829F, 0, 0));

		PartDefinition petalTopRight = petalsTop.addOrReplaceChild("petalTopRight", CubeListBuilder.create().texOffs(16, 29).addBox(-1.5F, -1.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(-4.25F, 0, 0, 0.48F, 0, -0.3927F));
		petalTopRight.addOrReplaceChild("petalTopRightSeg", CubeListBuilder.create().texOffs(16, 27).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -1.5F, 0, -0.829F, 0, 0));

		PartDefinition petalsLeft = petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create(), PartPose.offsetAndRotation(5.5F, -0.5F, -1, 0.3491F, 0, 1.5708F));

		PartDefinition petalLeftTop = petalsLeft.addOrReplaceChild("petalLeftTop", CubeListBuilder.create().texOffs(22, 29).addBox(-1.5F, -2, 0, 3, 3, 0), PartPose.offsetAndRotation(-1.75F, 0, 0, 0, 0, -0.3054F));
		petalLeftTop.addOrReplaceChild("petalLeftTopSeg", CubeListBuilder.create().texOffs(22, 27).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2, 0, -0.829F, 0, 0));

		PartDefinition petalLeftBottom = petalsLeft.addOrReplaceChild("petalLeftBottom", CubeListBuilder.create().texOffs(28, 29).addBox(-1.5F, -2, 0, 3, 3, 0), PartPose.offsetAndRotation(1.75F, 0, 0, 0, 0, 0.3054F));
		petalLeftBottom.addOrReplaceChild("petalLeftBottomSeg", CubeListBuilder.create().texOffs(28, 27).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2, 0, -0.829F, 0, 0));

		PartDefinition petalsRight = petals.addOrReplaceChild("petalsRight", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.5F, -0.5F, -1, 0.3491F, 0, -1.5708F));

		PartDefinition petalRightTop = petalsRight.addOrReplaceChild("petalRightTop", CubeListBuilder.create().texOffs(22, 34).addBox(-1.5F, -2, 0, 3, 3, 0), PartPose.offsetAndRotation(1.75F, 0, 0, 0, 0, 0.3054F));
		petalRightTop.addOrReplaceChild("petalRightTopSeg", CubeListBuilder.create().texOffs(22, 32).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2, 0, -0.829F, 0, 0));

		PartDefinition petalRightBottom = petalsRight.addOrReplaceChild("petalRightBottom", CubeListBuilder.create().texOffs(28, 34).addBox(-1.5F, -2, 0, 3, 3, 0), PartPose.offsetAndRotation(-1.75F, 0, 0, 0, 0, -0.3054F));
		petalRightBottom.addOrReplaceChild("petalRightBottomSeg", CubeListBuilder.create().texOffs(28, 32).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2, 0, -0.829F, 0, 0));

		PartDefinition petalsBottom = petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 3, -1, 0, 0, -3.1416F));

		PartDefinition petalBottomLeft = petalsBottom.addOrReplaceChild("petalBottomLeft", CubeListBuilder.create().texOffs(0, 34).addBox(-1.5F, -1.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(-4.25F, -1, 0, 0.48F, 0, -0.3927F));
		petalBottomLeft.addOrReplaceChild("petalBottomLeftSeg", CubeListBuilder.create().texOffs(0, 32).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -1.5F, 0, -0.829F, 0, 0));

		PartDefinition petalBottomMid = petalsBottom.addOrReplaceChild("petalBottomMid", CubeListBuilder.create().texOffs(6, 34).addBox(-2.5F, -2.5F, 0, 5, 3, 0), PartPose.offsetAndRotation(0, -1, 0, 0.4363F, 0, 0));
		petalBottomMid.addOrReplaceChild("petalBottomMidSeg2", CubeListBuilder.create().texOffs(6, 32).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -2.5F, 0, -0.829F, 0, 0));

		PartDefinition petalBottomRight = petalsBottom.addOrReplaceChild("petalBottomRight", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, -1.5F, 0, 3, 3, 0), PartPose.offsetAndRotation(4.25F, -1, 0, 0.48F, 0, 0.3927F));
		petalBottomRight.addOrReplaceChild("petalBottomRightSeg", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0, -1.5F, 0, -0.829F, 0, 0));

		PartDefinition petalsOther = head.addOrReplaceChild("petalsOther", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));
		petalsOther.addOrReplaceChild("petalsOtherTop", CubeListBuilder.create().texOffs(0, 11).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(0, -5, -0.5F, -0.2182F, 0, 0));
		petalsOther.addOrReplaceChild("petalsOtherLeft", CubeListBuilder.create().texOffs(0, 15).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(5.5F, -0.5F, -0.5F, -0.2182F, 0, 1.5708F));
		petalsOther.addOrReplaceChild("petalsOtherRight", CubeListBuilder.create().texOffs(0, 19).addBox(-5.5F, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(-5.5F, -0.5F, -0.5F, -0.2182F, 0, -1.5708F));
		petalsOther.addOrReplaceChild("petalsOtherBottom", CubeListBuilder.create().texOffs(0, 23).addBox(-6.5F, -4, 0, 13, 4, 0), PartPose.offsetAndRotation(0, 3, -0.5F, -0.1745F, 0, -3.1416F));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(2, -3.5F, -2, 0, -0.7854F, 0));
		PartDefinition leafPart1 = leaf1.addOrReplaceChild("leafPart1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, 0, -5, 5, 2, 5), PartPose.offsetAndRotation(0, -0.5F, 0, 0.7418F, 0, 0));
		leafPart1.addOrReplaceChild("leafSeg1", CubeListBuilder.create().texOffs(37, 0).addBox(-2.5F, 0, -2, 5, 0, 2), PartPose.offsetAndRotation(0, 0, -5, -0.829F, 0, 0));
		leaf1.addOrReplaceChild("root1", CubeListBuilder.create().texOffs(43, -1).addBox(0, 0, -3, 0, 3, 3), PartPose.offset(0, 0.5F, 0));

		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2, -3.5F, -2, 0, 0.7854F, 0));
		PartDefinition leafPart2 = leaf2.addOrReplaceChild("leafPart2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, 0, -5, 5, 2, 5), PartPose.offsetAndRotation(0, -0.5F, 0, 0.7418F, 0, 0));
		leafPart2.addOrReplaceChild("leafSeg2", CubeListBuilder.create().texOffs(37, 7).addBox(-2.5F, 0, -2, 5, 0, 2), PartPose.offsetAndRotation(0, 0, -5, -0.829F, 0, 0));
		leaf2.addOrReplaceChild("root2", CubeListBuilder.create().texOffs(43, 6).addBox(0, 0, -2.5F, 0, 3, 3), PartPose.offset(0, 0.5F, -0.5F));

		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(2, -3.5F, 2, 0, -2.3562F, 0));
		PartDefinition leafPart3 = leaf3.addOrReplaceChild("leafPart3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, 0, -5, 5, 2, 5), PartPose.offsetAndRotation(0, -0.5F, 0, 0.7418F, 0, 0));
		leafPart3.addOrReplaceChild("leafSeg3", CubeListBuilder.create().texOffs(37, 14).addBox(-2.5F, 0, -2, 5, 0, 2), PartPose.offsetAndRotation(0, 0, -5, -0.829F, 0, 0));
		leaf3.addOrReplaceChild("root3", CubeListBuilder.create().texOffs(43, 13).addBox(0, 0.5F, -3, 0, 3, 3), PartPose.ZERO);

		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2, -3.5F, 2, 0, 2.3562F, 0));
		PartDefinition leafPart4 = leaf4.addOrReplaceChild("leafPart4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, 0, -5, 5, 2, 5), PartPose.offsetAndRotation(0, -0.5F, 0, 0.7418F, 0, 0));
		leafPart4.addOrReplaceChild("leafSeg4", CubeListBuilder.create().texOffs(37, 21).addBox(-2.5F, 0, -2, 5, 0, 2), PartPose.offsetAndRotation(0, 0, -5, -0.829F, 0, 0));
		leaf4.addOrReplaceChild("root4", CubeListBuilder.create().texOffs(43, 20).addBox(0, 0.5F, -3, 0, 3, 3), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		head.xRot += headPitch * Mth.DEG_TO_RAD;
		head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
//		leaf1.offsetPos(entity.leg1.toVector3f());

//		var hipWorld = ;
//		var hipLocal = Vec3.ZERO;
//		var footLocal = LegNode.findTarget(entity, );
//
//		var result = entity.leg1.nodeIK(hipLocal, );

//		Vec3 hipWorld = ...; // hip world position, computed similarly to the foot offset but usually static relative to body
//		Vec3 hipLocal = Vec3.ZERO; // hip is origin of the leg's local frame
//		Vec3 footLocal = worldToEntityLocal(leg.plantedPos, entity).subtract(hipLocalWorldOffset);
//
//		IKResult result = solveLegIK(hipLocal, footLocal, upperLegLength, lowerLegLength);
//		upperLegPart.xRot = result.upperLegXRot();
//		lowerLegPart.xRot = result.lowerLegXRot();
	}
}