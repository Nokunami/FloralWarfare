package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.entity.ScaredyShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;

import java.util.List;

public class ScaredyShroomModel<T extends ScaredyShroom> extends AbstractShroomModel<T> {
    protected final ModelPart head;
    protected final ModelPart eyeBrows;
    protected final ModelPart leftBrow;
    protected final ModelPart rightBrow;
    protected final ModelPart base;
    protected final ModelPart headBlink;
    protected final ModelPart barrel;
    protected final ModelPart scared;
    protected final ModelPart cap;
    protected final ModelPart capBase;

	public ScaredyShroomModel(ModelPart root) {
        super(root);
        head = stemBase.getChild("head");
        eyeBrows = head.getChild("eyeBrows");
        leftBrow = eyeBrows.getChild("leftBrow");
        rightBrow = eyeBrows.getChild("rightBrow");
        base = head.getChild("base");
        headBlink = base.getChild("headBlink");
        barrel = base.getChild("barrel");
        scared = head.getChild("scared");
        cap = stemBase.getChild("cap");
        capBase = cap.getChild("capBase");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -11.5F, -2.5F));

        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 19).addBox(0, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(0.5F, 0, -0.25F, 0, 0, 0.2618F));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 21).addBox(-3, -2, 0, 3, 2, 0), PartPose.offsetAndRotation(-0.5F, 0, -0.25F, 0, 0, -0.2618F));

        PartDefinition base = head.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -14, -2.5F, 5, 14, 5), PartPose.ZERO);
        base.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(30, 0).addBox(-2.5F, -14, -2.5F, 5, 14, 5), PartPose.ZERO);
        base.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -1.5F, 3, 3, 2), PartPose.offset(0, -7.5F, -2.5F));
        head.addOrReplaceChild("scared", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -6, -2.5F, 5, 6, 5, new CubeDeformation(-0.001F)), PartPose.offset(0, -8, 0));

        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 35).addBox(-6, -3, -6, 12, 3, 12)
                .texOffs(0, 51).addBox(-4, -2, -5.975F, 8, 2, 9), PartPose.offsetAndRotation(0, -11, 0, -0.2182F, 0, 0));
        cap.addOrReplaceChild("capBase", CubeListBuilder.create().texOffs(0, 19).addBox(-5, -5, -5, 10, 6, 10), PartPose.offsetAndRotation(0, -2.75F, 0, -0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.canPerformActions()) {
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.5F;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, ScaredyShroomAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ScaredyShroomAnimation.idle, ageInTicks, i);
        animate(entity.dyingAnim, ScaredyShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, ScaredyShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, ScaredyShroomAnimation.shoot, ageInTicks, i);
        animate(entity.hidingAnim, ScaredyShroomAnimation.hideStart, ageInTicks);
        animate(entity.unhideAnim, ScaredyShroomAnimation.hideStop, ageInTicks);
        animate(entity.sleepStartAnim, ScaredyShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, ScaredyShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, ScaredyShroomAnimation.sleepIdle, ageInTicks);
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}