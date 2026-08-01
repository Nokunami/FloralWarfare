package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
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
import nokunami.floral_warfare.client.animations.entity.DoomShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;

import java.util.List;

public class DoomShroomModel<T extends DoomShroom> extends AbstractShroomModel<T> {
	protected final ModelPart head;
	protected final ModelPart cap;
    protected final ModelPart capBlink;

	public DoomShroomModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
        capBlink = cap.getChild("capBlink");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-5, -12, -5, 10, 12, 10), PartPose.ZERO);
        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -7, -8, 16, 7, 16), PartPose.offset(0, -9.5F, 0));
        cap.addOrReplaceChild("capBlink", CubeListBuilder.create().texOffs(0, 45).addBox(-8, -7, -8, 16, 7, 16), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 128, 128);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.canPerformActions()) {
            boolean lookingDown = headPitch > 0;
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            float boneXRot = headPitch * ((float)Math.PI / 180F) * -0.125F;
            if (lookingDown) boneXRot = headPitch * ((float)Math.PI / 180F) * 0.5F;
            bone.xRot += boneXRot;
            cap.xRot += headPitch * ((float)Math.PI / 180F) * (lookingDown ? 0.1F : 0.5F);
            float head = Mth.clamp(headPitch * ((float) Math.PI / 180F) * 2F, -2, 0);
            if (lookingDown) head = Mth.clamp(headPitch * ((float) Math.PI / 180F) * -2F, -2, 0);
            cap.y -= head;
//            cap.y -= Mth.clamp(headPitch * ((float) Math.PI / 180F) * 2F, -2, 0);
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, DoomShroomAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, DoomShroomAnimation.idle, ageInTicks, i);
        animate(entity.dyingAnim, DoomShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, DoomShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, DoomShroomAnimation.explode, ageInTicks, i);
        animate(entity.actionAnim2, DoomShroomAnimation.attack, ageInTicks, i);
        animate(entity.sleepStartAnim, DoomShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, DoomShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, DoomShroomAnimation.sleepIdle, ageInTicks);
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(capBlink); }
}