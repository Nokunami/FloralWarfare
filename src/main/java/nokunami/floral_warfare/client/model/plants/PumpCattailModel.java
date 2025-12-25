package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.PumpCattailAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.special.ScatterTail;

public class PumpCattailModel<T extends ScatterTail> extends HierarchicalModel<T> {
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
	private final ModelPart stringer;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart leaf4;

	public PumpCattailModel(ModelPart root) {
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
		this.stringer = this.tailSeg.getChild("stringer");
		this.leaf1 = this.stemBase.getChild("leaf1");
		this.leaf2 = this.stemBase.getChild("leaf2");
		this.leaf3 = this.stemBase.getChild("leaf3");
		this.leaf4 = this.stemBase.getChild("leaf4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 32).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -5.0F, -3.5F, 8.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(23, 0).addBox(-2.0F, -3.0F, -4.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 12).addBox(-4.5F, -5.0F, -9.0F, 9.0F, 5.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(-13, 35).addBox(-6.5F, 0.01F, -11.0F, 13.0F, 0.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.75F, 4.5F, -0.3054F, 0.0F, 0.0F));

		PartDefinition leftEar = hat.addOrReplaceChild("leftEar", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -5.0F, -4.75F, 0.0F, 0.0F, 0.1745F));

		PartDefinition rightEar = hat.addOrReplaceChild("rightEar", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -5.0F, -4.75F, 0.0F, 0.0F, -0.1745F));

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -3.5F));

		PartDefinition leftBrow = eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.25F, -1.0F, -0.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.5F, 1.0F, 0.0F));

		PartDefinition rightBrow = eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(33, 2).addBox(-1.75F, -1.0F, -0.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 1.0F, 0.0F));

		PartDefinition tail = head.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, -0.7854F, 0.0F, 0.0F));

		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(4, 26).addBox(-0.5F, -7.99F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.01F))
		.texOffs(8, 26).addBox(-1.0F, -8.0F, -1.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -8.0F, 0.5F, 1.3963F, 0.0F, 0.0F));

		PartDefinition stringer = tailSeg.addOrReplaceChild("stringer", CubeListBuilder.create().texOffs(16, 26).addBox(-0.5F, -9.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.035F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.1745F));

		PartDefinition cube_r1 = leaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1.0F, -7.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.1745F));

		PartDefinition cube_r2 = leaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1.0F, -7.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.1745F));

		PartDefinition cube_r3 = leaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1.0F, -7.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, -0.1745F));

		PartDefinition cube_r4 = leaf4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1.0F, -7.0F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();

        animate(entity.idleAnim, PumpCattailAnimation.leafIdle, ageInTicks);
        animate(entity.dyingAnim, PumpCattailAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, PumpCattailAnimation.lobbing, ageInTicks);
        animate(entity.actionAnim2, PumpCattailAnimation.shoot, ageInTicks);
        if (entity.getMode()) {
            animate(entity.actionAnim3, PumpCattailAnimation.burstMode, ageInTicks);
//            animate(entity.idleAnim, PumpCattailAnimation.idle, ageInTicks);
        } else {
            animate(entity.idleAnim, PumpCattailAnimation.idle, ageInTicks);
        }
	}

    private void resetPosRot() {
        FWModelUtils.defaultPos(this.bone, 0, 24, 0);
        FWModelUtils.setDefaults(this.stemBase);
        FWModelUtils.defaultPos(this.head, 0, -2, 0);
        FWModelUtils.setDefaults(this.hat, 0, -1.75, 4.5, -0.3054, 0, 0);
        FWModelUtils.setDefaults(this.leftEar, 1.5, -5, -4.75, 0, 0, 0.1745);
        FWModelUtils.setDefaults(this.rightEar, -1.5, -5, -4.75, 0, 0, -0.1745);
        FWModelUtils.defaultPos(this.eyeBrows, 0, -5, -3.5);
        FWModelUtils.defaultPos(this.leftBrow, 2.5, 1, 0);
        FWModelUtils.defaultPos(this.rightBrow, -2.5, 1, 0);
        FWModelUtils.setDefaults(this.tail, 0, 0, 3.5, -0.7854, 0, 0);
        FWModelUtils.setDefaults(this.tailSeg, 0, -8, 0.5, 1.3963, 0, 0);
        FWModelUtils.setDefaults(this.stringer);
        FWModelUtils.setDefaults(this.leaf1, 0, 0, 0, -0.1745, 0, 0.1745);
        FWModelUtils.setDefaults(this.leaf2, 0, 0, 0, -0.1745, 0, -0.1745);
        FWModelUtils.setDefaults(this.leaf3, 0, 0, 0, 0.1745, 0, 0.1745);
        FWModelUtils.setDefaults(this.leaf4, 0, 0, 0, 0.1745, 0, -0.1745);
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