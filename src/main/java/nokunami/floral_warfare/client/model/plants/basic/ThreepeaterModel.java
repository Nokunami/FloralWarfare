package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.core.Rotations;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.ThreepeaterAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Threepeater;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.minecraft.client.renderer.entity.LivingEntityRenderer.isEntityUpsideDown;
import static nokunami.floral_warfare.client.model.FWModelUtils.setupPartHead;

public class ThreepeaterModel<T extends Threepeater> extends AbstractBaseLeafModel<T> {
    protected final ModelPart stem;
    protected final ModelPart stemPart;
    protected final ModelPart neckBase;
    protected final ModelPart head;
    protected final ModelPart headBlink;
    protected final ModelPart backLeaf;
    protected final ModelPart centerBackLeaf;
    protected final ModelPart barrel;
    protected final ModelPart barrelTrim;
    protected final ModelPart stem1;
    protected final ModelPart stemPart1;
    protected final ModelPart neckBase1;
    protected final ModelPart head1;
    protected final ModelPart headBlink1;
    protected final ModelPart backLeaf1;
    protected final ModelPart backLeaf11;
    protected final ModelPart backLeaf12;
    protected final ModelPart barrel1;
    protected final ModelPart barrelTrim1;
    protected final ModelPart stem2;
    protected final ModelPart stemPart2;
    protected final ModelPart neckBase2;
    protected final ModelPart head2;
    protected final ModelPart headBlink2;
    protected final ModelPart backLeaf2;
    protected final ModelPart backLeaf21;
    protected final ModelPart backLeaf22;
    protected final ModelPart backLeaf23;
    protected final ModelPart barrel2;
    protected final ModelPart barrelTrim2;

	public ThreepeaterModel(ModelPart root) {
        super(root);
        stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        neckBase = stem.getChild("neckBase");
        head = neckBase.getChild("head");
        headBlink = head.getChild("headBlink");
        backLeaf = head.getChild("backLeaf");
        centerBackLeaf = backLeaf.getChild("centerBackLeaf");
        barrel = head.getChild("barrel");
        barrelTrim = barrel.getChild("barrelTrim");
        stem1 = stemBase.getChild("stem1");
        stemPart1 = stem1.getChild("stemPart1");
        neckBase1 = stem1.getChild("neckBase1");
        head1 = neckBase1.getChild("head1");
        headBlink1 = head1.getChild("headBlink1");
        backLeaf1 = head1.getChild("backLeaf1");
        backLeaf11 = backLeaf1.getChild("backLeaf11");
        backLeaf12 = backLeaf1.getChild("backLeaf12");
        barrel1 = head1.getChild("barrel1");
        barrelTrim1 = barrel1.getChild("barrelTrim1");
        stem2 = stemBase.getChild("stem2");
        stemPart2 = stem2.getChild("stemPart2");
        neckBase2 = stem2.getChild("neckBase2");
        head2 = neckBase2.getChild("head2");
        headBlink2 = head2.getChild("headBlink2");
        backLeaf2 = head2.getChild("backLeaf2");
        backLeaf21 = backLeaf2.getChild("backLeaf21");
        backLeaf22 = backLeaf2.getChild("backLeaf22");
        backLeaf23 = backLeaf2.getChild("backLeaf23");
        barrel2 = head2.getChild("barrel2");
        barrelTrim2 = barrel2.getChild("barrelTrim2");
	}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 28).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0.75F, 0.2618F, 0, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(38, 0).addBox(-0.5F, -11, -0.5F, 1, 10, 1), PartPose.offset(0, 2, 0));

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 22).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offsetAndRotation(0, -8, 0, -0.2618F, 0, 0));
        PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.offset(0, -2, 0));
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 11).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.ZERO);

        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, -3, 3));
        backLeaf.addOrReplaceChild("centerBackLeaf", CubeListBuilder.create().texOffs(22, 6).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(0, 0, 0, -0.7418F, 0, 0));
        
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -1.5F, 3, 3, 2), PartPose.offset(0, -0.75F, -3));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(26, 0).addBox(-2, -2, -2, 4, 4, 2), PartPose.offset(0, 0, -1));

        PartDefinition stem1 = stemBase.addOrReplaceChild("stem1", CubeListBuilder.create(), PartPose.offsetAndRotation(1, -2, 0, 0.1309F, 0, 0.7854F));
        stem1.addOrReplaceChild("stemPart1", CubeListBuilder.create().texOffs(38, 27).addBox(-0.5F, -8.5F, -0.5F, 1, 8, 1), PartPose.offset(0, 2, 0));

        PartDefinition neckBase1 = stem1.addOrReplaceChild("neckBase1", CubeListBuilder.create().texOffs(0, 49).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offsetAndRotation(0, -6, 0, 0, 0, -0.6545F));
        PartDefinition head1 = neckBase1.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.offset(0, -2, 0));
        head1.addOrReplaceChild("headBlink1", CubeListBuilder.create().texOffs(0, 38).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.ZERO);

        PartDefinition backLeaf1 = head1.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0, -3, 3));
        backLeaf1.addOrReplaceChild("backLeaf11", CubeListBuilder.create().texOffs(22, 33).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(1.75F, 0, 0, -0.7418F, 0, 0.0873F));
        backLeaf1.addOrReplaceChild("backLeaf12", CubeListBuilder.create().texOffs(22, 38).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(-1.75F, 0, 0, -0.7418F, 0, -0.0873F));

        PartDefinition barrel1 = head1.addOrReplaceChild("barrel1", CubeListBuilder.create().texOffs(16, 27).addBox(-1.5F, -1.5F, -1.5F, 3, 3, 2), PartPose.offset(0, -0.75F, -3));
        barrel1.addOrReplaceChild("barrelTrim1", CubeListBuilder.create().texOffs(26, 27).addBox(-2, -2, -2, 4, 4, 2), PartPose.offset(0, 0, -1));

        PartDefinition stem2 = stemBase.addOrReplaceChild("stem2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1, -2, 0, 0.1309F, 0, -0.7854F));
        stem2.addOrReplaceChild("stemPart2", CubeListBuilder.create().texOffs(38, 54).addBox(-0.5F, -8.5F, -0.5F, 1, 8, 1), PartPose.offset(0, 2, 0));

        PartDefinition neckBase2 = stem2.addOrReplaceChild("neckBase2", CubeListBuilder.create().texOffs(0, 76).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offsetAndRotation(0, -6, 0, 0, 0, 0.6545F));
        PartDefinition head2 = neckBase2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 54).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.offset(0, -2, 0));
        head2.addOrReplaceChild("headBlink2", CubeListBuilder.create().texOffs(0, 65).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.ZERO);

        PartDefinition backLeaf2 = head2.addOrReplaceChild("backLeaf2", CubeListBuilder.create(), PartPose.offset(0, -3, 3));
        backLeaf2.addOrReplaceChild("backLeaf21", CubeListBuilder.create().texOffs(22, 60).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(1.75F, 0, 0, -0.7418F, 0, 0.0873F));
        backLeaf2.addOrReplaceChild("backLeaf22", CubeListBuilder.create().texOffs(22, 65).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(-1.75F, 0, 0, -0.7418F, 0, -0.0873F));
        backLeaf2.addOrReplaceChild("backLeaf23", CubeListBuilder.create().texOffs(22, 70).addBox(-1.5F, -2, 0, 3, 2, 3), PartPose.offsetAndRotation(0, 2, 0, -1.2217F, 0, 0));

        PartDefinition barrel2 = head2.addOrReplaceChild("barrel2", CubeListBuilder.create().texOffs(16, 54).addBox(-1.5F, -1.5F, -1.5F, 3, 3, 2), PartPose.offset(0, -0.75F, -3));
        barrel2.addOrReplaceChild("barrelTrim2", CubeListBuilder.create().texOffs(26, 54).addBox(-2, -2, -2, 4, 4, 2), PartPose.offset(0, 0, -1));

        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(108, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(108, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(108, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(108, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, 2.3562F, 0));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.isPlantAlive()) {
            head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
            head.xRot = headPitch * Mth.DEG_TO_RAD;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        var leftHead = entity.getHeads(0);
        var rightHead = entity.getHeads(1);
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, ThreepeaterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ThreepeaterAnimation.idleMid, ageInTicks, i);
        if (leftHead != null)
            animate(leftHead.idleAnim, ThreepeaterAnimation.idleLeft, ageInTicks, i);
        if (rightHead != null)
            animate(rightHead.idleAnim, ThreepeaterAnimation.idleRight, ageInTicks, i);
        animate(entity.leafAnim, ThreepeaterAnimation.leafIdle, ageInTicks, i);
        animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
        animate(entity.dyingAnim, ThreepeaterAnimation.deadOrDownMid, ageInTicks);
        animate(entity.dyingAnim, ThreepeaterAnimation.deadOrDownLeft, ageInTicks);
        animate(entity.dyingAnim, ThreepeaterAnimation.deadOrDownRight, ageInTicks);
        animate(entity.reviveAnim, ThreepeaterAnimation.revive, ageInTicks);
        animate(entity.reviveAnim, ThreepeaterAnimation.reviveLeft, ageInTicks);
        animate(entity.reviveAnim, ThreepeaterAnimation.reviveRight, ageInTicks);
        animate(entity.actionAnim1, ThreepeaterAnimation.parentShoot, ageInTicks, i);
        if (leftHead != null)
            animate(leftHead.actionAnim1, ThreepeaterAnimation.leftShoot, ageInTicks, i);
        if (rightHead != null)
            animate(rightHead.actionAnim1, ThreepeaterAnimation.rightShoot, ageInTicks, i);
        if (leftHead == null)
            applyStatic(ThreepeaterAnimation.leftNull);
        if (rightHead == null)
            applyStatic(ThreepeaterAnimation.rightNull);
    }

    @Override
    public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
        super.extraAnim(entity, properties, invert);
        float partialTick = properties.partialTick();
        var left = entity.getHeads(0);
        var right = entity.getHeads(1);
        if (left != null) setupPartHead(entity, head1, left, partialTick, false);
        if (right != null) setupPartHead(entity, head2, right, partialTick, false);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

    @Override
    public void blink(T entity, float partialTick) {
        super.blink(entity, partialTick);
        var left = entity.getHeads(0);
        var right = entity.getHeads(1);
        headBlink1.visible = left == null || left.isBlinking();
        headBlink2.visible = right == null || right.isBlinking();
    }
}