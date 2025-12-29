package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.DoomShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.bombard.DoomShroom;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class DoomShroomModel<T extends DoomShroom> extends AbstractShroomModel<T> {
	private final ModelPart head;
	private final ModelPart cap;

	public DoomShroomModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-5, -10, -5, 10, 10, 10, noDeform), PartPose.ZERO);
        stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -7, -8, 16, 7, 16, noDeform), PartPose.offset(0, -9.5F, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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
        animate(entity.idleAnim, DoomShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, DoomShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, DoomShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, DoomShroomAnimation.explode, ageInTicks);
        animate(entity.actionAnim2, DoomShroomAnimation.attack, ageInTicks);
        animate(entity.sleepStartAnim, DoomShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, DoomShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, DoomShroomAnimation.sleepIdle, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(cap, 0, -9.5, 0);
    }
}