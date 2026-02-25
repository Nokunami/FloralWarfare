package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import nokunami.floral_warfare.client.animations.AbstractBaseZombieAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.ZombieHeadedModel;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class AbstractBaseZombieModel<T extends AbstractBrainMuncher> extends FWHierarchicalModel<T> implements ZombieHeadedModel, ArmedModel {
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

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -12, -2, 8, 12, 4, noDeform), PartPose.offset(0, -12, 0));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -9.5F, -4, 8, 8, 8, new CubeDeformation(0.01F)), PartPose.offset(0, -10.5F, 0));
		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(32, 0).addBox(-4, -2, -5, 8, 6, 6, new CubeDeformation(-0.25F)), PartPose.offset(0, -5, 1));

		PartDefinition leftArm = body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(48, 14).addBox(0, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offset(4, -11, 0));
		leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(48, 23).addBox(-2, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(2, 5, 0));

		PartDefinition rightArm = body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(24, 16).addBox(-3, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offset(-4, -11, 0));
		rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(36, 16).addBox(-1, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(-2, 5, 0));

		bone.addOrReplaceChild("leftLeg", CubeListBuilder.create()
				.texOffs(16, 32).addBox(-2, 0, -2, 4, 12, 4, noDeform)
				.texOffs(44, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
				.texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offset(2, -12, 0));

		bone.addOrReplaceChild("rightLeg", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-2, 0, -2, 4, 12, 4, noDeform)
				.texOffs(32, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
				.texOffs(0, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offset(-2, -12, 0));

		return meshdefinition;
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		float f = 1;
		if (flag) {
			f = (float) entity.getDeltaMovement().lengthSqr();
			f /= 0.2F;
			f *= f * f;
		}

		if (f < 1) {
			f = 1;
		}
		head.xRot += headPitch * ((float)Math.PI / 180F);
		head.yRot += netHeadYaw * ((float)Math.PI / 180F);
		if (entity.walkAnimation.speed() > 0.01) {
			leftArm.xRot -= limbSwingAmount;
			rightArm.xRot -= limbSwingAmount;
		}
		leftLeg.xRot += Mth.cos(limbSwing * 0.6662F ) * 1.4F * limbSwingAmount / f;
		leftLeg.y += Mth.cos(limbSwing * 0.6662F ) * 1.4F * limbSwingAmount / f;
		rightLeg.xRot += Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount / f;
		rightLeg.y += Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount / f;
		animate(entity.mouthAnim, AbstractBaseZombieAnimation.mouthAnim, ageInTicks);
    }

    public void resetPosRot(float partialTicks, T entity) {
		setBone(bone);
		setPart(body).pos(0, -12, 0);
		setPart(head).pos(0, -10.5, -0);
		setPart(jaw).pos(0, -5, 1);
		setPart(leftArm).pos(4, -11, 0);
		setPart(leftArmSeg).pos(2, 5, 0);
		setPart(rightArm).pos(-4, -11, 0);
		setPart(rightArmSeg).pos(-2, 5, 0);
		setPart(leftLeg).pos(2, -12, 0);
		setPart(rightLeg).pos(-2, -12, 0);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return bone;
    }

	@Override
	public @NotNull ModelPart getHead() {
//		setPart(head).posRot(0, 11, -1, 0.1745, 0, 0);

//		head.offsetPos(new Vector3f(0, 11, -1));
//		head.offsetRotation(new Vector3f(0.1745F, 0, 0));

		setPart(head).posOS(0, 10.5, 0);
		return head;
	}

	@Override
	public void translateToHead(PoseStack poseStack) {
		setPart(getHead()).posOS(0, 0.5, 0.1);
		poseStack.translate(0, -0.025, 0);
//		setPart(getHead()).posRot(0, 15, 0, 0.1745F, 0, 0);
//		setPart(getHead()).posRotOS(0, 11, -1, 0.1745, 0, 0);
//		poseStack.mulPose(Axis.YP.rotation(getHead().yRot));

//		poseStack.translate(0, 0.5125, -0.01);
//		poseStack.translate(0, 0.55, -0.01);
//		poseStack.translate(0, 0, -0.0125);
		poseStack.mulPose(Axis.XP.rotationDegrees(12.5F));
		poseStack.translate(0, 0.5125, -0.125);
		getHead().translateAndRotate(poseStack);
		poseStack.mulPose(Axis.YP.rotationDegrees(180));
		float f = 0.625F;
		poseStack.scale(f, -f, -f);
	}

	protected ModelPart getArm(HumanoidArm arm) { return arm == HumanoidArm.LEFT ? leftArm : rightArm; }

	protected ModelPart getArmSeg(boolean arm) { return arm ? leftArmSeg : rightArmSeg; }

	@Override
	public void translateToHand(@NotNull HumanoidArm arm, @NotNull PoseStack poseStack) {
		int l = arm == HumanoidArm.LEFT ? 1 : -1;
		setPart(getArm(arm)).posRotOS(l * 0.25, 13, 0, 0.2618, 0, 0);
		getArm(arm).translateAndRotate(poseStack);
	}

	public void degradation(T entity) {
		boolean left = entity.getMainArm() == HumanoidArm.LEFT;
		getArmSeg(left).visible = entity.getDetachArm() < 2;
		getArmSeg(!left).visible = true;
		head.visible = entity.getDetachHead() < 2;
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		degradation(entity);
	}
}