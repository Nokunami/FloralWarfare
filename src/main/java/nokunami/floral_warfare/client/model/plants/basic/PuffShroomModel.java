package nokunami.floral_warfare.client.model.plants.basic;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.PuffShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;

import java.util.List;

public class PuffShroomModel<T extends PuffShroom> extends AbstractShroomModel<T> {
    private final ModelPart head;
    private final ModelPart headBlink;
    private final ModelPart barrel;
    private final ModelPart cap;

	public PuffShroomModel(ModelPart root) {
        super(root);
        head = stemBase.getChild("head");
        headBlink = head.getChild("headBlink");
        barrel = head.getChild("barrel");
        cap = stemBase.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 13).addBox(-3, -5, -3, 6, 5, 6), PartPose.ZERO);
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(24, 13).addBox(-3, -5, -3, 6, 5, 6), PartPose.ZERO);
        head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(0, 24).addBox(-1.5F, -1.5F, -1.5F, 3, 3, 3), PartPose.offset(0, -1.75F, -3));
        stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -4, 8, 5, 8), PartPose.offsetAndRotation(0, -3.5F, 0, -0.2618F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.canPerformActions()) {
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        animate(entity.spawnAnim, PuffShroomAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, PuffShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, PuffShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, PuffShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, PuffShroomAnimation.shoot, ageInTicks);
        animate(entity.sleepStartAnim, PuffShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, PuffShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, PuffShroomAnimation.sleepIdle, ageInTicks);
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}