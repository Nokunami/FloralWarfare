package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.ThreepeaterAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.appease.Threepeater;
import nokunami.floral_warfare.common.entity.living.plants.appease.ThreepeaterHead;

public class ThreepeaterModel<T extends Threepeater> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem1;
	private final ModelPart stemSeg1;
	private final ModelPart head;
	private final ModelPart backLeaf;
	private final ModelPart backLeaf1;
	private final ModelPart barrel;
	private final ModelPart barrelTrim;
	private final ModelPart stem2;
	private final ModelPart stemSeg2;
	private final ModelPart head2;
	private final ModelPart backLeaf2;
	private final ModelPart backLeaf21;
	private final ModelPart backLeaf22;
	private final ModelPart barrel2;
	private final ModelPart barrelTrim2;
	private final ModelPart stem3;
	private final ModelPart stemSeg3;
	private final ModelPart head3;
	private final ModelPart backLeaf3;
	private final ModelPart backLeaf31;
	private final ModelPart backLeaf32;
	private final ModelPart backLeaf33;
	private final ModelPart barrel3;
	private final ModelPart barrelTrim3;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart leaf4;

	public ThreepeaterModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.stemBase = this.bone.getChild("stemBase");
		this.stem1 = this.stemBase.getChild("stem1");
		this.stemSeg1 = this.stem1.getChild("stemSeg1");
		this.head = this.stemSeg1.getChild("head");
		this.backLeaf = this.head.getChild("backLeaf");
		this.backLeaf1 = this.backLeaf.getChild("backLeaf1");
		this.barrel = this.head.getChild("barrel");
		this.barrelTrim = this.barrel.getChild("barrelTrim");
		this.stem2 = this.stemBase.getChild("stem2");
		this.stemSeg2 = this.stem2.getChild("stemSeg2");
		this.head2 = this.stemSeg2.getChild("head2");
		this.backLeaf2 = this.head2.getChild("backLeaf2");
		this.backLeaf21 = this.backLeaf2.getChild("backLeaf21");
		this.backLeaf22 = this.backLeaf2.getChild("backLeaf22");
		this.barrel2 = this.head2.getChild("barrel2");
		this.barrelTrim2 = this.barrel2.getChild("barrelTrim2");
		this.stem3 = this.stemBase.getChild("stem3");
		this.stemSeg3 = this.stem3.getChild("stemSeg3");
		this.head3 = this.stemSeg3.getChild("head3");
		this.backLeaf3 = this.head3.getChild("backLeaf3");
		this.backLeaf31 = this.backLeaf3.getChild("backLeaf31");
		this.backLeaf32 = this.backLeaf3.getChild("backLeaf32");
		this.backLeaf33 = this.backLeaf3.getChild("backLeaf33");
		this.barrel3 = this.head3.getChild("barrel3");
		this.barrelTrim3 = this.barrel3.getChild("barrelTrim3");
		this.leaf1 = this.stemBase.getChild("leaf1");
		this.leaf2 = this.stemBase.getChild("leaf2");
		this.leaf3 = this.stemBase.getChild("leaf3");
		this.leaf4 = this.stemBase.getChild("leaf4");
	}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition stem1 = stemBase.addOrReplaceChild("stem1", CubeListBuilder.create().texOffs(22, 7).addBox(-0.5F, -6.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 1.0F, -0.4363F, 0.0F, 0.0F));
        PartDefinition stemSeg1 = stem1.addOrReplaceChild("stemSeg1", CubeListBuilder.create().texOffs(26, 7).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.9635F, 0.0F, 0.0F));
        PartDefinition head = stemSeg1.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.5F, -5.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -1.2654F, 0.0F, 0.0F));
        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0.0F, -4.5F, 3.0F));
        PartDefinition backLeaf1 = backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition cube_r1 = backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(30, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F));
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.25F, -2.5F));
        PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(26, 0).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem2 = stemBase.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(22, 23).addBox(-0.5F, -6.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -2.0F, 0.0F, -0.9163F, 0.0F, -0.7854F));
        PartDefinition stemSeg2 = stem2.addOrReplaceChild("stemSeg2", CubeListBuilder.create().texOffs(26, 23).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.2654F, -0.3927F, 0.3883F));
        PartDefinition head2 = stemSeg2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 16).addBox(-2.5F, -5.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.4363F, 0.0F, 0.1745F));
        PartDefinition backLeaf2 = head2.addOrReplaceChild("backLeaf2", CubeListBuilder.create(), PartPose.offset(0.0F, -4.5F, 3.0F));
        PartDefinition backLeaf21 = backLeaf2.addOrReplaceChild("backLeaf21", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, 0.0F));
        PartDefinition cube_r2 = backLeaf21.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(30, 22).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0873F));
        PartDefinition backLeaf22 = backLeaf2.addOrReplaceChild("backLeaf22", CubeListBuilder.create(), PartPose.offset(-1.5F, 0.0F, 0.0F));
        PartDefinition cube_r3 = backLeaf22.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 27).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, -0.7418F, 0.0F, -0.0873F));
        PartDefinition barrel2 = head2.addOrReplaceChild("barrel2", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.25F, -2.5F));
        PartDefinition barrelTrim2 = barrel2.addOrReplaceChild("barrelTrim2", CubeListBuilder.create().texOffs(26, 16).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem3 = stemBase.addOrReplaceChild("stem3", CubeListBuilder.create().texOffs(26, 39).addBox(-0.5F, -6.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -2.0F, 0.0F, -0.0436F, 0.0F, 0.5236F));
        PartDefinition stemSeg3 = stem3.addOrReplaceChild("stemSeg3", CubeListBuilder.create().texOffs(22, 39).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 0.3491F, 0.0F, -0.3491F));
        PartDefinition head3 = stemSeg3.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(0, 43).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 32).addBox(-2.5F, -5.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.2182F, 0.0F, 0.0F));
        PartDefinition backLeaf3 = head3.addOrReplaceChild("backLeaf3", CubeListBuilder.create(), PartPose.offset(0.0F, -4.5F, 3.0F));
        PartDefinition backLeaf31 = backLeaf3.addOrReplaceChild("backLeaf31", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, 0.0F));
        PartDefinition cube_r4 = backLeaf31.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(30, 38).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0873F));
        PartDefinition backLeaf32 = backLeaf3.addOrReplaceChild("backLeaf32", CubeListBuilder.create(), PartPose.offset(-1.5F, 0.0F, 0.0F));
        PartDefinition cube_r5 = backLeaf32.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(30, 43).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, -0.7418F, 0.0F, -0.0873F));
        PartDefinition backLeaf33 = backLeaf3.addOrReplaceChild("backLeaf33", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));
        PartDefinition cube_r6 = backLeaf33.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(30, 48).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.2217F, 0.0F, 0.0F));
        PartDefinition barrel3 = head3.addOrReplaceChild("barrel3", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.25F, -2.5F));
        PartDefinition barrelTrim3 = barrel3.addOrReplaceChild("barrelTrim3", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r7 = leaf1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r8 = leaf2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r9 = leaf3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r10 = leaf4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
        if (entity.isPlantAlive()) {
            this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
            this.head.xRot = -1.2654F + headPitch * ((float)Math.PI / 180F);
        }
//        getHeadRotations(entity, ageInTicks);

        this.animate(entity.idleAnim, ThreepeaterAnimation.idle, ageInTicks);
        this.animate(entity.idleAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks);
        this.animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        this.animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

    public void resetPosRot() {
        ModelHelper.setDefaults(this.bone, 0, 24, 0, 0, 0, 0);
        ModelHelper.setDefaults(this.stemBase);

        ModelHelper.setDefaults(this.stem1, 0, -2, 1, -0.4363, 0, 0);
        ModelHelper.setDefaults(this.stemSeg1, 0, -6.5, 0, 1.9635, 0, 0);
        ModelHelper.setDefaults(this.head, 0, -7, 0, -1.2654, 0, 0);
        ModelHelper.setDefaults(this.backLeaf, 0, -4.5, 3);
        ModelHelper.setDefaults(this.backLeaf1);
        ModelHelper.setDefaults(this.barrel, 0, -2.35, -2.5);
        ModelHelper.setDefaults(this.barrelTrim, 0.5, 0.5, -1.5);

        ModelHelper.setDefaults(this.stem2, -1, -2, 0, -0.9163, 0, -0.7854);
        ModelHelper.setDefaults(this.stemSeg2, 0.0, -6.5, 0, 1.2654, -0.3927, 0.3883);
//        ModelHelper.setDefaults(this.head2, 0, -7, 0, -0.4363, 0, 0.1745);
        ModelHelper.setDefaults(this.backLeaf2, 0, -4.5, 3);
        ModelHelper.setDefaults(this.backLeaf21, 2, 0, 0);
        ModelHelper.setDefaults(this.backLeaf22, -1.5, 0, 0);
        ModelHelper.setDefaults(this.barrel2, 0, -2.35, -2.5);
        ModelHelper.setDefaults(this.barrelTrim2, 0.5, 0.5, -1.5);

        ModelHelper.setDefaults(this.stem3, 1, -2, 0, -0.0436, 0, 0.5236);
        ModelHelper.setDefaults(this.stemSeg3, 0, -6.5, 0, 0.3491, 0, -0.3491);
//        ModelHelper.setDefaults(this.head3, 0, -7, 0, -0.2182, 0, 0);
        ModelHelper.setDefaults(this.backLeaf3, 0, -4.5, 3);
        ModelHelper.setDefaults(this.backLeaf31, 2, 0, 0);
        ModelHelper.setDefaults(this.backLeaf32, -1.5, 0, 0);
        ModelHelper.setDefaults(this.backLeaf33, 0, 2, 0);
        ModelHelper.setDefaults(this.barrel3, 0, -2.35, -2.5);
        ModelHelper.setDefaults(this.barrelTrim3, 0.5, 0.5, -1.5);

        ModelHelper.setDefaults(this.leaf1, 0, 0, 0, -0.1745, 0, 0.1745);
        ModelHelper.setDefaults(this.leaf2, 0, 0, 0, -0.1745, 0, -0.1745);
        ModelHelper.setDefaults(this.leaf3, 0, 0, 0, 0.1745, 0, 0.1745);
        ModelHelper.setDefaults(this.leaf4, 0, 0, 0, 0.1745, 0, -0.1745);
    }

    public void setLeftHead(float netHeadYaw, float headPitch) {
        this.head3.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head3.xRot = -0.2182F + headPitch * ((float) Math.PI / 180);
    }

    public void setRightHead(float netHeadYaw, float headPitch) {
        this.head2.yRot = 0.1745F + netHeadYaw * ((float) Math.PI / 180F);
        this.head2.xRot = -0.4363F + headPitch * ((float) Math.PI / 180);
    }

    public void getHeadRotations(T entity, float partialTicks) {
        this.head3.yRot = getYawHead(entity.lyBodyRotO(), entity.lyBodyRot(), entity.lyHeadRotO(), entity.lyHeadRot(), partialTicks) * ((float) Math.PI / 180F);
        this.head3.xRot = -0.2182F + getPitchHead(entity.lxRotO(), entity.getlxRot(), partialTicks) * ((float) Math.PI / 180);
        if (entity.leftHead != null) {
//            this.head3.yRot = getYawHead(entity.leftHead, partialTicks) * ((float) Math.PI / 180F);
//            this.head3.xRot = -0.2182F + getPitchHead(entity.leftHead, partialTicks) * ((float) Math.PI / 180);
        }
        if (entity.rightHead != null) {
            this.head2.yRot = 0.1745F + getYawHead(entity.rightHead, partialTicks) * ((float)Math.PI / 180F);
            this.head2.xRot = -0.4363F + getPitchHead(entity.rightHead, partialTicks) * ((float)Math.PI / 180);
        }
//        ModelHelper.setDefaults(this.head3, 0, -7, 0, -0.2182, 0, 0);
//        ModelHelper.setDefaults(this.head2, 0, -7, 0, -0.4363, 0, 0.1745);
    }

    private float getYawHead(float yBodyRotO, float yBodyRot, float yHeadRotO, float yHeadRot, float ageInTicks) {
        float f = Mth.rotLerp(ageInTicks, yBodyRotO, yBodyRot);
        float f1 = Mth.rotLerp(ageInTicks, yHeadRotO, yHeadRot);
        return f1 - f;
    }

    private float getYawHead(ThreepeaterHead head, float ageInTicks) {
        float f = Mth.rotLerp(ageInTicks, head.yBodyRotO, head.yBodyRot);
        float f1 = Mth.rotLerp(ageInTicks, head.yHeadRotO, head.yHeadRot);
        return f1 - f;
    }

    private float getPitchHead(float xRotO, float xRot, float ageInTicks) {
        return Mth.lerp(ageInTicks, xRotO, xRot);
    }

    private float getPitchHead(ThreepeaterHead head, float ageInTicks) {
        return Mth.lerp(ageInTicks, head.xRotO, head.getXRot());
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