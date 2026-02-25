package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.ChomperAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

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
        leaf11 = leaf1.getChild("leaf11");
        leaf21 = leaf2.getChild("leaf21");
        leaf31 = leaf3.getChild("leaf31");
        leaf41 = leaf4.getChild("leaf41");
    }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 48).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.ZERO);
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(120, 54).addBox(-1, -11, -1, 2, 12, 2, noDeform), PartPose.offsetAndRotation(0, -2, 0, -0.5672F, 0, 0));
        PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(112, 54).addBox(-1, -6.99F, -2, 2, 7, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -11, 1, 1.4399F, 0, 0));
        PartDefinition head = stem2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -6, -12, 12, 6, 12, noDeform)
                .texOffs(48, 0).addBox(-6, -6, -12, 12, 8, 11, new CubeDeformation(-0.01F))
                .texOffs(0, 39).addBox(-7, -2, -13, 14, 2, 12, noDeform), PartPose.offsetAndRotation(0, -7, -1, -1.0472F, 0, 0));

        PartDefinition neckLeaves = head.addOrReplaceChild("neckLeaves", CubeListBuilder.create().texOffs(104, 68).addBox(-3, 0, -3, 6, 2, 6, noDeform), PartPose.offsetAndRotation(0, 1, 0.25F, 1.8762F, 0, 0));
        neckLeaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(104, 76).addBox(0, 0.25F, 0, 3, 6, 3, noDeform), PartPose.offsetAndRotation(0, 1.5F, 0, 0.0873F, 0, -0.0873F));
        PartDefinition neckLeaf2 = neckLeaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1.5F, 0, 0.0873F, 0, 0.0873F));
        neckLeaf2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(116, 76).addBox(0, -0.25F, 0, 3, 6, 3, noDeform), PartPose.offsetAndRotation(0, 0.5F, 0, 0, -1.5708F, 0));
        PartDefinition neckLeaf3 = neckLeaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1.5F, 0, -0.1309F, 0, -0.3491F));
        neckLeaf3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(104, 85).addBox(0, -0.25F, 0, 3, 6, 3, noDeform), PartPose.offsetAndRotation(0, 0.5F, 0, 0, 1.5708F, 0));
        PartDefinition neckLeaf4 = neckLeaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1.5F, 0, -0.1309F, 0, 0.3491F));
        neckLeaf4.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(116, 85).addBox(0, -0.25F, 0, 3, 6, 3, noDeform), PartPose.offsetAndRotation(0, 0.5F, 0, 0, 3.1416F, 0));

        head.addOrReplaceChild("spikes", CubeListBuilder.create().texOffs(52, 25).addBox(0, -4, -6, 0, 4, 12, noDeform)
                .texOffs(52, 41).addBox(-1.5F, -3, -3, 3, 3, 0, noDeform)
                .texOffs(52, 44).addBox(-1.5F, -4, 1, 3, 4, 0, noDeform)
                .texOffs(52, 48).addBox(-1.5F, -3, 4, 3, 3, 0, noDeform), PartPose.offset(0, -6, -6));
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 18).addBox(-6, -3, -11, 12, 9, 12, new CubeDeformation(-0.0125F))
                .texOffs(48, 19).addBox(-6, -2, -11, 12, 7, 11, new CubeDeformation(-0.015F))
                .texOffs(0, 53).addBox(-7, 0, -12, 14, 2, 12, noDeform), PartPose.offsetAndRotation(0, 0, -1, 0.5236F, 0, 0));
        head.addOrReplaceChild("tougue", CubeListBuilder.create().texOffs(48, 37).addBox(-0.5F, -5.5F, -0.5F, 1, 6, 1, noDeform), PartPose.offsetAndRotation(0, 0, -1, 2.138F, 0, 0));

        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, -0.7854F, 0));
        leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(112, 28).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, 0.7854F, 0));
        leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(112, 33).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, -2.3562F, 0));
        leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(112, 38).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(108, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.offsetAndRotation(0, 0, 0, -0.3491F, 2.3562F, 0));
        leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(112, 43).addBox(-2.5F, -2, -3, 5, 2, 3, noDeform), PartPose.offsetAndRotation(0, 1, -6.5F, 0.6109F, 0, 0));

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
        animate(entity.spawnAnim, ChomperAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ChomperAnimation.idle, ageInTicks);
        animate(entity.idleAnim, ChomperAnimation.leafIdle, ageInTicks);
        animate(entity.actionAnim1, ChomperAnimation.chomp, ageInTicks);
        animate(entity.actionAnim2, ChomperAnimation.chewing, ageInTicks);
        animate(entity.actionAnim3, ChomperAnimation.finishedChewing, ageInTicks);
        animate(entity.dyingAnim, ChomperAnimation.deadOrDown, ageInTicks);
    }

//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setPart(stem).posRot(0, -2, 0, -0.5672F, 0, 0);
//        setPart(stem2).posRot(0, -11, 1, 1.4399F, 0, 0);
//        setPart(head).posRot(0, -7, -1, -1.0472F, 0, 0);
//        setPart(neckLeaves).posRot(0, 1, 0.25F, 1.8762F, 0, 0);
//        setPart(neckLeaf1).posRot(0, 1.5F, 0, 0.0873F, 0, -0.0873F);
//        setPart(neckLeaf2).posRot(0, 1.5F, 0, 0.0873F, 0, 0.0873F);
//        setPart(neckLeaf3).posRot(0, 1.5F, 0, -0.1309F, 0, -0.3491F);
//        setPart(neckLeaf4).posRot(0, 1.5F, 0, -0.1309F, 0, 0.3491F);
//        setPart(spikes).pos(0, -6, -6);
//        setPart(jaw).posRot(0, 0, -1, 0.5236F, 0, 0);
//        setPart(tougue).posRot(0, 0, -1, 2.138, 0, 0);
//        setPart(leaf1).rot(-0.3491, -0.7854, 0);
//        setPart(leaf11).posRot(0, 1, -6.5, 0.6109, 0, 0);
//        setPart(leaf2).rot(-0.3491, 0.7854, 0);
//        setPart(leaf21).posRot(0, 1, -6.5, 0.6109, 0, 0);
//        setPart(leaf3).rot(-0.3491, -2.3562, 0);
//        setPart(leaf31).posRot(0, 1, -6.5, 0.6109, 0, 0);
//        setPart(leaf4).rot(-0.3491, 2.3562, 0);
//        setPart(leaf41).posRot(0, 1, -6.5, 0.6109, 0, 0);
//    }

    @Override
    public void extraAnim(T entity, FWModelProperties properties) {
        super.extraAnim(entity, properties);
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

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

    @Override public @NotNull ModelPart getHead() { return head; }
}