package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.PuffShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.ail.PuffShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class PuffShroomModel<T extends PuffShroom> extends AbstractShroomModel<T> {
    private final ModelPart head;
    private final ModelPart barrel;
    private final ModelPart cap;

	public PuffShroomModel(ModelPart root) {
        super(root);
        head = stemBase.getChild("head");
        barrel = head.getChild("barrel");
        cap = stemBase.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 10).addBox(-2, -4, -2, 4, 4, 4, noDeform), PartPose.ZERO);
        head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(18, 0).addBox(-1, -2.75F, -2, 3, 3, 1, noDeform), PartPose.offset(-0.5F, -0.5F, -1));

        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create(), PartPose.offset(0, -3.5F, 0));
        cap.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -4, -3, 6, 4, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                bone.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                bone.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                cap.xRot = headPitch * ((float)Math.PI / 180F) * 0.15F;
                animate(entity.idleAnim, PuffShroomAnimation.idle, ageInTicks);
            }
            animate(entity.sleepingStartAnim, PuffShroomAnimation.sleepStart, ageInTicks);
            animate(entity.sleepingStopAnim, PuffShroomAnimation.sleepStop, ageInTicks);
            animate(entity.sleepingIdleAnim, PuffShroomAnimation.sleepIdle, ageInTicks);
            animate(entity.actionAnim1, PuffShroomAnimation.shoot, ageInTicks);
        }
        animate(entity.dyingAnim, PuffShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, PuffShroomAnimation.revive, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(barrel, -0.5, -0.5, -1);
        FWModelUtils.defaultPos(cap, 0, -3.5, 0);
    }
}