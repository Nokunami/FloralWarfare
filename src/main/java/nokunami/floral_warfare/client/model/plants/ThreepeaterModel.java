package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.ThreepeaterAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.client.model.MultiHeadedModel;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.appease.Threepeater;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.entity.LivingEntityRenderer.isEntityUpsideDown;
import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class ThreepeaterModel<T extends Threepeater> extends AbstractBaseLeafModel<T> implements MultiHeadedModel {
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
        super(root);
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
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition stem1 = stemBase.addOrReplaceChild("stem1", CubeListBuilder.create()
                .texOffs(22, 7).addBox(-0.5F, -6.5F, -0.5F, 1, 8, 1, noDeform),
                PartPose.offsetAndRotation(0, -2, 1, -0.4363F, 0, 0));
        PartDefinition stemSeg1 = stem1.addOrReplaceChild("stemSeg1", CubeListBuilder.create()
                .texOffs(26, 7).addBox(-0.5F, -7.5F, -0.5F, 1, 8, 1, noDeform),
                PartPose.offsetAndRotation(0, -6.5F, 0, 1.9635F, 0, 0));
        PartDefinition head = stemSeg1.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 0).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform),
                PartPose.offsetAndRotation(0, -7, 0, -1.2654F, 0, 0));
        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        PartDefinition backLeaf1 = backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.ZERO);
        backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(30, 6).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform),
                PartPose.offsetAndRotation(0, 0, 0, -0.7418F, 0, 0));
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform),
                PartPose.offset(0, -2.25F, -2.5F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform),
                PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem2 = stemBase.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(22, 23).addBox(-0.5F, -6.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(-1, -2, 0, -0.9163F, 0, -0.7854F));
        PartDefinition stemSeg2 = stem2.addOrReplaceChild("stemSeg2", CubeListBuilder.create().texOffs(26, 23).addBox(-0.5F, -7.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, -6.5F, 0, 1.2654F, -0.3927F, 0.3883F));
        PartDefinition head2 = stemSeg2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 16).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform), PartPose.offsetAndRotation(0, -7, 0, -0.4363F, 0, 0.1745F));
        PartDefinition backLeaf2 = head2.addOrReplaceChild("backLeaf2", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        PartDefinition backLeaf21 = backLeaf2.addOrReplaceChild("backLeaf21", CubeListBuilder.create(), PartPose.offset(2, 0, 0));
        PartDefinition cube_r2 = backLeaf21.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(30, 22).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-0.25F, 0, 0, -0.7418F, 0, 0.0873F));
        PartDefinition backLeaf22 = backLeaf2.addOrReplaceChild("backLeaf22", CubeListBuilder.create(), PartPose.offset(-1.5F, 0, 0));
        PartDefinition cube_r3 = backLeaf22.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 27).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-0.25F, 0, 0, -0.7418F, 0, -0.0873F));
        PartDefinition barrel2 = head2.addOrReplaceChild("barrel2", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -2.25F, -2.5F));
        PartDefinition barrelTrim2 = barrel2.addOrReplaceChild("barrelTrim2", CubeListBuilder.create().texOffs(26, 16).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem3 = stemBase.addOrReplaceChild("stem3", CubeListBuilder.create().texOffs(26, 39).addBox(-0.5F, -6.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(1, -2, 0, -0.0436F, 0, 0.5236F));
        PartDefinition stemSeg3 = stem3.addOrReplaceChild("stemSeg3", CubeListBuilder.create().texOffs(22, 39).addBox(-0.5F, -7.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, -6.5F, 0, 0.3491F, 0, -0.3491F));
        PartDefinition head3 = stemSeg3.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(0, 43).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 32).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform), PartPose.offsetAndRotation(0, -7, 0, -0.2182F, 0, 0));
        PartDefinition backLeaf3 = head3.addOrReplaceChild("backLeaf3", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        PartDefinition backLeaf31 = backLeaf3.addOrReplaceChild("backLeaf31", CubeListBuilder.create(), PartPose.offset(2, 0, 0));
        PartDefinition cube_r4 = backLeaf31.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(30, 38).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-0.25F, 0, 0, -0.7418F, 0, 0.0873F));
        PartDefinition backLeaf32 = backLeaf3.addOrReplaceChild("backLeaf32", CubeListBuilder.create(), PartPose.offset(-1.5F, 0, 0));
        PartDefinition cube_r5 = backLeaf32.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(30, 43).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-0.25F, 0, 0, -0.7418F, 0, -0.0873F));
        PartDefinition backLeaf33 = backLeaf3.addOrReplaceChild("backLeaf33", CubeListBuilder.create(), PartPose.offset(0, 2, 0));
        PartDefinition cube_r6 = backLeaf33.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(30, 48).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(0, 0, 0, -1.2217F, 0, 0));
        PartDefinition barrel3 = head3.addOrReplaceChild("barrel3", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -2.25F, -2.5F));
        PartDefinition barrelTrim3 = barrel3.addOrReplaceChild("barrelTrim3", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
//        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (entity.isPlantAlive()) {
            this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
            this.head.xRot = -1.2654F + headPitch * ((float)Math.PI / 180F);
        }

        this.animate(entity.idleAnim, ThreepeaterAnimation.idle, ageInTicks);
        this.animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        this.animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(this.stem1, 0, -2, 1, -0.4363, 0, 0);
        FWModelUtils.setDefaults(this.stemSeg1, 0, -6.5, 0, 1.9635, 0, 0);
        FWModelUtils.setDefaults(this.head, 0, -7, 0, -1.2654, 0, 0);
        FWModelUtils.defaultPos(this.backLeaf, 0, -4.5, 3);
        FWModelUtils.setDefaults(this.backLeaf1);
        FWModelUtils.defaultPos(this.barrel, 0, -2.35, -2.5);
        FWModelUtils.defaultPos(this.barrelTrim, 0.5, 0.5, -1.5);

        FWModelUtils.setDefaults(this.stem2, -1, -2, 0, -0.9163, 0, -0.7854);
        FWModelUtils.setDefaults(this.stemSeg2, 0.0, -6.5, 0, 1.2654, -0.3927, 0.3883);
//        ModelHelper.setDefaults(this.head2, 0, -7, 0, -0.4363, 0, 0.1745);
        FWModelUtils.defaultPos(this.backLeaf2, 0, -4.5, 3);
        FWModelUtils.defaultPos(this.backLeaf21, 2, 0, 0);
        FWModelUtils.defaultPos(this.backLeaf22, -1.5, 0, 0);
        FWModelUtils.defaultPos(this.barrel2, 0, -2.35, -2.5);
        FWModelUtils.defaultPos(this.barrelTrim2, 0.5, 0.5, -1.5);

        FWModelUtils.setDefaults(this.stem3, 1, -2, 0, -0.0436, 0, 0.5236);
        FWModelUtils.setDefaults(this.stemSeg3, 0, -6.5, 0, 0.3491, 0, -0.3491);
//        ModelHelper.setDefaults(this.head3, 0, -7, 0, -0.2182, 0, 0);
        FWModelUtils.defaultPos(this.backLeaf3, 0, -4.5, 3);
        FWModelUtils.defaultPos(this.backLeaf31, 2, 0, 0);
        FWModelUtils.defaultPos(this.backLeaf32, -1.5, 0, 0);
        FWModelUtils.defaultPos(this.backLeaf33, 0, 2, 0);
        FWModelUtils.defaultPos(this.barrel3, 0, -2.35, -2.5);
        FWModelUtils.defaultPos(this.barrelTrim3, 0.5, 0.5, -1.5);
    }

    public void setLeftHead(float netHeadYaw, float headPitch) {
        this.head3.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head3.xRot = -0.2182F + headPitch * ((float) Math.PI / 180);
    }

    public void setRightHead(float netHeadYaw, float headPitch) {
        this.head2.yRot = 0.1745F + netHeadYaw * ((float) Math.PI / 180F);
        this.head2.xRot = -0.4363F + headPitch * ((float) Math.PI / 180);
    }

    @Override
    public <P extends BasePlant> void extraHeadAnimations(P entity, float partialTick, boolean shouldSit) {
        Threepeater threepeater = (Threepeater) entity;
        FWModelUtils.setDefaults(this.head3, 0, -7, 0, -0.2182, 0, 0);
        FWModelUtils.setDefaults(this.head2, 0, -7, 0, -0.4363, 0, 0.1745);
        setLeftHead1(threepeater, head3, threepeater.lyBodyRotO(), threepeater.lyBodyRot(), threepeater.lyHeadRotO(), threepeater.lyHeadRot(), partialTick, shouldSit);
        setLeftHead1(threepeater, head2, threepeater.ryBodyRotO(), threepeater.ryBodyRot(), threepeater.ryHeadRotO(), threepeater.ryHeadRot(), partialTick, shouldSit);
    }

    public void setLeftHead1(BasePlant entity, ModelPart head, float yBodyRotO, float yBodyRot, float yHeadRotO, float yHeadRot, float partialTick, boolean shouldSit) {
        float f = Mth.rotLerp(partialTick, yBodyRotO, yBodyRot);
        float f1 = Mth.rotLerp(partialTick, yHeadRotO, yHeadRot);
        float f2 = f1 - f;
        if (shouldSit && entity.getVehicle() instanceof LivingEntity livingentity) {
            f = Mth.rotLerp(partialTick, livingentity.yBodyRotO, livingentity.yBodyRot);
            f2 = f1 - f;
            float f3 = Mth.wrapDegrees(f2);
            if (f3 < -85.0F) f3 = -85.0F;

            if (f3 >= 85.0F) f3 = 85.0F;

            f = f1 - f3;
            if (f3 * f3 > 2500.0F) f += f3 * 0.2F;

            f2 = f1 - f;
        }
        float f6 = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());
        if (isEntityUpsideDown(entity)) {
            f6 *= -1.0F;
            f2 *= -1.0F;
        }

        head.yRot = f2;
        head.xRot = f6;
    }
}