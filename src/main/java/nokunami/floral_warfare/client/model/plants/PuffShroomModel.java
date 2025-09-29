package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.PuffShroomAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.ail.PuffShroom;
import org.jetbrains.annotations.NotNull;

public class PuffShroomModel<T extends PuffShroom> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart head;
	private final ModelPart barrel;
	private final ModelPart cap;

	public PuffShroomModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.head = this.bone.getChild("head");
		this.barrel = this.head.getChild("barrel");
		this.cap = this.head.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -2.75F, -2.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, -0.5F, -1.0F));
        PartDefinition cap = head.addOrReplaceChild("cap", CubeListBuilder.create(), PartPose.offset(0.0F, -3.5F, 0.0F));
        PartDefinition cube_r1 = cap.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -4.0F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        ModelHelper.setDefaults(bone, 0, 24, 0);
        ModelHelper.setDefaults(head);
        ModelHelper.setDefaults(barrel, -0.5, -0.5, -1);
        ModelHelper.setDefaults(cap, 0, -3.5, 0);

        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                this.bone.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                this.bone.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                this.cap.xRot = headPitch * ((float)Math.PI / 180F) * 0.15F;
                this.animate(entity.idleAnim, PuffShroomAnimation.idle, ageInTicks);
            }
            this.animate(entity.sleepingStop, PuffShroomAnimation.stopSleep, ageInTicks);
            this.animate(entity.sleepingStart, PuffShroomAnimation.startSleep, ageInTicks);
            this.animate(entity.sleeping, PuffShroomAnimation.sleeping, ageInTicks);
            this.animate(entity.actionAnim1, PuffShroomAnimation.shoot, ageInTicks);
        }
        this.animate(entity.dyingAnim, PuffShroomAnimation.deadOrDown, ageInTicks);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return bone;
    }
}