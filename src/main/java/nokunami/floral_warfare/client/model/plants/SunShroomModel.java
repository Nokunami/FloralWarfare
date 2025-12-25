package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.SunShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

public class SunShroomModel<T extends SunShroom> extends AbstractShroomModel<T> {
    private final ModelPart boneBig;
    private final ModelPart headBig;
    private final ModelPart capBig;
    private final ModelPart boneSmall;
    private final ModelPart headSmall;
    private final ModelPart capSmall;

	public SunShroomModel(ModelPart root) {
        super(root);
        boneBig = stemBase.getChild("boneBig");
        headBig = boneBig.getChild("headBig");
        capBig = boneBig.getChild("capBig");
        boneSmall = stemBase.getChild("boneSmall");
        headSmall = boneSmall.getChild("headSmall");
        capSmall = boneSmall.getChild("capSmall");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition boneBig = stemBase.addOrReplaceChild("boneBig", CubeListBuilder.create(), PartPose.ZERO);
        boneBig.addOrReplaceChild("headBig", CubeListBuilder.create().texOffs(0, 19).addBox(-4, -8, -4, 8, 8, 8, new CubeDeformation(0)), PartPose.ZERO);
        boneBig.addOrReplaceChild("capBig", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -7, -6, 12, 7, 12, new CubeDeformation(0)), PartPose.offset(0, -7.5F, 0));

        PartDefinition boneSmall = stemBase.addOrReplaceChild("boneSmall", CubeListBuilder.create(), PartPose.ZERO);
        boneSmall.addOrReplaceChild("headSmall", CubeListBuilder.create().texOffs(0, 48).addBox(-3, -6, -3, 6, 6, 6, new CubeDeformation(0)), PartPose.ZERO);
        boneSmall.addOrReplaceChild("capSmall", CubeListBuilder.create().texOffs(0, 35).addBox(-4, -5, -4, 8, 5, 8, new CubeDeformation(0)), PartPose.offset(0, -5.5F, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.dyingAnim, SunShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, SunShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim2, SunShroomAnimation.small, ageInTicks);
        animate(entity.actionAnim3, SunShroomAnimation.growUp, ageInTicks);
        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                animate(entity.idleAnim, SunShroomAnimation.idle, ageInTicks, !entity.isGrown() ? 1.67F : 1);
                if (entity.isGrown()) {
                    capBig.xRot = headPitch * ((float) Math.PI / 180F) * 0.15F;
                    headBig.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                    headBig.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                } else {
                    capSmall.xRot = headPitch * ((float) Math.PI / 180F) * 0.15F;
                    headSmall.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                    headSmall.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                }
            }
            animate(entity.sleepingStopAnim, SunShroomAnimation.sleepStop, ageInTicks);
            animate(entity.sleepingStartAnim, SunShroomAnimation.sleepStart, ageInTicks);
            animate(entity.sleepingIdleAnim, SunShroomAnimation.sleepIdle, ageInTicks);
            animate(entity.actionAnim1, SunShroomAnimation.produceSun, ageInTicks);
        }
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(boneBig);
        FWModelUtils.setDefaults(headBig);
        FWModelUtils.defaultPos(capBig, 0, -7.5, 0);
        FWModelUtils.setDefaults(boneSmall);
        FWModelUtils.setDefaults(headSmall);
        FWModelUtils.defaultPos(capSmall, 0, -5.5, 0);
    }
}