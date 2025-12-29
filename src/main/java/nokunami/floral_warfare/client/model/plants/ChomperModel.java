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
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.*;
import static nokunami.floral_warfare.client.model.FWModelUtils.cosValues;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class ChomperModel<T extends Chomper> extends AbstractBaseLeafModel<T> {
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
	private final ModelPart leaf11;
	private final ModelPart leaf21;
	private final ModelPart leaf31;
	private final ModelPart leaf41;

	public ChomperModel(ModelPart root) {
        super(root);
        stem = stemBase.getChild("stem");
        stem2 = stem.getChild("stem2");
        head = stem2.getChild("head");
        neckLeaves = head.getChild("neckLeaves");
        neckLeaf1 = neckLeaves.getChild("neckLeaf1");
        neckLeaf2 = neckLeaves.getChild("neckLeaf2");
        neckLeaf3 = neckLeaves.getChild("neckLeaf3");
        neckLeaf4 = neckLeaves.getChild("neckLeaf4");
        spikes = head.getChild("spikes");
        jaw = head.getChild("jaw");
        tougue = head.getChild("tougue");
//        leaf1 = stemBase.getChild("leaf1");
        leaf11 = leaf1.getChild("leaf11");
//        leaf2 = stemBase.getChild("leaf2");
        leaf21 = leaf2.getChild("leaf21");
//        leaf3 = stemBase.getChild("leaf3");
        leaf31 = leaf3.getChild("leaf31");
//        leaf4 = stemBase.getChild("leaf4");
        leaf41 = leaf4.getChild("leaf41");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.offset(0, 0, 0));
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -11, -1, 2, 12, 2, noDeform), PartPose.offsetAndRotation(0, -2, 0, -0.5672F, 0, 0));
        PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(8, 0).addBox(-1, -6.99F, -2, 2, 7, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -11, 1, 1.4399F, 0, 0));

        PartDefinition head = stem2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 32).addBox(-6, -6, -12, 12, 6, 12, noDeform)
                .texOffs(80, 0).addBox(-5, -5, -11, 10, 5, 10, noDeform)
                .texOffs(0, 96).addBox(-6, 0, -12, 12, 2, 8, noDeform)
                .texOffs(0, 74).addBox(-7, -2, -13, 14, 2, 9, noDeform), PartPose.offsetAndRotation(0, -7, -1, -0.7418F, 0, 0));

        PartDefinition neckLeaves = head.addOrReplaceChild("neckLeaves", CubeListBuilder.create().texOffs(0, 20).addBox(-3, -3, -2, 6, 6, 2, noDeform), PartPose.offsetAndRotation(0, 0, 1, 0.3054F, 0, 0));
        neckLeaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(48, 34).addBox(-0.25F, -2.75F, -0.99F, 3, 3, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.1745F, 0.1745F, 0));
        neckLeaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(48, 43).addBox(-2.75F, -2.75F, -0.99F, 3, 3, 6, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.1745F, -0.1745F, 0));

        PartDefinition neckLeaf3 = neckLeaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 0.3491F, 0));
        neckLeaf3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 52).addBox(-1.25F, -1.25F, -0.99F, 3, 3, 6, noDeform), PartPose.offsetAndRotation(1.5F, 1.5F, 0, 0, 0, -3.1416F));

        PartDefinition neckLeaf4 = neckLeaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, -0.3491F, 0));
        neckLeaf4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 61).addBox(-1.75F, -1.25F, -0.99F, 3, 3, 6, noDeform), PartPose.offsetAndRotation(-1.5F, 1.5F, 0, 0, 0, -3.1416F));
        head.addOrReplaceChild("spikes", CubeListBuilder.create().texOffs(0, 17).addBox(0, -4, -5.5F, 0, 4, 11, noDeform), PartPose.offset(0, -6, -6));
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 106).addBox(-6, -2.75F, -12, 12, 3, 7, new CubeDeformation(-0.1F))
                .texOffs(80, 16).addBox(-5, 0, -11, 10, 5, 10, noDeform)
                .texOffs(96, 32).addBox(-6, -6, -5, 12, 6, 0, noDeform)
                .texOffs(80, 38).addBox(-5, -6, -5, 10, 6, 4, new CubeDeformation(0.025F))
                .texOffs(0, 50).addBox(-6, -6, -12, 12, 12, 12, new CubeDeformation(-0.02F))
                .texOffs(0, 85).addBox(-7, 0, -13, 14, 2, 9, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0.3491F, 0, 0));

        head.addOrReplaceChild("tougue", CubeListBuilder.create().texOffs(16, 0).addBox(-0.5F, -0.5F, -6, 1, 1, 6, noDeform), PartPose.offsetAndRotation(0, 0, -1, 0.5672F, 0, 0));
        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, -0.7854F, 0));
        leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(64, 0).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, 0.7854F, 0));
        leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(64, 7).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, -2.3562F, 0));
        leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(64, 14).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, 2.3562F, 0));
        leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(64, 21).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));

        return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }

        if (entity.walkAnimation.speed() > 0.01) {
//            float rot1 = 0.1F;
//            float rot2 = 0.25F;
//            float swingM1 = 1F;
//            float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / f;
//            float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / f;
//            float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / f;
//            float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / f;

            if (!entity.isChomping()) {
                stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
                head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            }
//            leaf1.offsetRotation(new Vector3f(sinRot2, cosRot1, sinRot1));
//            leaf2.offsetRotation(new Vector3f(sinRot1, cosRot1, -sinRot2));
//            leaf3.offsetRotation(new Vector3f(sinRot2, cosRot2, -sinRot1));
//            leaf4.offsetRotation(new Vector3f(sinRot1, cosRot2, sinRot2));
        }
        animate(entity.idleAnim, ChomperAnimation.idle, ageInTicks);
        animate(entity.actionAnim1, ChomperAnimation.chomp, ageInTicks);
        animate(entity.actionAnim2, ChomperAnimation.chewing, ageInTicks);
        animate(entity.actionAnim3, ChomperAnimation.finishedChewing, ageInTicks);
        animate(entity.dyingAnim, ChomperAnimation.deadOrDown, ageInTicks);
        animate(entity.idleAnim, ChomperAnimation.leafIdle, ageInTicks);
    }

    public void resetPosRot() {
        super.resetPosRot();
        setPart(stem).posRot(0, -2, 0, -0.5672, 0, 0);
        setPart(stem2).posRot(0, -11, 1, 1.4399, 0, 0);
        setPart(head).posRot(0, -7, -1, -0.7418, 0, 0);
        setPart(neckLeaves).posRot(0, 0, 1, 0.3054, 0, 0);
        setPart(neckLeaf1).rot(-0.1745, 0.1745, 0);
        setPart(neckLeaf2).rot(-0.1745, -0.1745, 0);
        setPart(neckLeaf3).rot(-0.2182, 0.3491, 0);
        setPart(neckLeaf4).rot(-0.2182, -0.3491, 0);
        setPart(spikes).pos(0, -6, -6);
        setPart(jaw).rot(0.3491, 0, 0);
//        ModelHelper.setDefaults(tougue, 0, 0, -1);
        setPart(tougue).posRot(0, 0, -1, 0.5672, 0, 0);
        setPart(leaf1).rot(-0.3491, -0.7854, 0);
        setPart(leaf11).posRot(0, 1, -6.5, 0.6109, 0, 0);
        setPart(leaf2).rot(-0.3491, 0.7854, 0);
        setPart(leaf21).posRot(0, 1, -6.5, 0.6109, 0, 0);
        setPart(leaf3).rot(-0.3491, -2.3562, 0);
        setPart(leaf31).posRot(0, 1, -6.5, 0.6109, 0, 0);
        setPart(leaf4).rot(-0.3491, 2.3562, 0);
        setPart(leaf41).posRot(0, 1, -6.5, 0.6109, 0, 0);
    }

    @Override
    public void extraAnim(T entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, float fall, float partialTicks, float ageInTicks) {
        super.extraAnim(entity, limbSwing, limbSwingAmount, bodyRot, bodyRotAmount, fall, partialTicks, ageInTicks);
        float fallX = (float) (fall * Math.toRadians(30));
        boolean flag = entity.getFallFlyingTicks() > 4;
        float limit = 1.5F;
        if (flag) {
            limit = (float)entity.getDeltaMovement().lengthSqr();
            limit /= 0.25F;
            limit *= limit * limit;
        }

        float rot1 = 0.25F;
        float swingW1 = 1F;
        float wRot1 = Mth.sin(limbSwing * swingW1) * 4 * limbSwingAmount * rot1 / limit;
        float wRot2 = Mth.sin((limbSwing * swingW1) + Mth.PI) * 4 * limbSwingAmount * rot1 / limit;
        float bRot1 = Mth.sin(bodyRot * swingW1) * 4 * bodyRotAmount * rot1 / limit;
        float bRot2 = Mth.sin((bodyRot * swingW1) + Mth.PI) * 4 * bodyRotAmount * rot1 / limit;

        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
            bRot1 = 0;
            bRot2 = 0;
        }

        float walkRot = limbSwingAmount * 0.25F;
        leaf11.offsetRotation(new Vector3f(wRot2 + walkRot + fallX + bRot2, 0, 0));
        leaf21.offsetRotation(new Vector3f(wRot1 + walkRot + fallX + bRot1, 0, 0));
        leaf31.offsetRotation(new Vector3f(wRot1 + walkRot + fallX + bRot1, 0, 0));
        leaf41.offsetRotation(new Vector3f(wRot2 + walkRot + fallX + bRot2, 0, 0));
    }
}