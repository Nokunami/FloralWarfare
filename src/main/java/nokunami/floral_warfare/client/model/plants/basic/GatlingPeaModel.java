package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.GatlingPeaAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.GatlingPea;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class GatlingPeaModel<T extends GatlingPea> extends AbstractPeashooterModel<T> {
//    private final ModelPart stem;
//    private final ModelPart stemPart;
//    private final ModelPart head;
//    private final ModelPart helmet;
//    private final ModelPart helmetStrap;
//    private final ModelPart eyeBrows;
//    private final ModelPart leftBrow;
//    private final ModelPart rightBrow;
//    private final ModelPart backLeaf;
//    private final ModelPart backLeafLeft;
//    private final ModelPart backLeafMid;
//    private final ModelPart backLeafRight;
//    private final ModelPart barrel;
//    private final ModelPart barrelTrim;
//    private final ModelPart gatlingBarrel;
//    private final ModelPart gatlingBarrel1;
//    private final ModelPart gatlingBarrel2;
//    private final ModelPart gatlingBarrel3;
//    private final ModelPart gatlingBarrel4;

    private final ModelPart eyeBrows;
    private final ModelPart leftBrow;
    private final ModelPart rightBrow;
    private final ModelPart backLeafLeft;
    private final ModelPart backLeafMid;
    private final ModelPart backLeafRight;
    private final ModelPart gatlingBarrel;
    private final ModelPart gatlingBarrel1;
    private final ModelPart gatlingBarrel2;
    private final ModelPart gatlingBarrel3;
    private final ModelPart gatlingBarrel4;
    private final ModelPart helmetJoint;
    private final ModelPart helmet;
    private final ModelPart helmetStrap;

    private static final float leafRotX = (float) Math.toRadians(12.5);

	public GatlingPeaModel(ModelPart root) {
        super(root);
//        stem = stemBase.getChild("stem");
//        stemPart = stem.getChild("stemPart");
//        head = stem.getChild("head");
//        helmet = head.getChild("helmet");
//        helmetStrap = helmet.getChild("helmetStrap");
//        eyeBrows = head.getChild("eyeBrows");
//        leftBrow = eyeBrows.getChild("leftBrow");
//        rightBrow = eyeBrows.getChild("rightBrow");
//        backLeaf = head.getChild("backLeaf");
//        backLeafLeft = backLeaf.getChild("backLeafLeft");
//        backLeafMid = backLeaf.getChild("backLeafMid");
//        backLeafRight = backLeaf.getChild("backLeafRight");
//        barrel = head.getChild("barrel");
//        barrelTrim = barrel.getChild("barrelTrim");
//        gatlingBarrel = head.getChild("gatlingBarrel");
//        gatlingBarrel1 = gatlingBarrel.getChild("gatlingBarrel1");
//        gatlingBarrel2 = gatlingBarrel.getChild("gatlingBarrel2");
//        gatlingBarrel3 = gatlingBarrel.getChild("gatlingBarrel3");
//        gatlingBarrel4 = gatlingBarrel.getChild("gatlingBarrel4");
        
        eyeBrows = head.getChild("eyeBrows");
        leftBrow = eyeBrows.getChild("leftBrow");
        rightBrow = eyeBrows.getChild("rightBrow");
        backLeafLeft = backLeaf.getChild("backLeafLeft");
        backLeafMid = backLeaf.getChild("backLeafMid");
        backLeafRight = backLeaf.getChild("backLeafRight");
        gatlingBarrel = head.getChild("gatlingBarrel");
        gatlingBarrel1 = gatlingBarrel.getChild("gatlingBarrel1");
        gatlingBarrel2 = gatlingBarrel.getChild("gatlingBarrel2");
        gatlingBarrel3 = gatlingBarrel.getChild("gatlingBarrel3");
        gatlingBarrel4 = gatlingBarrel.getChild("gatlingBarrel4");
        helmetJoint = neckBase.getChild("helmetJoint");
        helmet = helmetJoint.getChild("helmet");
        helmetStrap = helmet.getChild("helmetStrap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//        PartDefinition stemBase = partdefinition.getChild("bone").addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 32).addBox(-2, -2, -2, 4, 2, 4, ModelPartUtils.noDeform), PartPose.ZERO);
//        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
//        stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 38).addBox(-1, -9, -1, 2, 10, 2, ModelPartUtils.noDeform), PartPose.ZERO);
//        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
//                .texOffs(0, 23).addBox(-2, 0, -2, 4, 2, 4, ModelPartUtils.noDeform)
//                .texOffs(0, 0).addBox(-3.5F, -6, -4, 7, 7, 9, ModelPartUtils.noDeform), PartPose.offset(0, -9, 0));
//
//        PartDefinition helmet = head.addOrReplaceChild("helmet", CubeListBuilder.create()
//                .texOffs(0, 32).addBox(-4.5F, -6, -5, 9, 6, 10, ModelPartUtils.noDeform)
//                .texOffs(0, 48).addBox(-4.5F, -3, -6, 9, 1, 1, ModelPartUtils.noDeform)
//                .texOffs(0, 50).addBox(-5.5F, -1, 4, 11, 1, 2, ModelPartUtils.noDeform)
//                .texOffs(0, 53).addBox(3.5F, -4, -1, 2, 4, 5, ModelPartUtils.noDeform)
//                .texOffs(14, 53).addBox(-5.5F, -4, -1, 2, 4, 5, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, -1.5F, 0.25F, -0.1658F, 0, 0));
//        helmet.addOrReplaceChild("helmetStrap", CubeListBuilder.create().texOffs(26, 51).addBox(-4, 0, -0.5F, 8, 6, 1, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, -2, 0.5F, -0.48F, 0, 0));
//
//        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
//        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(23, 0).addBox(-1.75F, -1, -0.25F, 2, 1, 3, ModelPartUtils.noDeform), PartPose.offset(3.5F, -3, -4));
//        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(23, 4).addBox(-0.25F, -1, -0.25F, 2, 1, 3, ModelPartUtils.noDeform), PartPose.offset(-3.5F, -3, -4));
//
//        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, -1.25F, 5));
//        backLeaf.addOrReplaceChild("backLeafLeft", CubeListBuilder.create().texOffs(16, 23).addBox(-1.5F, 0, 0, 3, 2, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(2.5F, -0.25F, 0, -1.3963F, 0.2182F, -0.2182F));
//        backLeaf.addOrReplaceChild("backLeafMid", CubeListBuilder.create().texOffs(16, 23).addBox(-1.5F, 0, 0, 3, 2, 4, ModelPartUtils.noDeform), PartPose.rotation(-1.0036F, 0, 0));
//        backLeaf.addOrReplaceChild("backLeafRight", CubeListBuilder.create().texOffs(16, 23).addBox(-1.5F, 0, 0, 3, 2, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(-2.5F, -0.25F, 0, -1.3963F, -0.2182F, 0.2182F));
//
//        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -2, -2, 4, 4, 2, ModelPartUtils.noDeform), PartPose.offset(0, -1.25F, -3.75F));
//        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(12, 16).addBox(-3, -3, -2, 5, 5, 2, ModelPartUtils.noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));
//
//        PartDefinition gatlingBarrel = head.addOrReplaceChild("gatlingBarrel", CubeListBuilder.create(), PartPose.offset(0, -1.25F, -7.25F));
//
//        PartDefinition gatlingBarrel1 = gatlingBarrel.addOrReplaceChild("gatlingBarrel1", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
//        gatlingBarrel1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(26, 16).addBox(-0.5F, -0.5F, -1, 1, 1, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
//        PartDefinition gatlingBarrel2 = gatlingBarrel.addOrReplaceChild("gatlingBarrel2", CubeListBuilder.create(), PartPose.offset(1, 0, 0));
//        gatlingBarrel2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(26, 16).addBox(-0.5F, -0.5F, -1, 1, 1, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
//        PartDefinition gatlingBarrel3 = gatlingBarrel.addOrReplaceChild("gatlingBarrel3", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
//        gatlingBarrel3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(26, 16).addBox(-0.5F, -0.5F, -1, 1, 1, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
//        PartDefinition gatlingBarrel4 = gatlingBarrel.addOrReplaceChild("gatlingBarrel4", CubeListBuilder.create(), PartPose.offset(-1, 0, 0));
//        gatlingBarrel4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(26, 16).addBox(-0.5F, -0.5F, -1, 1, 1, 4, ModelPartUtils.noDeform), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
//
//        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7.5F, 5, 2, 6, ModelPartUtils.noDeform), PartPose.rotation(-0.2618F, -0.7854F, 0));
//        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7.5F, 5, 2, 6, ModelPartUtils.noDeform), PartPose.rotation(-0.2618F, 0.7854F, 0));
//        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7.5F, 5, 2, 6, ModelPartUtils.noDeform), PartPose.rotation(-0.2618F, -2.3562F, 0));
//        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7.5F, 5, 2, 6, ModelPartUtils.noDeform), PartPose.rotation(-0.2618F, 2.3562F, 0));

        PartDefinition neckBase = getPart(partdefinition).neckBase();
        PartDefinition head = getPart(partdefinition).head();
        head.addOrReplaceChild("faceMarkings", CubeListBuilder.create().texOffs(12, 14).addBox(-3.0F, -0.5F, -4.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.ZERO);

        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 34).addBox(-1.75F, -1, -0.25F, 2, 1, 3), PartPose.offset(3, -3, -4));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 34).addBox(-0.25F, -1, -0.25F, 2, 1, 3), PartPose.offset(-3, -3, -4));

        PartDefinition backLeaf = getPart(partdefinition).backLeaf();
        backLeaf.addOrReplaceChild("backLeafLeft", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, 0, 0, 3, 2, 4), PartPose.offsetAndRotation(2.5F, -1.25F, 5, -1.4835F, 0.2182F, -0.2182F));
        backLeaf.addOrReplaceChild("backLeafMid", CubeListBuilder.create().texOffs(28, 12).addBox(-1.5F, 0, 0, 3, 2, 4), PartPose.offsetAndRotation(0, -1, 5, -1.309F, 0, 0));
        backLeaf.addOrReplaceChild("backLeafRight", CubeListBuilder.create().texOffs(28, 18).addBox(-1.5F, 0, 0, 3, 2, 4), PartPose.offsetAndRotation(-2.5F, -1.25F, 5, -1.4835F, -0.2182F, 0.2182F));

        PartDefinition gatlingBarrel = head.addOrReplaceChild("gatlingBarrel", CubeListBuilder.create(), PartPose.offset(0, -0.75F, -6.75F));
        PartDefinition gatlingBarrel1 = gatlingBarrel.addOrReplaceChild("gatlingBarrel1", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
        gatlingBarrel1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(26, 38).addBox(-0.5F, -0.5F, -1, 1, 1, 3), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
        PartDefinition gatlingBarrel2 = gatlingBarrel.addOrReplaceChild("gatlingBarrel2", CubeListBuilder.create(), PartPose.offset(1, 0, 0));
        gatlingBarrel2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(34, 38).addBox(-0.5F, -0.5F, -1, 1, 1, 3), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
        PartDefinition gatlingBarrel3 = gatlingBarrel.addOrReplaceChild("gatlingBarrel3", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
        gatlingBarrel3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(26, 42).addBox(-0.5F, -0.5F, -1, 1, 1, 3), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
        PartDefinition gatlingBarrel4 = gatlingBarrel.addOrReplaceChild("gatlingBarrel4", CubeListBuilder.create(), PartPose.offset(-1, 0, 0));
        gatlingBarrel4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(34, 42).addBox(-0.5F, -0.5F, -1, 1, 1, 3), PartPose.offsetAndRotation(0, 0, -0.75F, 0, 0, -0.7854F));
        
        PartDefinition helmetJoint = neckBase.addOrReplaceChild("helmetJoint", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
        PartDefinition helmet = helmetJoint.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(0, 38).addBox(-4, -7.5F, -4.75F, 8, 4, 10)
                .texOffs(0, 54).addBox(-5, -5.5F, 0.25F, 10, 4, 6)
                .texOffs(0, 52).addBox(-4, -4.5F, -5.75F, 8, 1, 1), PartPose.offsetAndRotation(0, 1, -1, -0.2618F, 0, 0));
        helmet.addOrReplaceChild("helmetStrap", CubeListBuilder.create().texOffs(26, 52).addBox(-3.5F, -1, -0.5F, 7, 6, 1), PartPose.offsetAndRotation(0, -3.5F, 0.75F, -0.4363F, 0, 0));
        
        return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float) entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        float invertM = invert ? -1 : 1;
        if (entity.isPlantAlive()) {
            head.yRot += netHeadYaw * ((float)Math.PI / 180F);
            head.xRot += (headPitch * ((float)Math.PI / 180F)) * invertM;
            helmetJoint.yRot += netHeadYaw * ((float)Math.PI / 180F);
            helmetJoint.xRot += (headPitch * ((float)Math.PI / 180F)) * invertM;
        }
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f((Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f) * invertM, 0, 0));
            head.offsetRotation(new Vector3f((Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f) * invertM, 0, 0));
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.spawnAnim, GatlingPeaAnimation.spawnUnique, ageInTicks);
        animate(entity.idleAnim, entity.isGatlingMode() ? GatlingPeaAnimation.idleGatling : GatlingPeaAnimation.idle, ageInTicks, i);
        animate(entity.leafAnim, entity.isGatlingMode() ? GatlingPeaAnimation.leafIdleGatling : GatlingPeaAnimation.leafIdle, ageInTicks, i);
        animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
        animate(entity.dyingAnim, GatlingPeaAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, GatlingPeaAnimation.revive, ageInTicks);
        animate(entity.actionAnim, entity.isGatlingMode() ? GatlingPeaAnimation.shootGatling : GatlingPeaAnimation.shoot, ageInTicks, (!entity.isGatlingMode() && entity.getRepeats() > 1 ? 2 : 1) * i);
        animate(entity.gatlingOn, GatlingPeaAnimation.activateGatling, ageInTicks);
        animate(entity.gatlingOff, GatlingPeaAnimation.deactivateGatling, ageInTicks);
        animate(entity.transformed, GatlingPeaAnimation.transformed, ageInTicks);
    }

    @Override
    public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
        super.extraAnim(entity, properties, invert);
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

//        ModelPart stemBase = modelRoot().getChild("stemBase");
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
////        float sitX = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0,
////                sitZ = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0;
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F + sitX, 0, 0.1745F + sitZ);
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F, 0, 0.1745F);
//        boolean flag = entity.getFallFlyingTicks() > 4;
//        float limit = 1.5F;
//        if (flag) {
//            limit = (float)entity.getDeltaMovement().lengthSqr();
//            limit /= 0.25F;
//            limit *= limit * limit;
//        }
//        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
//            root().y -= limbSwingAmount * 2;
////            bone.y -= limbSwingAmount * 2;
//        }
//
//        float rot1 = 0.25F;
//        float rot2 = 0.25F;
//        float swingM1 = 1F;
//        float swingW1 = 1F;
//        float[] sinRotLimb = sinValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float[] sinRotLimb1 = sinValues(-limbSwing, 1, -limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float[] sinRotBody = sinValues(bodyRot, 1, bodyRot, 1, 2, bodyRotAmount, 0.25F, limit);
//        float[] cosRot = cosValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float[] cosRotBody = cosValues(bodyRot, 1, -bodyRot, 1, 2, bodyRotAmount, 0.25F, limit);
//        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
//        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
//        float wRot1 = Mth.sin(limbSwing * swingW1) * 4 * limbSwingAmount * rot1 / limit;
//        float wRot2 = Mth.sin((limbSwing * swingW1) + Mth.PI) * 4 * limbSwingAmount * rot1 / limit;
//        float wRot3 = Mth.sin(limbSwing * swingW1) * 1.25F * limbSwingAmount * rot1 / limit;
//        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot3 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//
////        if (shouldAnimate || entity.isAlive() && !entity.isInSittingPose()) {
////        }
////        leaf1.xRot += 1;
////        leaf1.offsetRotation(new Vector3f(sinRot2 + fallX, cosRot1, sinRot1 - fallZ));
////        leaf2.offsetRotation(new Vector3f(sinRot1 + fallX, cosRot1, -sinRot2 + fallZ));
////        leaf3.offsetRotation(new Vector3f(sinRot2 - fallX, cosRot2, -sinRot1 - fallZ));
////        leaf4.offsetRotation(new Vector3f(sinRot1 - fallX, cosRot2, sinRot2 + fallZ));
////        leaf1.offsetRotation(new Vector3f(sinRotLimb[1] + fallX, cosRot1, sinRotLimb[0] - fallZ));
////        leaf2.offsetRotation(new Vector3f(sinRotLimb[0] + fallX, cosRot1, -sinRotLimb[1] + fallZ));
////        leaf3.offsetRotation(new Vector3f(sinRotLimb[1] - fallX, cosRot2, -sinRotLimb[0] - fallZ));
////        leaf4.offsetRotation(new Vector3f(sinRotLimb[0] - fallX, cosRot2, sinRotLimb[1] + fallZ));
//
////        leaf1.offsetRotation(new Vector3f(sinRotLimb[0] + sinRotBody[0] + fallX, cosRot1 + cosRotBody[0], 0));
//        float walkRot = limbSwingAmount * 0.25F;
//        leaf1.offsetRotation(new Vector3f(wRot1 + walkRot, cosRot1, wRot2));
//        leaf2.offsetRotation(new Vector3f(wRot2 + walkRot, cosRot1, wRot2));
//        leaf3.offsetRotation(new Vector3f(wRot2 + walkRot, cosRot2, wRot3));
//        leaf4.offsetRotation(new Vector3f(wRot1 + walkRot, cosRot2, wRot3));
    }

    @Override
    public void blink(T entity, float partialTick) {
        super.blink(entity, partialTick);
        eyeBrows.y += entity.isBlinking() ? 1 : 0;
    }

    @Override
    public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
        super.copyTo(model);
        if (model instanceof GatlingPeaModel<?> peaModel) {
            eyeBrows.visible = peaModel.eyeBrows.visible;
            leftBrow.visible = peaModel.leftBrow.visible;
            rightBrow.visible = peaModel.rightBrow.visible;
            backLeafLeft.visible = peaModel.backLeafLeft.visible;
            backLeafMid.visible = peaModel.backLeafMid.visible;
            backLeafRight.visible = peaModel.backLeafRight.visible;
            gatlingBarrel.visible = peaModel.gatlingBarrel.visible;
            gatlingBarrel1.visible = peaModel.gatlingBarrel1.visible;
            gatlingBarrel2.visible = peaModel.gatlingBarrel2.visible;
            gatlingBarrel3.visible = peaModel.gatlingBarrel3.visible;
            gatlingBarrel4.visible = peaModel.gatlingBarrel4.visible;
            helmetJoint.visible = peaModel.helmetJoint.visible;
            helmet.visible = peaModel.helmet.visible;
            helmetStrap.visible = peaModel.helmetStrap.visible;
        }
    }
}