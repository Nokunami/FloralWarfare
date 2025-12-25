package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.IceShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.winter.IceShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.*;

public class IceShroomModel<T extends IceShroom> extends AbstractShroomModel<T> {
    private final ModelPart head;
    private final ModelPart cap;

	public IceShroomModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 17).addBox(-6, -8, -6, 12, 8, 12, noDeform), PartPose.ZERO);
        head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 37).addBox(-12, -13, -3, 12, 12, 1, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(6, 2, -7, -1.5708F, 0, 0));

        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -1, -8, 16, 1, 16, noDeform)
                .texOffs(64, 0).addBox(-8, -5, -8, 16, 9, 16, noDeform)
                .texOffs(72, 25).addBox(-7, -6, -7, 14, 2, 14, noDeform)
                .texOffs(96, 41).addBox(-4, -7, -4, 8, 3, 8, noDeform), PartPose.offset(0, -7.5F, 0));
        cap.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(62, 41).addBox(-13, -14, -3, 14, 14, 3, noDeform), PartPose.offsetAndRotation(6, -1, -7, -1.5708F, 0, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        boolean walking = entity.walkAnimation.isMoving();
        float limit = 1.5F;
        if (flag) {
            limit = (float)entity.getDeltaMovement().lengthSqr();
            limit /= 0.25F;
            limit *= limit * limit;
        }

        float rot1 = 2F;
        float rot12 = 0.2F;
        float rot2 = 0.25F;
        float swingM1 = 1F;
        float[] sinRot = sinValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 2, limit);
        float[] cosRot11 = cosValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 2, limit);
        float[] cosRot111 = cosValues(-limbSwing, 0.5F, -limbSwing, swingM1, 2, limbSwingAmount, rot12, limit);
        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
        float sinRot12 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot12 / limit;
        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
        float cosRot1 = (Math.max(0, Mth.cos(-limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
        float cosRot12 = (Math.max(0, Mth.cos(-limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot12 / limit;
        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;


        float bodSwing = entity.bodyRotation.position();
        float bodSwingAmount = entity.bodyRotation.speed();
        float bRot = (Math.max(0, Mth.cos(-bodSwing * swingM1)) + Math.min(0, Mth.cos(-bodSwing * swingM1))) * 2 * bodSwingAmount * rot2 / limit;

        if (entity.isPlantAlive()) {
//            bone.y += limbSwing;
//            bone.y -= sinRot1;
//            bone.y -= sinRot[0];
//            bone.z -= sinRot2;
//            bone.z -= sinRot[1];
//            bone.yScale -= cosRot12;
//            bone.yScale -= cosRot111[0];
//            stemBase.xRot += cosRot1;
            if (!entity.isPlantSleeping()) {
                stemBase.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                stemBase.xRot += (headPitch * ((float)Math.PI / 180F) * 0.25F);
                cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
            }
        }
        animate(entity.idleAnim, IceShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, IceShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, IceShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, IceShroomAnimation.explode, ageInTicks);
        animate(entity.actionAnim2, IceShroomAnimation.attack, ageInTicks);
        animate(entity.sleepingStartAnim, IceShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepingStopAnim, IceShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepingIdleAnim, IceShroomAnimation.sleepIdle, ageInTicks);
    }

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(cap, 0, -7.5, 0);
    }
}