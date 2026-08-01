package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.IceShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;

import java.util.List;

public class IceShroomModel<T extends IceShroom> extends AbstractShroomModel<T> {
    protected final ModelPart iceBase;
    protected final ModelPart frontLeftPatch;
    protected final ModelPart frontRightPatch;
    protected final ModelPart backLeftPatch;
    protected final ModelPart backRightPatch;
    protected final ModelPart head;
    protected final ModelPart headBlink;
    protected final ModelPart cap;
    protected final ModelPart capSeg;

	public IceShroomModel(ModelPart root) {
        super(root);
        iceBase = stemBase.getChild("iceBase");
        frontLeftPatch = iceBase.getChild("frontLeftPatch");
        frontRightPatch = iceBase.getChild("frontRightPatch");
        backLeftPatch = iceBase.getChild("backLeftPatch");
        backRightPatch = iceBase.getChild("backRightPatch");
        head = stemBase.getChild("head");
        headBlink = head.getChild("headBlink");
        cap = stemBase.getChild("cap");
        capSeg = cap.getChild("capSeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

//        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 17).addBox(-6, -8, -6, 12, 8, 12, noDeform), PartPose.ZERO);
//        head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 37).addBox(-12, -13, -3, 12, 12, 1, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(6, 2, -7, -1.5708F, 0, 0));
//
//        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -1, -8, 16, 1, 16, noDeform)
//                .texOffs(64, 0).addBox(-8, -5, -8, 16, 9, 16, noDeform)
//                .texOffs(72, 25).addBox(-7, -6, -7, 14, 2, 14, noDeform)
//                .texOffs(96, 41).addBox(-4, -7, -4, 8, 3, 8, noDeform), PartPose.offset(0, -7.5F, 0));
//        cap.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(62, 41).addBox(-13, -14, -3, 14, 14, 3, noDeform), PartPose.offsetAndRotation(6, -1, -7, -1.5708F, 0, 0));

        PartDefinition iceBase = stemBase.addOrReplaceChild("iceBase", CubeListBuilder.create(), PartPose.ZERO);

        iceBase.addOrReplaceChild("frontLeftPatch", CubeListBuilder.create().texOffs(0, 60).addBox(2, -1.5F, -7, 5, 2, 4)
                .texOffs(0, 66).addBox(5, -2.5F, -7, 2, 1, 2), PartPose.ZERO);
        iceBase.addOrReplaceChild("frontRightPatch", CubeListBuilder.create().texOffs(18, 60).addBox(-7, -1.5F, -7, 5, 2, 2)
                .texOffs(18, 64).addBox(-7, -2.5F, -5, 2, 3, 2), PartPose.ZERO);
        iceBase.addOrReplaceChild("backLeftPatch", CubeListBuilder.create().texOffs(0, 76).addBox(5, -1.5F, 5, 2, 2, 2)
                .texOffs(0, 80).addBox(5, -2.5F, 2, 2, 3, 2), PartPose.ZERO);
        iceBase.addOrReplaceChild("backRightPatch", CubeListBuilder.create().texOffs(16, 76).addBox(-7, -1.5F, 2, 5, 2, 5)
                .texOffs(16, 83).addBox(-7, -2.5F, 2, 2, 1, 2), PartPose.ZERO);

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 18).addBox(-6, -9, -6, 12, 9, 12), PartPose.ZERO);
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 39).addBox(-6, -9, -6, 12, 9, 12), PartPose.ZERO);

        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -2, -8, 16, 2, 16)
                .texOffs(64, 0).addBox(-8, -6, -8, 16, 4, 16)
                .texOffs(64, 20).addBox(-7, 0, -7, 14, 3, 14), PartPose.offset(0, -8.25F, 0));
        cap.addOrReplaceChild("capSeg", CubeListBuilder.create().texOffs(64, 53).addBox(-6, -8, -6, 12, 3, 12)
                .texOffs(64, 37).addBox(-6, -5, -6, 12, 4, 12)
                .texOffs(64, 68).addBox(-4, -9, -4, 8, 4, 8), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.canPerformActions()) {
            stemBase.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            stemBase.xRot += (headPitch * ((float)Math.PI / 180F) * 0.25F);
            cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, IceShroomAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, IceShroomAnimation.idle, ageInTicks, i);
        animate(entity.sitAnim, IceShroomAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, IceShroomAnimation.unSit, ageInTicks);
        animate(entity.dyingAnim, IceShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, IceShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, IceShroomAnimation.explode, ageInTicks, i);
//        animate(entity.actionAnim2, IceShroomAnimation.attack, ageInTicks, i);
        animate(entity.sleepStartAnim, IceShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, IceShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, IceShroomAnimation.sleepIdle, ageInTicks);
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}