package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.ChomperAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public class ChomperModel<T extends Chomper> extends AbstractBaseLeafModel<T> {
    protected final ModelPart stem;
    protected final ModelPart stemPart;
    protected final ModelPart stemSeg1;
    protected final ModelPart stemSegPart1;
    protected final ModelPart stemSeg2;
    protected final ModelPart stemSegPart2;
    protected final ModelPart neckBase;
    protected final ModelPart neckLeaves;
    protected final ModelPart neckLeaf1;
    protected final ModelPart neckLeaf2;
    protected final ModelPart neckLeaf3;
    protected final ModelPart head;
    protected final ModelPart tongue;
    protected final ModelPart tongueSeg;
    protected final ModelPart jaw;
    protected final ModelPart leaf11;
    protected final ModelPart leaf12;
    protected final ModelPart leaf21;
    protected final ModelPart leaf22;
    protected final ModelPart leaf31;
    protected final ModelPart leaf32;
    protected final ModelPart leaf41;
    protected final ModelPart leaf42;

	public ChomperModel(ModelPart root) {
        super(root);
        stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        stemSeg1 = stem.getChild("stemSeg1");
        stemSegPart1 = stemSeg1.getChild("stemSegPart1");
        stemSeg2 = stemSeg1.getChild("stemSeg2");
        stemSegPart2 = stemSeg2.getChild("stemSegPart2");
        neckBase = stemSeg2.getChild("neckBase");
        neckLeaves = neckBase.getChild("neckLeaves");
        neckLeaf1 = neckLeaves.getChild("neckLeaf1");
        neckLeaf2 = neckLeaves.getChild("neckLeaf2");
        neckLeaf3 = neckLeaves.getChild("neckLeaf3");
        head = neckBase.getChild("head");
        tongue = neckBase.getChild("tongue");
        tongueSeg = tongue.getChild("tongueSeg");
        jaw = neckBase.getChild("jaw");
        leaf11 = leaf1.getChild("leaf11");
        leaf12 = leaf11.getChild("leaf12");
        leaf21 = leaf2.getChild("leaf21");
        leaf22 = leaf21.getChild("leaf22");
        leaf31 = leaf3.getChild("leaf31");
        leaf32 = leaf31.getChild("leaf32");
        leaf41 = leaf4.getChild("leaf41");
        leaf42 = leaf41.getChild("leaf42");
    }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(104, 28).addBox(-3, -2, -3, 6, 2, 6), PartPose.ZERO);

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.4363F, 0, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(120, 56).addBox(-1, -7.01F, -1, 2, 9, 2, new CubeDeformation(-0.025F)), PartPose.offset(0, 0, 0));

        PartDefinition stemSeg1 = stem.addOrReplaceChild("stemSeg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -6.75F, 0, -0.5672F, 0, 0));
        stemSeg1.addOrReplaceChild("stemSegPart1", CubeListBuilder.create().texOffs(120, 46).addBox(-1, -8, -1, 2, 8, 2), PartPose.offset(0, 0.25F, 0));

        PartDefinition stemSeg2 = stemSeg1.addOrReplaceChild("stemSeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -7.75F, 0, 1.7453F, 0, 0));
        stemSeg2.addOrReplaceChild("stemSegPart2", CubeListBuilder.create().texOffs(120, 36).addBox(-1, -8, -1, 2, 8, 2, new CubeDeformation(-0.025F)), PartPose.offset(0, 0.25F, 0));

        PartDefinition neckBase = stemSeg2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(100, 67).addBox(-5, -5, -4, 10, 10, 4)
                .texOffs(44, 25).addBox(0, -8, -2.5F, 0, 3, 3), PartPose.offsetAndRotation(0, -7.75F, 0, -0.5236F, 0, 0));

        PartDefinition neckLeaves = neckBase.addOrReplaceChild("neckLeaves", CubeListBuilder.create(), PartPose.ZERO);
        neckLeaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(112, 81).addBox(-2.5F, 0, 0, 5, 0, 6), PartPose.offsetAndRotation(0, -2.5F, 0, 0.5236F, 0, 0));
        neckLeaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(112, 87).addBox(-2.5F, 0, 0, 5, 0, 6), PartPose.offsetAndRotation(2.5F, 0, 0, 0.5236F, 0, 1.5708F));
        neckLeaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(112, 93).addBox(-2.5F, 0, 0, 5, 0, 6), PartPose.offsetAndRotation(-2.5F, 0, 0, 0.5236F, 0, -1.5708F));

        neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(44, 14).addBox(0, -10, -10, 0, 4, 10)
                .texOffs(0, 0).addBox(-6, -6, -10, 12, 6, 10)
                .texOffs(0, 32).addBox(-7, -2, -11, 14, 2, 12)
                .texOffs(44, 0).addBox(-6, 0, -10, 12, 2, 10, new CubeDeformation(-0.001F)), PartPose.offset(0, 0, -3.75F));
        PartDefinition tongue = neckBase.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(44, 32).addBox(-1, -1, -5, 2, 2, 6), PartPose.offsetAndRotation(0, 0, -4, 0.1309F, 0, 0));
        tongue.addOrReplaceChild("tongueSeg", CubeListBuilder.create().texOffs(54, 32).addBox(-0.5F, -0.5F, -4, 1, 1, 4), PartPose.offset(0, 0, -5));
        neckBase.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 16).addBox(-6, 0, -10, 12, 6, 10, new CubeDeformation(-0.0001F))
                .texOffs(0, 46).addBox(-7, -0.025F, -11, 14, 2, 12, new CubeDeformation(-0.025F))
                .texOffs(44, 12).addBox(-6, -2, -10, 12, 2, 10, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0, 0, -3.75F, 0.3927F, 0, 0));

        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -1, -5.5F, 5, 2, 5), PartPose.offsetAndRotation(2, 0, -2, -0.3927F, -0.8727F, 0));
        PartDefinition leaf11 = leaf1.addOrReplaceChild("leaf11", CubeListBuilder.create().texOffs(100, 0).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 1, -5.5F, 0.6109F, 0, 0));
        leaf11.addOrReplaceChild("leaf12", CubeListBuilder.create().texOffs(105, 3).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -3, -0.6109F, 0, 0));

        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 7).addBox(-2.5F, -1, -5.5F, 5, 2, 5), PartPose.offsetAndRotation(-2, 0, -2, -0.3927F, 0.8727F, 0));
        PartDefinition leaf21 = leaf2.addOrReplaceChild("leaf21", CubeListBuilder.create().texOffs(100, 7).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 1, -5.5F, 0.6109F, 0, 0));
        leaf21.addOrReplaceChild("leaf22", CubeListBuilder.create().texOffs(105, 10).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -3, -0.6109F, 0, 0));

        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 14).addBox(-2.5F, -1, -5.5F, 5, 2, 5), PartPose.offsetAndRotation(2, 0, 2, -0.3927F, -2.2689F, 0));
        PartDefinition leaf31 = leaf3.addOrReplaceChild("leaf31", CubeListBuilder.create().texOffs(100, 14).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 1, -5.5F, 0.6109F, 0, 0));
        leaf31.addOrReplaceChild("leaf32", CubeListBuilder.create().texOffs(105, 17).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -3, -0.6109F, 0, 0));
        
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(108, 21).addBox(-2.5F, -1, -5.5F, 5, 2, 5), PartPose.offsetAndRotation(-2, 0, 2, -0.3927F, 2.2689F, 0));
        PartDefinition leaf41 = leaf4.addOrReplaceChild("leaf41", CubeListBuilder.create().texOffs(100, 21).addBox(-2.5F, 0, -3, 5, 0, 3), PartPose.offsetAndRotation(0, 1, -5.5F, 0.6109F, 0, 0));
        leaf41.addOrReplaceChild("leaf42", CubeListBuilder.create().texOffs(105, 24).addBox(-1.5F, 0, -2, 3, 0, 2), PartPose.offsetAndRotation(0, 0, -3, -0.6109F, 0, 0));


        return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        if (entity.isPlantAlive()) {
            stemSeg1.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.175F;
            stemSeg2.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.125F;
            neckBase.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.2F;

            stem.xRot += headPitch * Mth.DEG_TO_RAD * 0.5F;
            stemSeg1.xRot += headPitch * Mth.DEG_TO_RAD * 0.25F;
            stemSeg2.xRot += headPitch * Mth.DEG_TO_RAD * 0.125F;
            neckBase.xRot += headPitch * Mth.DEG_TO_RAD * 0.125F;
        }
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            neckBase.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, ChomperAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, entity.isAttackMode() ? ChomperAnimation.idleAlt : ChomperAnimation.idle, ageInTicks, i);
        animate(entity.leafAnim, ChomperAnimation.leafIdle, ageInTicks, i);

        animate(entity.dyingAnim, ChomperAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, ChomperAnimation.revive, ageInTicks);
        animate(entity.sitAnim, ChomperAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, ChomperAnimation.unSit, ageInTicks);
        animate(entity.pottedAnim, ChomperAnimation.potted, ageInTicks);
        animate(entity.sleepStartAnim, ChomperAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, ChomperAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, ChomperAnimation.sleepIdle, ageInTicks);

//        animate(entity.actionAnim, entity.getChompState() > 1 ? ChomperAnimation.chompEat : ChomperAnimation.chompBite, ageInTicks, (entity.isAttackMode() ? 1.3F : 1) * i);
        if (entity.isAttackMode())
            animate(entity.actionAnim, ChomperAnimation.chompAttack, ageInTicks, i);
        else animate(entity.actionAnim, entity.getChompState() > 1 ? ChomperAnimation.chompEat : ChomperAnimation.chompBite, ageInTicks, (entity.isAttackMode() ? 1.3F : 1) * i);
        animate(entity.jawIdleAnim, entity.isAttackMode() ? ChomperAnimation.jawIdleAlt : ChomperAnimation.jawIdle, ageInTicks, i);
        animate(entity.chewingAnim, ChomperAnimation.jawChewing, ageInTicks, i);
        animate(entity.swallowAnim, ChomperAnimation.finishedChewing, ageInTicks, i);
    }

//    @Override
//    public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
//        super.extraAnim(entity, properties, invert);
//        float partialTick = properties.partialTick();
//        float ageInTicks = properties.ageInTicks();
//        float limbSwing = properties.limbSwing();
//        float limbSwingAmount = properties.limbSwingAmount();
//        float bodyRot = properties.bodyRotation();
//        float bodyRotAmount = properties.bodyRotationAmount();
//        float fall = properties.fall();
//    }

    @Override public @NotNull ModelPart getHead() { return neckBase; }

    @Override
    protected void walkAnim(T entity, FWModelProperties properties, boolean invert) {
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float leafSwing = properties.leafSwing();
        float leafSwingAmount = properties.leafSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

        float fallX = (float) (fall * Math.toRadians(30));

        float lfsm = Math.min(0.5F, 3 * leafSwingAmount);

        float s1 = Mth.cos(leafSwing) * lfsm;
        float s11 = Math.min(0, s1);
        float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
        float s11p = Math.min(0, s1p);

        float s2 = Mth.sin(leafSwing) * lfsm;
        float s21 = Math.min(0, s2);
        float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
        float s21p = Math.min(0, s2p);

//        stemBase.y += -lfsm * 2;
//        stemBase.zRot += s2 * 0.15F;
        leaf1.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
        leaf2.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
        leaf3.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
        leaf4.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));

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
        leaf11.offsetRotation(new Vector3f(wRot2 + walkRot + fallX /*+ bRot2*/, 0, 0));
        leaf21.offsetRotation(new Vector3f(wRot1 + walkRot + fallX /*+ bRot1*/, 0, 0));
        leaf31.offsetRotation(new Vector3f(wRot1 + walkRot + fallX /*+ bRot1*/, 0, 0));
        leaf41.offsetRotation(new Vector3f(wRot2 + walkRot + fallX /*+ bRot2*/, 0, 0));
    }
}