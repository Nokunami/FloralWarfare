package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class AbstractBaseZombieModel<T extends AbstractBrainMuncher> extends HierarchicalModel<T> {
	public final ModelPart bone;
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart jaw;
	public final ModelPart rightArm;
	public final ModelPart rightArmSeg;
	public final ModelPart leftArm;
	public final ModelPart leftArmSeg;
	public final ModelPart leftLeg;
	public final ModelPart rightLeg;

	public AbstractBaseZombieModel(ModelPart root) {
		bone = root.getChild("bone");
		body = bone.getChild("body");
		head = body.getChild("head");
		jaw = head.getChild("jaw");
		rightArm = body.getChild("rightArm");
		rightArmSeg = rightArm.getChild("rightArmSeg");
		leftArm = body.getChild("leftArm");
		leftArmSeg = leftArm.getChild("leftArmSeg");
		leftLeg = bone.getChild("leftLeg");
		rightLeg = bone.getChild("rightLeg");
	}

	public static MeshDefinition createMesh() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 2));

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -12, -2, 8, 12, 4, noDeform), PartPose.offsetAndRotation(0, -12, 0, 0.2182F, 0, 0));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -7.5F, -4, 8, 6, 8, noDeform)
                .texOffs(24, 0).addBox(-3, -2.5F, -3.99F, 6, 1, 0, noDeform), PartPose.offsetAndRotation(0, -11, -1, -0.1745F, 0, 0));
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(32, 0).addBox(-4, 0, -5.975F, 8, 4, 6, new CubeDeformation(-0.25F)), PartPose.offset(0, -3.5F, 2));

        PartDefinition leftArm = body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(36, 14).addBox(0, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offsetAndRotation(4, -11, 0, -0.2618F, 0, 0));
        leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(36, 23).addBox(-2, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(2, 5, 0));

        PartDefinition rightArm = body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(24, 14).addBox(-3, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offsetAndRotation(-4, -11, 0, -0.2618F, 0, 0));
        rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(24, 23).addBox(-1, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(-2, 5, 0));

		bone.addOrReplaceChild("leftLeg", CubeListBuilder.create()
                .texOffs(16, 32).addBox(-2, 0, -2, 4, 12, 4, noDeform)
                .texOffs(44, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
                .texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(2, -12, 0, 0.0873F, 0.3927F, 0));

		bone.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(0, 32)
                .addBox(-2, 0, -2, 4, 12, 4, noDeform)
                .texOffs(32, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
                .texOffs(0, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offset(-2, -12, 0));

		return meshdefinition;
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
	}

    public void resetPosRot() {
        FWModelUtils.defaultBone(bone);
        FWModelUtils.setDefaults(body, 0, -12, 0, 0.2182, 0, 0);
        FWModelUtils.setDefaults(head, 0, -11, -1, -0.1745, 0, 0);
        FWModelUtils.defaultPos(jaw, 0, -3.5, 2);
        FWModelUtils.setDefaults(leftArm, 4, -11, 0, -0.2618, 0, 0);
        FWModelUtils.defaultPos(leftArmSeg, 2, 5, 0);
        FWModelUtils.setDefaults(rightArm, -4, -11, 0, -0.2618, 0, 0);
        FWModelUtils.defaultPos(rightArmSeg, -2, 5, 0);
        FWModelUtils.setDefaults(leftLeg, 2, -12, 0, 0.0873, 0.3927, 0);
        FWModelUtils.defaultPos(rightLeg, -2, -12, 0);
    }

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return bone;
    }
}