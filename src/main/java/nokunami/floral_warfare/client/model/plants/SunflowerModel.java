package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.SunflowerAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerModel<T extends Sunflower> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart head;
	private final ModelPart petals;
	private final ModelPart petalsTop;
	private final ModelPart petalsTopRight;
	private final ModelPart petalsTopMid;
	private final ModelPart petalsTopLeft;
	private final ModelPart petalsLeft;
	private final ModelPart petalsLeftTop;
	private final ModelPart petalsLeftBottom;
	private final ModelPart petalsRight;
	private final ModelPart petalsRightTop;
	private final ModelPart petalsRightBottom;
	private final ModelPart petalsBottom;
	private final ModelPart petalsBottomRight;
	private final ModelPart petalsBottomMid;
	private final ModelPart petalsBottomLeft;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart leaf4;

	public SunflowerModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.stemBase = this.bone.getChild("stemBase");
		this.stem = this.stemBase.getChild("stem");
		this.head = this.stem.getChild("head");
		this.petals = this.head.getChild("petals");
		this.petalsTop = this.petals.getChild("petalsTop");
		this.petalsTopRight = this.petalsTop.getChild("petalsTopRight");
		this.petalsTopMid = this.petalsTop.getChild("petalsTopMid");
		this.petalsTopLeft = this.petalsTop.getChild("petalsTopLeft");
		this.petalsLeft = this.petals.getChild("petalsLeft");
		this.petalsLeftTop = this.petalsLeft.getChild("petalsLeftTop");
		this.petalsLeftBottom = this.petalsLeft.getChild("petalsLeftBottom");
		this.petalsRight = this.petals.getChild("petalsRight");
		this.petalsRightTop = this.petalsRight.getChild("petalsRightTop");
		this.petalsRightBottom = this.petalsRight.getChild("petalsRightBottom");
		this.petalsBottom = this.petals.getChild("petalsBottom");
		this.petalsBottomRight = this.petalsBottom.getChild("petalsBottomRight");
		this.petalsBottomMid = this.petalsBottom.getChild("petalsBottomMid");
		this.petalsBottomLeft = this.petalsBottom.getChild("petalsBottomLeft");
		this.leaf1 = this.stemBase.getChild("leaf1");
		this.leaf2 = this.stemBase.getChild("leaf2");
		this.leaf3 = this.stemBase.getChild("leaf3");
		this.leaf4 = this.stemBase.getChild("leaf4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(8, 14).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -4.0F, -2.0F, 10.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.0873F, 0.0F, 0.0F));

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition petalsTop = petals.addOrReplaceChild("petalsTop", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -0.5F));
        PartDefinition petalsTopRight = petalsTop.addOrReplaceChild("petalsTopRight", CubeListBuilder.create().texOffs(0, 10).addBox(-4.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.25F, 0.0F, 0.0F, -0.1745F));
        PartDefinition petalsTopMid = petalsTop.addOrReplaceChild("petalsTopMid", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition petalsTopLeft = petalsTop.addOrReplaceChild("petalsTopLeft", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.25F, 0.0F, 0.0F, 0.1745F));
        PartDefinition petalsLeft = petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create(), PartPose.offset(-5.0F, 0.0F, -0.5F));

        PartDefinition petalsLeftTop = petalsLeft.addOrReplaceChild("petalsLeftTop", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1309F));
        PartDefinition cube_r1 = petalsLeftTop.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, -1.5708F));
        PartDefinition petalsLeftBottom = petalsLeft.addOrReplaceChild("petalsLeftBottom", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1309F));
        PartDefinition cube_r2 = petalsLeftBottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

        PartDefinition petalsRight = petals.addOrReplaceChild("petalsRight", CubeListBuilder.create(), PartPose.offset(5.0F, 0.0F, -0.5F));
        PartDefinition petalsRightTop = petalsRight.addOrReplaceChild("petalsRightTop", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1309F));
        PartDefinition cube_r3 = petalsRightTop.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(10, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, 0.0F, 0.0F, 0.0F, -1.5708F));
        PartDefinition petalsRightBottom = petalsRight.addOrReplaceChild("petalsRightBottom", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1309F));
        PartDefinition cube_r4 = petalsRightBottom.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(10, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 2.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

        PartDefinition petalsBottom = petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create(), PartPose.offset(0.0F, 4.0F, -0.5F));
        PartDefinition petalsBottomRight = petalsBottom.addOrReplaceChild("petalsBottomRight", CubeListBuilder.create().texOffs(10, 10).addBox(-4.0F, 0.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.25F, 0.0F, 0.0F, 0.1745F));
        PartDefinition petalsBottomMid = petalsBottom.addOrReplaceChild("petalsBottomMid", CubeListBuilder.create().texOffs(10, 10).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, 0.0F));
        PartDefinition petalsBottomLeft = petalsBottom.addOrReplaceChild("petalsBottomLeft", CubeListBuilder.create().texOffs(10, 10).addBox(0.0F, 0.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.25F, 0.0F, 0.0F, -0.1745F));

        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r5 = leaf1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(40, 0).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r6 = leaf2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(40, 7).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r7 = leaf3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(40, 21).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r8 = leaf4.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 14).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
        float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;

        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                this.head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
                this.head.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                this.stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
                this.stem.xRot = headPitch * ((float)Math.PI / 180F) * 0.75F;
                this.animate(entity.idleAnim, SunflowerAnimation.idle, ageInTicks, speed);
                this.animate(entity.idleAnim, SunflowerAnimation.leafIdle, ageInTicks, speed);
            }
            this.animate(entity.sleepingStop, SunflowerAnimation.stopSleeping, ageInTicks, speed);
            this.animate(entity.sleepingStart, SunflowerAnimation.startSleeping, ageInTicks, speed);
            this.animate(entity.sleeping, SunflowerAnimation.sleeping, ageInTicks);
        }
        this.animate(entity.dyingAnim, SunflowerAnimation.deadOrDown, ageInTicks);
        if (!entity.getMood(IS_DEPRESSED))
            this.animate(entity.actionAnim1, SunflowerAnimation.produceSun, ageInTicks, speed);
	}

    public void resetPosRot() {
        ModelHelper.setDefaults(bone, 0, 24, 0);
        ModelHelper.setDefaults(stemBase);
        ModelHelper.setDefaults(stem, 0, -2, 0);
        ModelHelper.setDefaults(head, 0, -9, 0, -0.0873, 0, 0);
        ModelHelper.setDefaults(petals);
        ModelHelper.setDefaults(petalsTop, 0, -4, -0.5);
        ModelHelper.setDefaults(petalsTopRight, -2, 0, 0.25, 0.0F, 0.0F, -0.1745);
        ModelHelper.setDefaults(petalsTopMid);
        ModelHelper.setDefaults(petalsTopLeft, 2, 0, 0.25, 0, 0.0F, 0.1745);
        ModelHelper.setDefaults(petalsLeft, -5, 0, -0.5);
        ModelHelper.setDefaults(petalsLeftTop, 0, 0, 0, 0, 0, 0.1309F);
        ModelHelper.setDefaults(petalsLeftBottom, 0, 0, 0, 0, 0, -0.1309F);
        ModelHelper.setDefaults(petalsRight, 5, 0, -0.5, 0, 0, 0);
        ModelHelper.setDefaults(petalsRightTop, 0, 0, 0, 0, 0, -0.1309F);
        ModelHelper.setDefaults(petalsRightBottom, 0, 0, 0, 0, 0, 0.1309F);
        ModelHelper.setDefaults(petalsBottom, 0, 4, -0.5);
        ModelHelper.setDefaults(petalsBottomRight, -2, 0, 0.25, 0, 0, 0.1745);
        ModelHelper.setDefaults(petalsBottomMid, 0, 3, 0);
        ModelHelper.setDefaults(petalsBottomLeft, 2, 0, 0.25, 0, 0, -0.1745);
        ModelHelper.setDefaults(leaf1, 0, 0, 0, -0.1745, 0, 0.1745);
        ModelHelper.setDefaults(leaf2, 0, 0, 0, -0.1745, 0, -0.1745);
        ModelHelper.setDefaults(leaf3, 0, 0, 0, 0.1745, 0, 0.1745);
        ModelHelper.setDefaults(leaf4, 0, 0, 0, 0.1745, 0, -0.1745);
    }

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return bone;
    }
}