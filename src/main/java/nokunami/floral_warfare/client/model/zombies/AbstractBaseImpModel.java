package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.HumanoidArm;
import nokunami.floral_warfare.api.client.IArmorWearer;
import nokunami.floral_warfare.api.client.ICustomHeadedModel;
import nokunami.floral_warfare.client.animations.entity.AbstractBaseZombieAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractImp;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

public class AbstractBaseImpModel<T extends AbstractImp> extends FWHierarchicalModel<T> implements ICustomHeadedModel, ArmedModel, IArmorWearer {
	private final ModelPart bone;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart leftArm;
	private final ModelPart rightArm;
	private final ModelPart leftLeg;
	private final ModelPart rightLeg;

	public AbstractBaseImpModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		body = bone.getChild("body");
		head = body.getChild("head");
		jaw = head.getChild("jaw");
		leftArm = body.getChild("leftArm");
		rightArm = body.getChild("rightArm");
		leftLeg = bone.getChild("leftLeg");
		rightLeg = bone.getChild("rightLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-3, -6, -2, 6, 6, 5)
		.texOffs(0, 32).addBox(-3, -6, -2, 6, 6, 5, new CubeDeformation(0.2F)), PartPose.offset(0, -4, 0));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -6, -3, 6, 6, 6), PartPose.offset(0, -6, 0));
		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(24, 0).addBox(-3, -3.5F, -3, 6, 4, 4, new CubeDeformation(-0.2F)), PartPose.ZERO);

		body.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(32, 8).addBox(0, -0.5F, -1, 2, 5, 2), PartPose.offset(3, -5.5F, 0));
		body.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(24, 8).addBox(-2, -0.5F, -1, 2, 5, 2), PartPose.offset(-3, -5.5F, 0));

		bone.addOrReplaceChild("leftLeg", CubeListBuilder.create().texOffs(8, 23).addBox(-1, -4, -1, 2, 4, 2), PartPose.offset(1.5F, 0, 0));
		bone.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(0, 23).addBox(-1, -4, -1, 2, 4, 2), PartPose.offset(-1.5F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		head.xRot += headPitch * ((float)Math.PI / 180F);
		head.yRot += netHeadYaw * ((float)Math.PI / 180F);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.mouthAnim, AbstractBaseZombieAnimation.mouthAnim, ageInTicks);
	}

	@Override
	public void translateToHead(PoseStack poseStack) {
		poseStack.translate(0, 0, 0);
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		head.translateAndRotate(poseStack);
		poseStack.mulPose((new Quaternionf()).rotateX((float) Math.PI));
		poseStack.mulPose((new Quaternionf()).rotateY((float) Math.PI));
		poseStack.translate(0.0F, 0.15F, 0.0F);
		poseStack.scale(0.625F, 0.625F, 0.625F);
	}

	protected ModelPart getArm(HumanoidArm arm) { return arm == HumanoidArm.LEFT ? leftArm : rightArm; }

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();

		degradation(entity);
	}

	public void degradation(T entity) {
		getArm(entity.getMainArm()).visible = entity.getDetachArm() < 2;
		getArm(entity.getMainArm().getOpposite()).visible = true;
		head.visible = entity.getDetachHead() < 2;
	}

	@Override
	public void translateToHand(@NotNull HumanoidArm arm, @NotNull PoseStack poseStack) {
		poseStack.translate(0, 0, 0);
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		head.translateAndRotate(poseStack);
		poseStack.mulPose((new Quaternionf()).rotateX((float) Math.PI));
		poseStack.mulPose((new Quaternionf()).rotateY((float) Math.PI));
		poseStack.scale(0.625F, 0.625F, 0.625F);
	}

	@Override
	public void translateToHead(ModelPart part, PoseStack poseStack) {
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		head.translateAndRotate(poseStack);
		poseStack.translate(0, 0, 0);
		poseStack.scale(0.75F, 0.75F, 0.75F);
	}

	@Override
	public void translateToChest(ModelPart part, PoseStack poseStack) {
		bone.translateAndRotate(poseStack);
		body.translateAndRotate(poseStack);
		poseStack.translate(0, -0.35, 0.03F);
		poseStack.scale(0.75F, 0.475F, 1.1F);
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
		poseStack.scale(0.75F, 0.5F, 0.75F);
//		poseStack.scale(0, 0, 0);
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
		poseStack.translate(0, -0.35, 0);
		poseStack.scale(0.75F, 0.5F, 0.75F);
	}

	@Override public @NotNull ModelPart getHead() { return head; }

	@Override public Iterable<ModelPart> headList() { return ImmutableList.of(head); }
	@Override public Iterable<ModelPart> bodyList() { return ImmutableList.of(body); }
	@Override public Iterable<ModelPart> leftArmList() { return ImmutableList.of(leftArm); }
	@Override public Iterable<ModelPart> rightArmList() { return ImmutableList.of(rightArm); }
	@Override public Iterable<ModelPart> leftLegList() { return ImmutableList.of(leftLeg); }
	@Override public Iterable<ModelPart> rightLegList() { return ImmutableList.of(rightLeg); }
}