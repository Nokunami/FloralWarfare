package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import nokunami.floral_warfare.api.client.IArmorWearer;
import nokunami.floral_warfare.api.client.ICustomHeadedModel;
import nokunami.floral_warfare.client.animations.AbstractBaseZombieAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

public class AbstractBaseZombieModel<T extends AbstractBrainMuncher> extends FWHierarchicalModel<T> implements ICustomHeadedModel, ArmedModel, IArmorWearer {
	protected final ModelPart bone;
	protected final ModelPart body;
	protected final ModelPart head;
	protected final ModelPart jaw;
	protected final ModelPart rightArm;
	protected final ModelPart rightArmSeg;
	protected final ModelPart leftArm;
	protected final ModelPart leftArmSeg;
	protected final ModelPart leftLeg;
	protected final ModelPart rightLeg;

	public AbstractBaseZombieModel(ModelPart root) {
		super(root);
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

//		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 2));
//
//		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -12, -2, 8, 12, 4, noDeform), PartPose.offset(0, -12, 0));
//
//		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -9.5F, -4, 8, 8, 8, new CubeDeformation(0.01F)), PartPose.offset(0, -10.5F, 0));
//		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(32, 0).addBox(-4, -2, -5, 8, 6, 6, new CubeDeformation(-0.25F)), PartPose.offset(0, -5, 1));
//
//		PartDefinition leftArm = body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(48, 14).addBox(0, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offset(4, -11, 0));
//		leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(48, 23).addBox(-2, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(2, 5, 0));
//
//		PartDefinition rightArm = body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(24, 16).addBox(-3, -1, -1.5F, 3, 6, 3, noDeform), PartPose.offset(-4, -11, 0));
//		rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(36, 16).addBox(-1, 0, -1.5F, 3, 6, 3, noDeform), PartPose.offset(-2, 5, 0));
//
//		bone.addOrReplaceChild("leftLeg", CubeListBuilder.create()
//				.texOffs(16, 32).addBox(-2, 0, -2, 4, 12, 4, noDeform)
//				.texOffs(44, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
//				.texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offset(2, -12, 0));
//
//		bone.addOrReplaceChild("rightLeg", CubeListBuilder.create()
//				.texOffs(0, 32).addBox(-2, 0, -2, 4, 12, 4, noDeform)
//				.texOffs(32, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3, noDeform)
//				.texOffs(0, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offset(-2, -12, 0));


		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 2));

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -12, -2, 8, 12, 4), PartPose.offsetAndRotation(0, -12, 0, 0.2182F, 0, 0));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -9.5F, -4, 8, 8, 8, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0, -10.5F, 0, -0.0873F, 0, 0));
		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(32, 0).addBox(-4, -2, -5, 8, 6, 6, new CubeDeformation(-0.25F)), PartPose.offset(0, -5, 1));

		PartDefinition leftArm = body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(44, 12).addBox(0, -1, -1.5F, 3, 6, 3), PartPose.offsetAndRotation(4, -11, 0, -0.2618F, 0, 0));
		leftArm.addOrReplaceChild("leftArmSeg", CubeListBuilder.create().texOffs(44, 21).addBox(-2, 0, -1.5F, 3, 6, 3), PartPose.offset(2, 5, 0));

		PartDefinition rightArm = body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(32, 12).addBox(-3, -1, -1.5F, 3, 6, 3), PartPose.offsetAndRotation(-4, -11, 0, -0.2618F, 0, 0));
		rightArm.addOrReplaceChild("rightArmSeg", CubeListBuilder.create().texOffs(32, 21).addBox(-1, 0, -1.5F, 3, 6, 3), PartPose.offset(-2, 5, 0));

		bone.addOrReplaceChild("leftLeg", CubeListBuilder.create().texOffs(16, 32).addBox(-2, 0, -2, 4, 12, 4)
				.texOffs(44, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3)
				.texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(2, -12, 0, 0.0873F, 0.4363F, 0));

		bone.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(0, 32).addBox(-2, 0, -2, 4, 12, 4)
				.texOffs(32, 32).addBox(-1.5F, 0.025F, -1.5F, 3, 12, 3)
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
//		if (entity.walkAnimation.speed() > 0.01) {
//			leftArm.xRot -= limbSwingAmount;
//			rightArm.xRot -= limbSwingAmount;
//		}

//		leftLeg.xRot += Mth.cos(limbSwing * 0.6662F ) * 1.4F * limbSwingAmount / f;
//		leftLeg.y += Mth.cos(limbSwing * 0.6662F ) * 1.4F * limbSwingAmount / f;
//		rightLeg.xRot += Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount / f;
//		rightLeg.y += Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount / f;
		animate(entity.mouthAnim, AbstractBaseZombieAnimation.mouthAnim, ageInTicks);
    }

	@Override public @NotNull ModelPart getHead() { return head; }

	@Override
	public void translateToHead(PoseStack poseStack) {
		poseStack.translate(0, 0, 0);
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		head.translateAndRotate(poseStack);
		poseStack.mulPose((new Quaternionf()).rotateX((float) Math.PI));
		poseStack.mulPose((new Quaternionf()).rotateY((float) Math.PI));
		poseStack.scale(0.625F, 0.625F, 0.625F);
	}

	protected ModelPart getArm(HumanoidArm arm) { return arm == HumanoidArm.LEFT ? leftArm : rightArm; }

	protected ModelPart getArmSeg(boolean arm) { return arm ? leftArmSeg : rightArmSeg; }

	@Override
	public void translateToHand(@NotNull HumanoidArm arm, @NotNull PoseStack poseStack) {
//		int l = arm == HumanoidArm.LEFT ? 1 : -1;
//		setPart(getArm(arm)).posRotOS(l * 0.25, 13, 0, 0.2618, 0, 0);
//		getArm(arm).translateAndRotate(poseStack);


//		poseStack.translate(0, 0.0625F, 0.1875F);
//		poseStack.mulPose(Axis.XP.rotation(getArm(arm).xRot));
//		poseStack.scale(0.7F, 0.7F, 0.7F);

		int l = arm == HumanoidArm.LEFT ? 1 : -1;
		poseStack.translate(0.025 * l, 1.5, 0.1);
		root.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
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
//		float leafSwing = properties.leafSwing();
//		float leafSwingAmount = properties.leafSwingAmount();
//		float bodyRot = properties.bodyRotation();
//		float bodyRotAmount = properties.bodyRotationAmount();
//		float fall = properties.fall();

//		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
//		leafSwing *= 0.8F;

//		float s1 = Mth.cos(leafSwing) * lfsm;
//		float s11 = Math.min(0, s1);
//		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
//		float s11p = Math.min(0, s1p);

//		float s2 = Mth.sin(leafSwing) * lfsm;
//		float s21 = Math.min(0, s2);
//		float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
//		float s21p = Math.min(0, s2p);

//		float l1 = (s11 * 2) + (s11p * -0.5F);
//		float r1 = (s11p * 2) + (s11 * -0.5F);

//		float brsm = Math.min(0.5F, 3 * bodyRotAmount);

//		float b1 = Mth.cos(bodyRot) * brsm;
//		float b11 = Math.min(0, b1);
//		float b1p = Mth.cos(bodyRot + Mth.PI) * brsm;
//		float b11p = Math.min(0, b1p);

//		float b2 = Mth.sin(bodyRot) * brsm;
//		float b21 = Math.min(0, b2);
//		float b2p = Mth.sin(bodyRot + Mth.PI) * brsm;
//		float b21p = Math.min(0, b2p);

		float lfsm = Math.min(0.5F, 3 * limbSwingAmount);
		limbSwing *= 0.8F;

		float s1 = Mth.cos(limbSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(limbSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float s2 = Mth.sin(limbSwing) * lfsm;
		float s21 = Math.min(0, s2);
		float s2p = Mth.sin(limbSwing + Mth.PI) * lfsm;
		float s21p = Math.min(0, s2p);

		jaw.y += lfsm;

		body.xRot += s2p * 0.2F;

		boolean mainArm = getArm(entity.getMainArm()) == rightArm;
		boolean emptyMain = entity.getMainHandItem().isEmpty() && mainArm;
		boolean emptyOff = entity.getOffhandItem().isEmpty() && !mainArm;

		if (!entity.getMainHandItem().isEmpty())
			getArm(entity.getMainArm()).xRot -= 1.309F;
		if (!entity.getOffhandItem().isEmpty())
			getArm(entity.getMainArm().getOpposite()).xRot -= 1.309F;

		if (entity.getMainHandItem().isEmpty()) {
			getArm(entity.getMainArm()).xRot -= lfsm * 1.5F;
			getArm(entity.getMainArm()).xRot -= s1 * 0.25F;
		}
		if (entity.getOffhandItem().isEmpty()) {
			getArm(entity.getMainArm().getOpposite()).xRot -= lfsm * 1.5F;
			getArm(entity.getMainArm().getOpposite()).xRot -= s1 * 0.25F;
		}

		body.xRot += s2p * 0.25F;
		body.yRot += s1p * 0.3F;

		leftLeg.y += s11;
		leftLeg.xRot += s1p;
		leftLeg.yRot += s21p;

		rightLeg.y += s21;
		rightLeg.xRot += s1;
		rightLeg.yRot += s11p * 0.1F;

		degradation(entity);
	}

	@Override
	public void translateToHead(ModelPart part, PoseStack poseStack) {
		poseStack.translate(0, -0.125, 0);
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		head.translateAndRotate(poseStack);
	}

	@Override
	public void translateToChest(ModelPart part, PoseStack poseStack) {
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		poseStack.translate(0, -0.75, 0);
	}

	@Override
	public void translateToArms(ModelPart part, PoseStack poseStack) {
		if (leftArmList().iterator().next().equals(part)) {
			bone.translateAndRotate(poseStack);
			body.translateAndRotate(poseStack);
			leftArm.translateAndRotate(poseStack);
		} else if (rightArmList().iterator().next().equals(part)) {
			bone.translateAndRotate(poseStack);
			body.translateAndRotate(poseStack);
			rightArm.translateAndRotate(poseStack);
		}
	}

	@Override
	public void translateToLegs(ModelPart part, PoseStack poseStack) {
		if (leftLegList().iterator().next().equals(part)) {
			bone.translateAndRotate(poseStack);
			leftLeg.translateAndRotate(poseStack);
		} else if (rightLegList().iterator().next().equals(part)) {
			bone.translateAndRotate(poseStack);
			rightLeg.translateAndRotate(poseStack);
		}
	}

	@Override public Iterable<ModelPart> headList() { return ImmutableList.of(head); }
	@Override public Iterable<ModelPart> bodyList() { return ImmutableList.of(body); }
	@Override public Iterable<ModelPart> leftArmList() { return ImmutableList.of(leftArm); }
	@Override public Iterable<ModelPart> rightArmList() { return ImmutableList.of(rightArm); }
	@Override public Iterable<ModelPart> leftLegList() { return ImmutableList.of(leftLeg); }
	@Override public Iterable<ModelPart> rightLegList() { return ImmutableList.of(rightLeg); }
}