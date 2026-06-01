package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.IceShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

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
        if (entity.canPerformActions()) {
            stemBase.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            stemBase.xRot += (headPitch * ((float)Math.PI / 180F) * 0.25F);
            cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
        animate(entity.idleAnim, IceShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, IceShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, IceShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, IceShroomAnimation.explode, ageInTicks);
        animate(entity.actionAnim2, IceShroomAnimation.attack, ageInTicks);
        animate(entity.sleepStartAnim, IceShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, IceShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, IceShroomAnimation.sleepIdle, ageInTicks);
    }

//    @Override
//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setZero(head);
//        setPart(cap).pos(0, -7.5, 0);
//    }
}