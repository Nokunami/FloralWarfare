package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.CattailAnimation;
import nokunami.floral_warfare.common.entity.living.plants.spear.Cattail;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class CattailModel<T extends Cattail> extends AbstractBaseLeafModel<T> {
	private final ModelPart head;
	private final ModelPart hat;
	private final ModelPart leftEar;
	private final ModelPart rightEar;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart tail;
	private final ModelPart tailSeg;
	private final ModelPart stinger;

	public CattailModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		hat = head.getChild("hat");
		leftEar = hat.getChild("leftEar");
		rightEar = hat.getChild("rightEar");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		tail = head.getChild("tail");
		tailSeg = tail.getChild("tailSeg");
		stinger = tailSeg.getChild("stinger");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -3.5F, 8, 5, 7, noDeform)
		.texOffs(23, 0).addBox(-2, -3, -4.5F, 4, 3, 1, noDeform), PartPose.offset(0, -2, 0));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -5, -9, 9, 5, 9, noDeform), PartPose.offsetAndRotation(0, 0.25F, 3.5F, -0.6109F, 0, 0));
		hat.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 12).addBox(0, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(1.5F, -5, -4.75F, 0, 0, 0.1745F));
		hat.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(-1.5F, -5, -4.75F, 0, 0, -0.1745F));

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -3.5F));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.25F, -1, -0.25F, 3, 1, 1, noDeform).mirror(false), PartPose.offset(2.5F, 1, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(33, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1, noDeform), PartPose.offset(-2.5F, 1, 0));

		PartDefinition tail = head.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, 0, 3.5F, -0.7854F, 0, 0));
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create()
                .texOffs(4, 26).addBox(-0.5F, -7.99F, -1, 1, 8, 1, new CubeDeformation(-0.01F))
                .texOffs(8, 26).addBox(-1, -8, -1.5F, 2, 6, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -8, 0.5F, 1.3963F, 0, 0));
		tailSeg.addOrReplaceChild("stinger", CubeListBuilder.create()
                .texOffs(17, 29).addBox(-1, -2, 0, 2, 2, 0, noDeform)
                .texOffs(17, 24).addBox(0, -2, -1, 0, 2, 2, noDeform)
                .texOffs(16, 32).addBox(-0.5F, -1, -0.5F, 1, 2, 1, noDeform), PartPose.offset(0, -8, -0.5F));

        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        animate(entity.idleAnim, CattailAnimation.idle, ageInTicks);
        animate(entity.idleAnim, CattailAnimation.leafIdle, ageInTicks);
        animate(entity.dyingAnim, CattailAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, CattailAnimation.shoot, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
//        FWModelUtils.defaultPos(head, 0, -2, 0);
//        FWModelUtils.setDefaults(hat, 0, 0.25, 3.5, -0.6109, 0, 0);
//        FWModelUtils.setDefaults(leftEar, 1.5, -5, -4.75, 0, 0, 0.1745);
//        FWModelUtils.setDefaults(rightEar, -1.5, -5, -4.75, 0, 0, -0.1745);
//        FWModelUtils.defaultPos(eyeBrows, 0, -5, -3.5);
//        FWModelUtils.defaultPos(leftBrow, 2.5, 1, 0);
//        FWModelUtils.defaultPos(rightBrow, -2.5, 1, 0);
//        FWModelUtils.setDefaults(tail, 0, 0, 3.5, -0.7854, 0, 0);
//        FWModelUtils.setDefaults(tailSeg, 0, -8, 0.5, 1.3963, 0, 0);
//        FWModelUtils.defaultPos(stinger, 0, -8, -0.5);
        setPart(head).pos(0, -2, 0);
        setPart(hat).posRot(0, 0.25, 3.5, -0.6109, 0, 0);
        setPart(leftEar).posRot(1.5, -5, -4.75, 0, 0, 0.1745);
        setPart(rightEar).posRot(-1.5, -5, -4.75, 0, 0, -0.1745);
        setPart(eyeBrows).pos(0, -5, -3.5);
        setPart(leftBrow).pos(2.5, 1, 0);
        setPart(rightBrow).pos(-2.5, 1, 0);
        setPart(tail).posRot(0, 0, 3.5, -0.7854, 0, 0);
        setPart(tailSeg).posRot(0, -8, 0.5, 1.3963, 0, 0);
        setPart(stinger).pos(0, -8, -0.5);
    }
}