package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.ScatterTailAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ScatterTailModel<T extends ScatterTail> extends AbstractBaseLeafModel<T> {
    private final ModelPart neckBase;
    private final ModelPart head;
    private final ModelPart headBlink;
    private final ModelPart leftWhisker;
    private final ModelPart rightWhisker;
    private final ModelPart eyeBrows;
    private final ModelPart leftBrow;
    private final ModelPart rightBrow;
    private final ModelPart hat;
    private final ModelPart hatStem;
    private final ModelPart tail;
    private final ModelPart tailPart;
    private final ModelPart tailSeg;
    private final ModelPart tailSegPart;
    private final ModelPart scatterGun;
    private final ModelPart scatterGunPart;

	public ScatterTailModel(ModelPart root) {
        super(root);
        neckBase = stemBase.getChild("neckBase");
        head = neckBase.getChild("head");
        headBlink = head.getChild("headBlink");
        leftWhisker = head.getChild("leftWhisker");
        rightWhisker = head.getChild("rightWhisker");
        eyeBrows = head.getChild("eyeBrows");
        leftBrow = eyeBrows.getChild("leftBrow");
        rightBrow = eyeBrows.getChild("rightBrow");
        hat = neckBase.getChild("hat");
        hatStem = hat.getChild("hatStem");
        tail = neckBase.getChild("tail");
        tailPart = tail.getChild("tailPart");
        tailSeg = tail.getChild("tailSeg");
        tailSegPart = tailSeg.getChild("tailSegPart");
        scatterGun = tailSeg.getChild("scatterGun");
        scatterGunPart = scatterGun.getChild("scatterGunPart");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();


        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 32).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

        PartDefinition neckBase = stemBase.addOrReplaceChild("neckBase", CubeListBuilder.create(), PartPose.offset(0, -1.25F, 0));

        PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -6, -3.5F, 8, 6, 7)
                .texOffs(23, 0).addBox(-2, -3, -5.5F, 4, 3, 2), PartPose.ZERO);
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 13).addBox(-4, -6, -3.5F, 8, 6, 7), PartPose.ZERO);
        head.addOrReplaceChild("leftWhisker", CubeListBuilder.create().texOffs(9, 58).addBox(0, -3, 0, 3, 3, 0), PartPose.offset(2, -1, -5));
        head.addOrReplaceChild("rightWhisker", CubeListBuilder.create().texOffs(9, 61).addBox(-3, -3, 0, 3, 3, 0), PartPose.offset(-2, -1, -5));

        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -3.5F));
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(35, 0).addBox(-1.25F, -1, -0.25F, 3, 1, 1), PartPose.offset(2.5F, 1, 0));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(35, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1), PartPose.offset(-2.5F, 1, 0));

        PartDefinition hat = neckBase.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 26).addBox(-4.5F, -4, -9, 9, 4, 9)
                .texOffs(-19, 39).addBox(-9.5F, 0, -14, 19, 0, 19), PartPose.offsetAndRotation(0, -1.75F, 4.5F, -0.3054F, 0, 0));
        hat.addOrReplaceChild("hatStem", CubeListBuilder.create().texOffs(0, 26).addBox(-1.5F, -4, 0, 3, 4, 0), PartPose.offsetAndRotation(0, -4, -4.5F, 0.5236F, 0, 0));

        PartDefinition tail = neckBase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.75F, 3.5F, -0.7854F, 0, 0));
        tail.addOrReplaceChild("tailPart", CubeListBuilder.create().texOffs(54, 38).addBox(-1, -6, -1, 2, 6, 2), PartPose.ZERO);

        PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -6, 0, 0.8727F, 0, 0));
        tailSeg.addOrReplaceChild("tailSegPart", CubeListBuilder.create().texOffs(50, 38).addBox(-0.5F, -5.74F, -0.5F, 1, 6, 1, new CubeDeformation(-0.01F)), PartPose.ZERO);

        PartDefinition scatterGun = tailSeg.addOrReplaceChild("scatterGun", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -5.75F, 0, 1.0908F, 0, 0));
        scatterGun.addOrReplaceChild("scatterGunPart", CubeListBuilder.create().texOffs(38, 38).addBox(-1.5F, -8.75F, -1.25F, 3, 7, 3)
                .texOffs(38, 54).addBox(-1, -4.5F, -1.75F, 2, 3, 1)
                .texOffs(38, 48).addBox(-2, -1.75F, -2, 4, 2, 4), PartPose.ZERO);
        
        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(1.75F, -0.5F, -1.75F, -0.1309F, -0.8727F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(-1.75F, -0.5F, -1.75F, -0.1309F, 0.8727F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 24).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(1.75F, -0.5F, 1.75F, -0.1309F, -2.2689F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 16).addBox(-3.5F, 0, -6, 7, 0, 8), PartPose.offsetAndRotation(-1.75F, -0.5F, 1.75F, -0.1309F, 2.2689F, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.isPlantAlive()) {
            neckBase.yRot += netHeadYaw * Mth.DEG_TO_RAD;
            neckBase.xRot += headPitch * Mth.DEG_TO_RAD * 0.5F;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
//        super.keyFramedAnim(entity, ageInTicks);
//        float i = (float) entity.getActionSpeed();
//        animate(entity.idleAnim, ScatterTailAnimation.leafIdle, ageInTicks, i);
//        animate(entity.dyingAnim, ScatterTailAnimation.deadOrDown, ageInTicks);
//        animate(entity.actionAnim1, ScatterTailAnimation.lobbing, ageInTicks, i);
//        animate(entity.actionAnim2, ScatterTailAnimation.shoot, ageInTicks, i);
//        if (entity.getMode()) {
//            animate(entity.actionAnim3, ScatterTailAnimation.burstMode, ageInTicks, i);
//        } else {
//            animate(entity.idleAnim, ScatterTailAnimation.idle, ageInTicks, i);
//        }
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, ScatterTailAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ScatterTailAnimation.idle, ageInTicks, i);
        animate(entity.idleAnim, ScatterTailAnimation.idleTail, ageInTicks, i);
        animate(entity.leafAnim, ScatterTailAnimation.leafIdle, ageInTicks, i);
        animate(entity.sitAnim, ScatterTailAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, ScatterTailAnimation.unSit, ageInTicks);
        animate(entity.dyingAnim, ScatterTailAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, ScatterTailAnimation.revive, ageInTicks);
        animate(entity.pottedAnim, ScatterTailAnimation.potted, ageInTicks);
        animate(entity.actionAnim, ScatterTailAnimation.lobbing, ageInTicks, i);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}