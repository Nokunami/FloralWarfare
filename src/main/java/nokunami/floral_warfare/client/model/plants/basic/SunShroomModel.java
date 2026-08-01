package nokunami.floral_warfare.client.model.plants.basic;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.SunShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SunShroom;

import java.util.List;

public class SunShroomModel<T extends SunShroom> extends AbstractShroomModel<T> {
    protected final ModelPart boneBig;
    protected final ModelPart headBig;
    protected final ModelPart headBlinkBig;
    protected final ModelPart capBig;
    protected final ModelPart boneSmall;
    protected final ModelPart headSmall;
    protected final ModelPart headBlinkSmall;
    protected final ModelPart capSmall;

	public SunShroomModel(ModelPart root) {
        super(root);
        boneBig = stemBase.getChild("boneBig");
        headBig = boneBig.getChild("headBig");
        headBlinkBig = headBig.getChild("headBlinkBig");
        capBig = boneBig.getChild("capBig");
        boneSmall = stemBase.getChild("boneSmall");
        headSmall = boneSmall.getChild("headSmall");
        headBlinkSmall = headSmall.getChild("headBlinkSmall");
        capSmall = boneSmall.getChild("capSmall");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition boneBig = stemBase.addOrReplaceChild("boneBig", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition headBig = boneBig.addOrReplaceChild("headBig", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -8, -4, 8, 8, 8), PartPose.ZERO);
        headBig.addOrReplaceChild("headBlinkBig", CubeListBuilder.create().texOffs(32, 19).addBox(-4, -8, -4, 8, 8, 8), PartPose.ZERO);
        boneBig.addOrReplaceChild("capBig", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -7, -6, 12, 7, 12), PartPose.offset(0, -7.5F, 0));

        PartDefinition boneSmall = stemBase.addOrReplaceChild("boneSmall", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition headSmall = boneSmall.addOrReplaceChild("headSmall", CubeListBuilder.create().texOffs(0, 48).addBox(-3, -6, -3, 6, 6, 6), PartPose.ZERO);
        headSmall.addOrReplaceChild("headBlinkSmall", CubeListBuilder.create().texOffs(24, 48).addBox(-3, -6, -3, 6, 6, 6), PartPose.ZERO);
        boneSmall.addOrReplaceChild("capSmall", CubeListBuilder.create().texOffs(0, 35).addBox(-4, -5, -4, 8, 5, 8), PartPose.offset(0, -5.5F, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.canPerformActions()) {
            if (entity.getGrowthStage() == 0) {
                capBig.xRot += headPitch * ((float) Math.PI / 180F) * 0.15F;
                boneBig.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                boneBig.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            } else {
                capSmall.xRot += headPitch * ((float) Math.PI / 180F) * 0.15F;
                boneSmall.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                boneSmall.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            }
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, SunShroomAnimation.spawn, ageInTicks);
//        animate(entity.idleAnim, SunShroomAnimation.idle, ageInTicks, !entity.isGrown() ? 1.67F : 1);
        animate(entity.idleAnim, SunShroomAnimation.idle, ageInTicks, i);
        animate(entity.dyingAnim, SunShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, SunShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, SunShroomAnimation.produceSun, ageInTicks, i);
        animate(entity.actionAnim2, SunShroomAnimation.small, ageInTicks);
        animate(entity.actionAnim3, SunShroomAnimation.growUp, ageInTicks);
        animate(entity.sleepStartAnim, SunShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, SunShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, SunShroomAnimation.sleepIdle, ageInTicks, i);
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlinkBig, headBlinkSmall); }
}