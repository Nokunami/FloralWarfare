package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.CurendulaAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.List;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class CurendulaModel<T extends Curendula> extends AbstractBaseLeafModel<T> implements HeadedModel {
    protected final ModelPart stemVines;
    protected final ModelPart leftVine;
    protected final ModelPart rightVine;
    protected final ModelPart stem;
    protected final ModelPart stemPart;
    protected final ModelPart neckBase;
    protected final ModelPart stemLeaf;
    protected final ModelPart leftStemLeaf;
    protected final ModelPart rightStemLeaf;
    protected final ModelPart head;
    protected final ModelPart headBlink;
    protected final ModelPart petals;
    protected final ModelPart frontPetals;
    protected final ModelPart topPetals;
    protected final ModelPart leftPetals;
    protected final ModelPart rightPetals;
    protected final ModelPart bottomPetals;
    protected final ModelPart backPetals;
    protected final ModelPart topBackPetals;
    protected final ModelPart backTopLeftPetal;
    protected final ModelPart backTopMidPetal;
    protected final ModelPart backTopRightPetal;
    protected final ModelPart leftBackPetals;
    protected final ModelPart rightBackPetals;
    protected final ModelPart bottomBackPetals;
    protected final ModelPart backBottomLeftPetal;
    protected final ModelPart backBottomMidPetal;
    protected final ModelPart backBottomRightPetal;

	public CurendulaModel(ModelPart root) {
        super(root);
        stemVines = stemBase.getChild("stemVines");
        leftVine = stemVines.getChild("leftVine");
        rightVine = stemVines.getChild("rightVine");
        stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        neckBase = stem.getChild("neckBase");
        stemLeaf = neckBase.getChild("stemLeaf");
        leftStemLeaf = stemLeaf.getChild("leftStemLeaf");
        rightStemLeaf = stemLeaf.getChild("rightStemLeaf");
        head = neckBase.getChild("head");
        headBlink = head.getChild("headBlink");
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
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
//
//        PartDefinition stemVines = stemBase.addOrReplaceChild("stemVines", CubeListBuilder.create(), PartPose.ZERO);
//        stemVines.addOrReplaceChild("leftVine", CubeListBuilder.create().texOffs(40, 28).addBox(-1, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(2, -2, 0, 0, 0, -0.1745F));
//        stemVines.addOrReplaceChild("rightVine", CubeListBuilder.create().texOffs(40, 32).addBox(-3, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(-2, -2, 0, 0, 0, 0.1745F));
//
//        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.1745F, 0, 0));
//
//        PartDefinition stemPart = stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
//                .texOffs(56, 34).addBox(-1, -10, -1, 2, 11, 2)
//                .texOffs(48, 34).addBox(-1, -11, -1, 2, 2, 2, new CubeDeformation(0.25F)), PartPose.ZERO);
//        PartDefinition stemLeaf = stemPart.addOrReplaceChild("stemLeaf", CubeListBuilder.create(), PartPose.ZERO);
//        stemLeaf.addOrReplaceChild("leftStemLeaf", CubeListBuilder.create()
//                .texOffs(44, 38).addBox(-1, 0, 0, 2, 6, 1),
//                PartPose.offsetAndRotation(1, -8, 1, 0.3491F, 0.5236F, 0));
//        stemLeaf.addOrReplaceChild("rightStemLeaf", CubeListBuilder.create()
//                .texOffs(50, 38).addBox(-1, 0, 0, 2, 6, 1),
//                PartPose.offsetAndRotation(-1, -8, 1, 0.3491F, -0.5236F, 0));
//
//        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
//                .texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3), PartPose.offset(0, -10, -1));
//
//        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);
//
//        PartDefinition frontPetals = petals.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -2));
//        frontPetals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(0, -4, 0, 0.3054F, 0, 0));
//        frontPetals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 15).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(4, 0, 0, 0.3054F, 0, 1.5708F));
//        frontPetals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(-4, 0, 0, 0.3054F, 0, -1.5708F));
//        frontPetals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 23).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(0, 4, 0, 0.3054F, 0, -3.1416F));
//
//        PartDefinition backPetals = petals.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));
//
//        PartDefinition topBackPetals = backPetals.addOrReplaceChild("topBackPetals", CubeListBuilder.create(), PartPose.offset(0, -4, 0.5F));
//        topBackPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create()
//                .texOffs(18, 27).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
//        topBackPetals.addOrReplaceChild("backTopMidPetal", CubeListBuilder.create()
//                .texOffs(6, 27).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
//        topBackPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create()
//                .texOffs(0, 27).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));
//
//        backPetals.addOrReplaceChild("leftBackPetals", CubeListBuilder.create()
//                .texOffs(0, 32).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(4, 0, 0.25F, 0.2618F, 0, 1.5708F));
//        backPetals.addOrReplaceChild("rightBackPetals", CubeListBuilder.create()
//                .texOffs(12, 32).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(-4, 0, 0.25F, 0.2618F, 0, -1.5708F));
//
//        PartDefinition bottomBackPetals = backPetals.addOrReplaceChild("bottomBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, 0.5F, 0, 0, -3.1416F));
//        bottomBackPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create()
//                .texOffs(18, 37).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
//        bottomBackPetals.addOrReplaceChild("backBottomMidPetal", CubeListBuilder.create()
//                .texOffs(6, 37).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
//        bottomBackPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create()
//                .texOffs(0, 37).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));


        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition stemVines = stemBase.addOrReplaceChild("stemVines", CubeListBuilder.create(), PartPose.ZERO);

        stemVines.addOrReplaceChild("leftVine", CubeListBuilder.create().texOffs(56, 58).addBox(-1, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(2, -2, 0, 0, 0, -0.1745F));
        stemVines.addOrReplaceChild("rightVine", CubeListBuilder.create().texOffs(56, 54).addBox(-3, -3, 0, 4, 4, 0), PartPose.offsetAndRotation(-2, -2, 0, 0, 0, 0.1745F));

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.1745F, 0, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 34).addBox(-1, -10, -1, 2, 11, 2), PartPose.ZERO);

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(44, 34).addBox(-1.5F, -3, -1.5F, 3, 3, 3, new CubeDeformation(0.25F)), PartPose.offset(0, -8, 0));

        PartDefinition stemLeaf = neckBase.addOrReplaceChild("stemLeaf", CubeListBuilder.create(), PartPose.ZERO);
        stemLeaf.addOrReplaceChild("leftStemLeaf", CubeListBuilder.create().texOffs(44, 47).addBox(-1.5F, -0.25F, -1.25F, 3, 5, 2), PartPose.offsetAndRotation(1.75F, 0, 1.75F, 0.3054F, 0.4363F, 0));
        stemLeaf.addOrReplaceChild("rightStemLeaf", CubeListBuilder.create().texOffs(54, 47).addBox(-1.5F, -0.25F, -1.25F, 3, 5, 2), PartPose.offsetAndRotation(-1.75F, 0, 1.75F, 0.3054F, -0.4363F, 0));

        PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -4, -3, 8, 8, 3), PartPose.offset(0, -1.5F, -1.25F));
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 42).addBox(-4, -4, -3, 8, 8, 3), PartPose.ZERO);

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition frontPetals = petals.addOrReplaceChild("frontPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -2));

        frontPetals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 11).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(0, -4, 0, 0.3054F, 0, 0));
        frontPetals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 15).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(4, 0, 0, 0.3054F, 0, 1.5708F));
        frontPetals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(-4, 0, 0, 0.3054F, 0, -1.5708F));
        frontPetals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 23).addBox(-4, -3, 0, 8, 4, 0), PartPose.offsetAndRotation(0, 4, 0, 0.3054F, 0, -3.1416F));

        PartDefinition backPetals = petals.addOrReplaceChild("backPetals", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));

        PartDefinition topBackPetals = backPetals.addOrReplaceChild("topBackPetals", CubeListBuilder.create(), PartPose.offset(0, -4, 0.5F));
        topBackPetals.addOrReplaceChild("backTopLeftPetal", CubeListBuilder.create().texOffs(18, 27).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        topBackPetals.addOrReplaceChild("backTopMidPetal", CubeListBuilder.create().texOffs(6, 27).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        topBackPetals.addOrReplaceChild("backTopRightPetal", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

        backPetals.addOrReplaceChild("leftBackPetals", CubeListBuilder.create().texOffs(0, 32).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(4, 0, 0.25F, 0.2618F, 0, 1.5708F));
        backPetals.addOrReplaceChild("rightBackPetals", CubeListBuilder.create().texOffs(12, 32).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(-4, 0, 0.25F, 0.2618F, 0, -1.5708F));

        PartDefinition bottomBackPetals = backPetals.addOrReplaceChild("bottomBackPetals", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, 0.5F, 0, 0, -3.1416F));
        bottomBackPetals.addOrReplaceChild("backBottomLeftPetal", CubeListBuilder.create().texOffs(18, 37).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(4, 0, -0.25F, 0.3054F, 0, 0.7854F));
        bottomBackPetals.addOrReplaceChild("backBottomMidPetal", CubeListBuilder.create().texOffs(6, 37).addBox(-3, -4, 0, 6, 5, 0), PartPose.offsetAndRotation(0, 0, -0.25F, 0.2182F, 0, 0));
        bottomBackPetals.addOrReplaceChild("backBottomRightPetal", CubeListBuilder.create().texOffs(0, 37).addBox(-1.5F, -3, 0, 3, 5, 0), PartPose.offsetAndRotation(-4, 0, -0.25F, 0.3054F, 0, -0.7854F));

        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 2.3562F, 0));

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
        float i = (float) (entity.getActionSpeed() * speed);

        if (entity.canPerformActions() || !(entity.getActTick() < entity.getStartAnimDelay())) {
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
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
        animate(entity.spawnAnim, CurendulaAnimation.spawn, ageInTicks, i);
        animate(entity.idleAnim, CurendulaAnimation.idle, ageInTicks, i);
        if (!entity.walkAnimation.isMoving())
            animate(entity.leafAnim, CurendulaAnimation.leafIdle, ageInTicks, i);
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
        animate(entity.dyingAnim, CurendulaAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, CurendulaAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, CurendulaAnimation.heal, ageInTicks, i);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}