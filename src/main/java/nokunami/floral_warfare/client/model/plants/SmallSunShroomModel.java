package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.SmallSunShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class SmallSunShroomModel<T extends SunShroom> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart head;
	private final ModelPart cap;

	public SmallSunShroomModel(ModelPart root) {
		bone = root.getChild("bone");
		head = bone.getChild("head");
		cap = head.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 13).addBox(-3, -6, -3, 6, 6, 6, noDeform), PartPose.ZERO);
        head.addOrReplaceChild("cap", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -5, -4, 8, 5, 8, noDeform), PartPose.offset(0, -5.5F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        FWModelUtils.defaultBone(bone);
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(cap, 0, -5.5, 0);

        animate(entity.dyingAnim, SmallSunShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim2, SmallSunShroomAnimation.growUp, ageInTicks);
        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                bone.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                bone.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                cap.xRot = headPitch * ((float)Math.PI / 180F) * 0.15F;
                animate(entity.idleAnim, SmallSunShroomAnimation.idle, ageInTicks);
            }
            animate(entity.sleepingStopAnim, SmallSunShroomAnimation.sleepStop, ageInTicks);
            animate(entity.sleepingStartAnim, SmallSunShroomAnimation.sleepStart, ageInTicks);
            animate(entity.sleepingIdleAnim, SmallSunShroomAnimation.sleepIdle, ageInTicks);
            animate(entity.actionAnim1, SmallSunShroomAnimation.produceSun, ageInTicks);
        }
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