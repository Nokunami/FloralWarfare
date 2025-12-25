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
import nokunami.floral_warfare.client.animations.ChomperAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.enforce.Chomper;
import org.joml.Vector3f;

public class ChomperModel<T extends Chomper> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart stem2;
	private final ModelPart head;
	private final ModelPart neckLeaves;
	private final ModelPart neckLeaf1;
	private final ModelPart neckLeaf2;
	private final ModelPart neckLeaf3;
	private final ModelPart neckLeaf4;
	private final ModelPart spikes;
	private final ModelPart jaw;
	private final ModelPart tougue;
	private final ModelPart leaf1;
	private final ModelPart leaf11;
	private final ModelPart leaf2;
	private final ModelPart leaf21;
	private final ModelPart leaf3;
	private final ModelPart leaf31;
	private final ModelPart leaf4;
	private final ModelPart leaf41;

	public ChomperModel(ModelPart root) {
        this.bone = root.getChild("bone");
        this.stemBase = this.bone.getChild("stemBase");
        this.stem = this.stemBase.getChild("stem");
        this.stem2 = this.stem.getChild("stem2");
        this.head = this.stem2.getChild("head");
        this.neckLeaves = this.head.getChild("neckLeaves");
        this.neckLeaf1 = this.neckLeaves.getChild("neckLeaf1");
        this.neckLeaf2 = this.neckLeaves.getChild("neckLeaf2");
        this.neckLeaf3 = this.neckLeaves.getChild("neckLeaf3");
        this.neckLeaf4 = this.neckLeaves.getChild("neckLeaf4");
        this.spikes = this.head.getChild("spikes");
        this.jaw = this.head.getChild("jaw");
        this.tougue = this.head.getChild("tougue");
        this.leaf1 = this.stemBase.getChild("leaf1");
        this.leaf11 = this.leaf1.getChild("leaf11");
        this.leaf2 = this.stemBase.getChild("leaf2");
        this.leaf21 = this.leaf2.getChild("leaf21");
        this.leaf3 = this.stemBase.getChild("leaf3");
        this.leaf31 = this.leaf3.getChild("leaf31");
        this.leaf4 = this.stemBase.getChild("leaf4");
        this.leaf41 = this.leaf4.getChild("leaf41");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.5672F, 0.0F, 0.0F));
        PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -6.99F, -2.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -11.0F, 1.0F, 1.4399F, 0.0F, 0.0F));

        PartDefinition head = stem2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 32).addBox(-6.0F, -6.0F, -12.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(-5.0F, -5.0F, -11.0F, 10.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 96).addBox(-6.0F, 0.0F, -12.0F, 12.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 74).addBox(-7.0F, -2.0F, -13.0F, 14.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, -1.0F, -0.7418F, 0.0F, 0.0F));

        PartDefinition neckLeaves = head.addOrReplaceChild("neckLeaves", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3054F, 0.0F, 0.0F));

        PartDefinition neckLeaf1 = neckLeaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(48, 34).addBox(-0.25F, -2.75F, -0.99F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.1745F, 0.0F));

        PartDefinition neckLeaf2 = neckLeaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(48, 43).addBox(-2.75F, -2.75F, -0.99F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, -0.1745F, 0.0F));

        PartDefinition neckLeaf3 = neckLeaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.3491F, 0.0F));

        PartDefinition cube_r1 = neckLeaf3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 52).addBox(-1.25F, -1.25F, -0.99F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.5F, 0.0F, 0.0F, 0.0F, -3.1416F));

        PartDefinition neckLeaf4 = neckLeaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, -0.3491F, 0.0F));

        PartDefinition cube_r2 = neckLeaf4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 61).addBox(-1.75F, -1.25F, -0.99F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 0.0F, 0.0F, 0.0F, -3.1416F));

        PartDefinition spikes = head.addOrReplaceChild("spikes", CubeListBuilder.create().texOffs(0, 17).addBox(0.0F, -4.0F, -5.5F, 0.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -6.0F));

        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 106).addBox(-6.0F, -2.75F, -12.0F, 12.0F, 3.0F, 7.0F, new CubeDeformation(-0.1F))
                .texOffs(80, 16).addBox(-5.0F, 0.0F, -11.0F, 10.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(96, 32).addBox(-6.0F, -6.0F, -5.0F, 12.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 38).addBox(-5.0F, -6.0F, -5.0F, 10.0F, 6.0F, 4.0F, new CubeDeformation(0.025F))
                .texOffs(0, 50).addBox(-6.0F, -6.0F, -12.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(-0.02F))
                .texOffs(0, 85).addBox(-7.0F, 0.0F, -13.0F, 14.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

//        PartDefinition tougue = head.addOrReplaceChild("tougue", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));
//        PartDefinition cube_r3 = tougue.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 0).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));

        PartDefinition tougue = head.addOrReplaceChild("tougue", CubeListBuilder.create().texOffs(16, 0).addBox(-0.5F, -0.5F, -6.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.5672F, 0.0F, 0.0F));
        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 0.7854F, 0.0F));
        PartDefinition leaf11 = leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(64, 0).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -6.5F, 0.6109F, 0.0F, 0.0F));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, -0.7854F, 0.0F));
        PartDefinition leaf21 = leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(64, 7).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -6.5F, 0.6109F, 0.0F, 0.0F));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 2.3562F, 0.0F));
        PartDefinition leaf31 = leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(64, 14).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -6.5F, 0.6109F, 0.0F, 0.0F));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, -2.3562F, 0.0F));
        PartDefinition leaf41 = leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(64, 21).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -6.5F, 0.6109F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Chomper entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        resetPosRot();

        animate(entity.idleAnim, ChomperAnimation.idle, ageInTicks);
        animate(entity.actionAnim1, ChomperAnimation.chomp, ageInTicks);
        animate(entity.actionAnim2, ChomperAnimation.chewing, ageInTicks);
        animate(entity.actionAnim3, ChomperAnimation.finishedChewing, ageInTicks);
        animate(entity.dyingAnim, ChomperAnimation.deadOrDown, ageInTicks);
        if (entity.walkAnimation.speed() > 0.01) {
            float rot1 = 0.1F;
            float rot2 = 0.25F;
            float swingM1 = 1F;
            float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / f;
            float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / f;
            float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / f;
            float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / f;

            if (!entity.isChomping()) {
                stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
                head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            }
            leaf1.offsetRotation(new Vector3f(sinRot2, cosRot1, sinRot1));
            leaf2.offsetRotation(new Vector3f(sinRot1, cosRot1, -sinRot2));
            leaf3.offsetRotation(new Vector3f(sinRot2, cosRot2, -sinRot1));
            leaf4.offsetRotation(new Vector3f(sinRot1, cosRot2, sinRot2));
        }
        animate(entity.idleAnim, ChomperAnimation.leafIdle, ageInTicks);
    }

    private void resetPosRot() {
        FWModelUtils.defaultPos(bone, 0, 24, 0);
        FWModelUtils.setDefaults(stemBase);
        FWModelUtils.setDefaults(stem, 0, -2, 0, -0.5672, 0, 0);
        FWModelUtils.setDefaults(stem2, 0, -11, 1, 1.4399, 0, 0);
        FWModelUtils.setDefaults(head, 0, -7, -1, -0.7418, 0, 0);
        FWModelUtils.setDefaults(neckLeaves, 0, 0, 1, 0.3054, 0, 0);
        FWModelUtils.setDefaults(neckLeaf1, 0, 0, 0, -0.1745, 0.1745, 0);
        FWModelUtils.setDefaults(neckLeaf2, 0, 0, 0, -0.1745, -0.1745, 0);
        FWModelUtils.setDefaults(neckLeaf3, 0, 0, 0, -0.2182, 0.3491, 0);
        FWModelUtils.setDefaults(neckLeaf4, 0, 0, 0, -0.2182, -0.3491, 0);
        FWModelUtils.defaultPos(spikes, 0, -6, -6);
        FWModelUtils.setDefaults(jaw, 0, 0, 0, 0.3491, 0, 0);
//        ModelHelper.setDefaults(tougue, 0, 0, -1);
        FWModelUtils.setDefaults(tougue, 0, 0, -1, 0.5672, 0, 0);
        FWModelUtils.setDefaults(leaf1, 0, 0, 0, -0.3491, 0.7854, 0);
        FWModelUtils.setDefaults(leaf11, 0, 1, -6.5, 0.6109, 0, 0);
        FWModelUtils.setDefaults(leaf2, 0, 0, 0, -0.3491, -0.7854, 0);
        FWModelUtils.setDefaults(leaf21, 0, 1, -6.5, 0.6109, 0, 0);
        FWModelUtils.setDefaults(leaf3, 0, 0, 0, -0.3491, 2.3562, 0);
        FWModelUtils.setDefaults(leaf31, 0, 1, -6.5, 0.6109, 0, 0);
        FWModelUtils.setDefaults(leaf4, 0, 0, 0, -0.3491, -2.3562, 0);
        FWModelUtils.setDefaults(leaf41, 0, 1, -6.5, 0.6109, 0, 0);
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