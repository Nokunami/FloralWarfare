package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.CattailAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.spear.Cattail;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class CattailModel<T extends Cattail> extends AbstractBaseLeafModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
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
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart leaf4;

	public CattailModel(ModelPart root) {
        super(root);
		this.bone = root.getChild("bone");
		this.stemBase = this.bone.getChild("stemBase");
		this.head = this.stemBase.getChild("head");
		this.hat = this.head.getChild("hat");
		this.leftEar = this.hat.getChild("leftEar");
		this.rightEar = this.hat.getChild("rightEar");
		this.eyeBrows = this.head.getChild("eyeBrows");
		this.leftBrow = this.eyeBrows.getChild("leftBrow");
		this.rightBrow = this.eyeBrows.getChild("rightBrow");
		this.tail = this.head.getChild("tail");
		this.tailSeg = this.tail.getChild("tailSeg");
		this.stinger = this.tailSeg.getChild("stinger");
		this.leaf1 = this.stemBase.getChild("leaf1");
		this.leaf2 = this.stemBase.getChild("leaf2");
		this.leaf3 = this.stemBase.getChild("leaf3");
		this.leaf4 = this.stemBase.getChild("leaf4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 32).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.offset(0, 0, 0));

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -5, -3.5F, 8, 5, 7, noDeform)
		.texOffs(23, 0).addBox(-2, -3, -4.5F, 4, 3, 1, noDeform), PartPose.offset(0, -2, 0));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -5, -9, 9, 5, 9, noDeform), PartPose.offsetAndRotation(0, 0.25F, 3.5F, -0.6109F, 0, 0));
		PartDefinition leftEar = hat.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 12).addBox(0, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(1.5F, -5, -4.75F, 0, 0, 0.1745F));
		PartDefinition rightEar = hat.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -3, -0.5F, 2, 3, 1, noDeform), PartPose.offsetAndRotation(-1.5F, -5, -4.75F, 0, 0, -0.1745F));

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -3.5F));
		PartDefinition leftBrow = eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.25F, -1, -0.25F, 3, 1, 1, noDeform).mirror(false), PartPose.offset(2.5F, 1, 0));
		PartDefinition rightBrow = eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(33, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1, noDeform), PartPose.offset(-2.5F, 1, 0));

		PartDefinition tail = head.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, 0, 3.5F, -0.7854F, 0, 0));
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(4, 26).addBox(-0.5F, -7.99F, -1, 1, 8, 1, new CubeDeformation(-0.01F))
		.texOffs(8, 26).addBox(-1, -8, -1.5F, 2, 6, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -8, 0.5F, 1.3963F, 0, 0));
		tailSeg.addOrReplaceChild("stinger", CubeListBuilder.create()
                .texOffs(17, 29).addBox(-1, -2, 0, 2, 2, 0, noDeform)
                .texOffs(17, 24).addBox(0, -2, -1, 0, 2, 2, noDeform)
                .texOffs(16, 32).addBox(-0.5F, -1, -0.5F, 1, 2, 1, noDeform), PartPose.offset(0, -8, -0.5F));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.1745F, 0, 0.1745F));
		PartDefinition cube_r1 = leaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, 0.7854F, 0));
		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.1745F, 0, -0.1745F));
		PartDefinition cube_r2 = leaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, -0.7854F, 0));
		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, 0, 0.1745F));
		PartDefinition cube_r3 = leaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, 2.3562F, 0));
		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, 0.1745F, 0, -0.1745F));
		PartDefinition cube_r4 = leaf4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, -2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        resetPosRot();

        animate(entity.idleAnim, CattailAnimation.idle, ageInTicks);
        animate(entity.idleAnim, CattailAnimation.leafIdle, ageInTicks);
        animate(entity.dyingAnim, CattailAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, CattailAnimation.shoot, ageInTicks);

        if (entity.walkAnimation.speed() > 0.01) {
//            FWModelUtils.leafWalkingAnimation(stemBase, limbSwing, limbSwingAmount, f);
        }
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.defaultPos(this.head, 0, -2, 0);
        FWModelUtils.setDefaults(this.hat, 0, 0.25, 3.5, -0.6109, 0, 0);
        FWModelUtils.setDefaults(this.leftEar, 1.5, -5, -4.75, 0, 0, 0.1745);
        FWModelUtils.setDefaults(this.rightEar, -1.5, -5, -4.75, 0, 0, -0.1745);
        FWModelUtils.defaultPos(this.eyeBrows, 0, -5, -3.5);
        FWModelUtils.defaultPos(this.leftBrow, 2.5, 1, 0);
        FWModelUtils.defaultPos(this.rightBrow, -2.5, 1, 0);
        FWModelUtils.setDefaults(this.tail, 0, 0, 3.5, -0.7854, 0, 0);
        FWModelUtils.setDefaults(this.tailSeg, 0, -8, 0.5, 1.3963, 0, 0);
        FWModelUtils.defaultPos(this.stinger, 0, -8, -0.5);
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