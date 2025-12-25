package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.CurendulaAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class CurendulaModel<T extends Curendula> extends AbstractBaseLeafModel<T> {
    private final ModelPart stemVines;
    private final ModelPart leftVine;
    private final ModelPart rightVine;
    private final ModelPart stem;
    private final ModelPart stemPart;
    private final ModelPart stemLeaf;
    private final ModelPart leftStemLeaf;
    private final ModelPart rightStemLeaf;
    private final ModelPart head;
    private final ModelPart petals;
    private final ModelPart frontPetals;
    private final ModelPart topPetals;
    private final ModelPart leftPetals;
    private final ModelPart rightPetals;
    private final ModelPart bottomPetals;
    private final ModelPart backPetals;
    private final ModelPart topBackPetals;
    private final ModelPart backTopLeftPetal;
    private final ModelPart backTopMidPetal;
    private final ModelPart backTopRightPetal;
    private final ModelPart leftBackPetals;
    private final ModelPart rightBackPetals;
    private final ModelPart bottomBackPetals;
    private final ModelPart backBottomLeftPetal;
    private final ModelPart backBottomMidPetal;
    private final ModelPart backBottomRightPetal;

	public CurendulaModel(ModelPart root) {
        super(root);
        stemVines = stemBase.getChild("stemVines");
        leftVine = stemVines.getChild("leftVine");
        rightVine = stemVines.getChild("rightVine");
        stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        stemLeaf = stemPart.getChild("stemLeaf");
        leftStemLeaf = stemLeaf.getChild("leftStemLeaf");
        rightStemLeaf = stemLeaf.getChild("rightStemLeaf");
        head = stem.getChild("head");
        petals = head.getChild("petals");
        frontPetals = petals.getChild("frontPetals");
        topPetals = frontPetals.getChild("topPetals");
        leftPetals = frontPetals.getChild("leftPetals");
        rightPetals = frontPetals.getChild("rightPetals");
        bottomPetals = frontPetals.getChild("bottomPetals");
        backPetals = petals.getChild("backPetals");
        topBackPetals = backPetals.getChild("topBackPetals");
        backTopLeftPetal = topBackPetals.getChild("backTopLeftPetal");
        backTopMidPetal = topBackPetals.getChild("backTopMidPetal");
        backTopRightPetal = topBackPetals.getChild("backTopRightPetal");
        leftBackPetals = backPetals.getChild("leftBackPetals");
        rightBackPetals = backPetals.getChild("rightBackPetals");
        bottomBackPetals = backPetals.getChild("bottomBackPetals");
        backBottomLeftPetal = bottomBackPetals.getChild("backBottomLeftPetal");
        backBottomMidPetal = bottomBackPetals.getChild("backBottomMidPetal");
        backBottomRightPetal = bottomBackPetals.getChild("backBottomRightPetal");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
        
        PartDefinition stemVines = stemBase.addOrReplaceChild("stemVines", CubeListBuilder.create(), PartPose.ZERO);
        stemVines.addOrReplaceChild("leftVine", CubeListBuilder.create().texOffs(40, 28).addBox(-1, -3, 0, 4, 4, 0, noDeform), PartPose.offsetAndRotation(2, -2, 0, 0, 0, -0.1745F));
        stemVines.addOrReplaceChild("rightVine", CubeListBuilder.create().texOffs(40, 32).addBox(-3, -3, 0, 4, 4, 0, noDeform), PartPose.offsetAndRotation(-2, -2, 0, 0, 0, 0.1745F));

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.1745F, 0, 0));

        PartDefinition stemPart = stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-1, -10, -1, 2, 11, 2, noDeform)
                .texOffs(48, 34).addBox(-1, -11, -1, 2, 2, 2, new CubeDeformation(0.25F)), PartPose.ZERO);
        PartDefinition stemLeaf = stemPart.addOrReplaceChild("stemLeaf", CubeListBuilder.create(), PartPose.ZERO);
        stemLeaf.addOrReplaceChild("leftStemLeaf", CubeListBuilder.create()
                .texOffs(44, 38).addBox(-1, 0, 0, 2, 6, 1, noDeform),
                PartPose.offsetAndRotation(1, -8, 1, 0.3491F, 0.5236F, 0));
        stemLeaf.addOrReplaceChild("rightStemLeaf", CubeListBuilder.create()
                .texOffs(50, 38).addBox(-1, 0, 0, 2, 6, 1, noDeform),
                PartPose.offsetAndRotation(-1, -8, 1, 0.3491F, -0.5236F, 0));

        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3, noDeform), PartPose.offset(0, -10, -1));

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition frontPetals = petals.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -2));
        frontPetals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(0, -4, 0, 0.3054F, 0, 0));
        frontPetals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 15).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(4, 0, 0, 0.3054F, 0, 1.5708F));
        frontPetals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(-4, 0, 0, 0.3054F, 0, -1.5708F));
        frontPetals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 23).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(0, 4, 0, 0.3054F, 0, -3.1416F));

        PartDefinition backPetals = petals.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

        PartDefinition topBackPetals = backPetals.addOrReplaceChild("topBackPetals", CubeListBuilder.create(), PartPose.offset(0, -4, 0.5F));
        topBackPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create()
                .texOffs(18, 27).addBox(-1.5F, -3, 0, 3, 5, 0, noDeform), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        topBackPetals.addOrReplaceChild("backTopMidPetal", CubeListBuilder.create()
                .texOffs(6, 27).addBox(-3, -4, 0, 6, 5, 0, noDeform), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        topBackPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-1.5F, -3, 0, 3, 5, 0, noDeform), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

        backPetals.addOrReplaceChild("leftBackPetals", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-3, -4, 0, 6, 5, 0, noDeform), PartPose.offsetAndRotation(4, 0, 0.25F, 0.2618F, 0, 1.5708F));
        backPetals.addOrReplaceChild("rightBackPetals", CubeListBuilder.create()
                .texOffs(12, 32).addBox(-3, -4, 0, 6, 5, 0, noDeform), PartPose.offsetAndRotation(-4, 0, 0.25F, 0.2618F, 0, -1.5708F));

        PartDefinition bottomBackPetals = backPetals.addOrReplaceChild("bottomBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, 0.5F, 0, 0, -3.1416F));
        bottomBackPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create()
                .texOffs(18, 37).addBox(-1.5F, -3, 0, 3, 5, 0, noDeform), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        bottomBackPetals.addOrReplaceChild("backBottomMidPetal", CubeListBuilder.create()
                .texOffs(6, 37).addBox(-3, -4, 0, 6, 5, 0, noDeform), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        bottomBackPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create()
                .texOffs(0, 37).addBox(-1.5F, -3, 0, 3, 5, 0, noDeform), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createGlowLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createNoCubeMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition stemVines = stemBase.addOrReplaceChild("stemVines", CubeListBuilder.create(), PartPose.ZERO);
        stemVines.addOrReplaceChild("leftVine", CubeListBuilder.create(), PartPose.offsetAndRotation(2, -2, 0, 0, 0, -0.1745F));
        stemVines.addOrReplaceChild("rightVine", CubeListBuilder.create(), PartPose.offsetAndRotation(-2, -2, 0, 0, 0, 0.1745F));

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.1745F, 0, 0));

        PartDefinition stemPart = stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-1, -10, -1, 2, 11, 2, noDeform)
                .texOffs(48, 34).addBox(-1, -11, -1, 2, 2, 2, new CubeDeformation(0.25F)), PartPose.ZERO);
        PartDefinition stemLeaf = stemPart.addOrReplaceChild("stemLeaf", CubeListBuilder.create(), PartPose.ZERO);
        stemLeaf.addOrReplaceChild("leftStemLeaf", CubeListBuilder.create()
                .texOffs(44, 38).addBox(-1, 0, 0, 2, 6, 1, noDeform),
                PartPose.offsetAndRotation(1, -8, 1, 0.3491F, 0.5236F, 0));
        stemLeaf.addOrReplaceChild("rightStemLeaf", CubeListBuilder.create()
                .texOffs(50, 38).addBox(-1, 0, 0, 2, 6, 1, noDeform),
                PartPose.offsetAndRotation(-1, -8, 1, 0.3491F, -0.5236F, 0));

        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3, noDeform), PartPose.offset(0, -10, -1));

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition frontPetals = petals.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -2));
        frontPetals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(0, -4, 0, 0.3054F, 0, 0));
        frontPetals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 15).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(4, 0, 0, 0.3054F, 0, 1.5708F));
        frontPetals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(-4, 0, 0, 0.3054F, 0, -1.5708F));
        frontPetals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 23).addBox(-4, -3, 0, 8, 4, 0, noDeform), PartPose.offsetAndRotation(0, 4, 0, 0.3054F, 0, -3.1416F));

        PartDefinition backPetals = petals.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

        PartDefinition topBackPetals = backPetals.addOrReplaceChild("topBackPetals", CubeListBuilder.create(), PartPose.offset(0, -4, 0.5F));
        topBackPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        topBackPetals.addOrReplaceChild("backTopMidPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        topBackPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

        backPetals.addOrReplaceChild("leftBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 0, 0.25F, 0.2618F, 0, 1.5708F));
        backPetals.addOrReplaceChild("rightBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 0, 0.25F, 0.2618F, 0, -1.5708F));

        PartDefinition bottomBackPetals = backPetals.addOrReplaceChild("bottomBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, 0.5F, 0, 0, -3.1416F));
        bottomBackPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        bottomBackPetals.addOrReplaceChild("backBottomMidPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        bottomBackPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;

        if (entity.isPlantAlive() && !entity.isPlantSleeping() || !(entity.getActTick() < entity.getAnimDelay())) {
            float pitch = headPitch * ((float) Math.PI / 180F);
            head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            if (headPitch < 0) {
                head.xRot = (float) (pitch - (pitch * 0.1));
            }
            stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            if (headPitch > 0) {
                stem.xRot = -0.1745F + (float) (pitch - (pitch * 0.1));
            }
        }
        animate(entity.idleAnim, CurendulaAnimation.idle, ageInTicks, speed);
        if (!entity.walkAnimation.isMoving())
            animate(entity.idleAnim, CurendulaAnimation.leafIdle, ageInTicks, speed);
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
        animate(entity.dyingAnim, CurendulaAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, CurendulaAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, CurendulaAnimation.heal, ageInTicks, speed);
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(stemVines);
        FWModelUtils.setDefaults(leftVine, 2, -2, 0, 0, 0, -0.1745);
        FWModelUtils.setDefaults(rightVine, -2, -2, 0, 0, 0, 0.1745);
        FWModelUtils.setDefaults(stem, 0, -2, 0, -0.1745, 0, 0);
        FWModelUtils.setDefaults(stemPart);
        FWModelUtils.setDefaults(stemLeaf);
        FWModelUtils.setDefaults(leftStemLeaf, 1, -8, 1, 0.3491, 0.5236, 0);
        FWModelUtils.setDefaults(rightStemLeaf, -1, -8, 1, 0.3491, -0.5236, 0);
        FWModelUtils.defaultPos(head, 0, -10, -1);
        FWModelUtils.setDefaults(petals);
        FWModelUtils.defaultPos(frontPetals, 0, 0, -2);
        FWModelUtils.setDefaults(topPetals, 0, -4, 0, 0.3054, 0, 0);
        FWModelUtils.setDefaults(leftPetals, 4, 0, 0, 0.3054, 0, 1.5708);
        FWModelUtils.setDefaults(rightPetals, -4, 0, 0, 0.3054, 0, -1.5708);
        FWModelUtils.setDefaults(bottomPetals, 0, 4, 0, 0.3054, 0, -3.1416);
        FWModelUtils.defaultPos(backPetals, 0, 0, -1.5);
        FWModelUtils.defaultPos(topBackPetals, 0, -4, 0.5);
        FWModelUtils.setDefaults(backTopLeftPetal, 4, 0, -0.25, 0.3054, 0, 0.7854);
        FWModelUtils.setDefaults(backTopMidPetal, 0, 0, -0.25, 0.2182F, 0, 0);
        FWModelUtils.setDefaults(backTopRightPetal, -4, 0, -0.25, 0.3054, 0, -0.7854);
        FWModelUtils.setDefaults(leftBackPetals, 4, 0, 0.25, 0.2618, 0, 1.5708);
        FWModelUtils.setDefaults(rightBackPetals, -4, 0, 0.25, 0.2618, 0, -1.5708);
        FWModelUtils.setDefaults(bottomBackPetals, 0, 4, 0.5F, 0, 0, -3.1416F);
        FWModelUtils.setDefaults(backBottomLeftPetal, 4, 0, -0.25, 0.3054, 0, 0.7854);
        FWModelUtils.setDefaults(backBottomMidPetal, 0, 0, -0.25, 0.2182, 0, 0);
        FWModelUtils.setDefaults(backBottomRightPetal, -4, 0, -0.25, 0.3054, 0, -0.7854);
    }
}