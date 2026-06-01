package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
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
import net.minecraft.world.entity.boss.wither.WitherBoss;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.ThreepeaterAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Threepeater;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.entity.LivingEntityRenderer.isEntityUpsideDown;
import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class ThreepeaterModel<T extends Threepeater> extends AbstractBaseLeafModel<T> {
    private final ModelPart stem1;
    private final ModelPart head;
    private final ModelPart backLeaf;
    private final ModelPart backLeaf1;
    private final ModelPart barrel;
    private final ModelPart barrelTrim;
    private final ModelPart stem2;
    private final ModelPart head2;
    private final ModelPart backLeaf2;
    private final ModelPart backLeaf21;
    private final ModelPart backLeaf22;
    private final ModelPart barrel2;
    private final ModelPart barrelTrim2;
    private final ModelPart stem3;
    private final ModelPart head3;
    private final ModelPart backLeaf3;
    private final ModelPart backLeaf31;
    private final ModelPart backLeaf32;
    private final ModelPart backLeaf33;
    private final ModelPart barrel3;
    private final ModelPart barrelTrim3;

	public ThreepeaterModel(ModelPart root) {
        super(root);
        stem1 = stemBase.getChild("stem1");
        head = stem1.getChild("head");
        backLeaf = head.getChild("backLeaf");
        backLeaf1 = backLeaf.getChild("backLeaf1");
        barrel = head.getChild("barrel");
        barrelTrim = barrel.getChild("barrelTrim");
        stem2 = stemBase.getChild("stem2");
        head2 = stem2.getChild("head2");
        backLeaf2 = head2.getChild("backLeaf2");
        backLeaf21 = backLeaf2.getChild("backLeaf21");
        backLeaf22 = backLeaf2.getChild("backLeaf22");
        barrel2 = head2.getChild("barrel2");
        barrelTrim2 = barrel2.getChild("barrelTrim2");
        stem3 = stemBase.getChild("stem3");
        head3 = stem3.getChild("head3");
        backLeaf3 = head3.getChild("backLeaf3");
        backLeaf31 = backLeaf3.getChild("backLeaf31");
        backLeaf32 = backLeaf3.getChild("backLeaf32");
        backLeaf33 = backLeaf3.getChild("backLeaf33");
        barrel3 = head3.getChild("barrel3");
        barrelTrim3 = barrel3.getChild("barrelTrim3");
	}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition stem1 = stemBase.addOrReplaceChild("stem1", CubeListBuilder.create().texOffs(38, 0).addBox(-0.5F, -9, -0.5F, 1, 10, 1, noDeform), PartPose.offsetAndRotation(0, -2, 1, 0.3491F, 0, 0));
        PartDefinition head = stem1.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 0).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform), PartPose.offsetAndRotation(0, -8.5F, 0, -0.3054F, 0, 0));

        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create().texOffs(22, 6).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.rotation(-0.7418F, 0, 0));

        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -2.25F, -2.5F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(26, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem2 = stemBase.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(22, 23).addBox(-0.5F, -6.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(-1, -2, 0, 0.1309F, 0, -0.7854F));
        PartDefinition head2 = stem2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 27).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 16).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform), PartPose.offsetAndRotation(0, -6.5F, 0, 0, 0, 0.6545F));

        PartDefinition backLeaf2 = head2.addOrReplaceChild("backLeaf2", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        backLeaf2.addOrReplaceChild("backLeaf21", CubeListBuilder.create().texOffs(26, 22).addBox(-1.75F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(2, 0, 0, -0.7418F, 0, 0.0873F));
        backLeaf2.addOrReplaceChild("backLeaf22", CubeListBuilder.create().texOffs(26, 27).addBox(-1.75F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-1.5F, 0, 0, -0.7418F, 0, -0.0873F));

        PartDefinition barrel2 = head2.addOrReplaceChild("barrel2", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -2.25F, -2.5F));
        barrel2.addOrReplaceChild("barrelTrim2", CubeListBuilder.create().texOffs(26, 16).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition stem3 = stemBase.addOrReplaceChild("stem3", CubeListBuilder.create().texOffs(22, 39).addBox(-0.5F, -6.5F, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(1, -2, 0, 0.1309F, 0, 0.7854F));
        PartDefinition head3 = stem3.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(0, 43).addBox(-1.5F, -1.5F, -1.5F, 3, 2, 3, noDeform)
                .texOffs(0, 32).addBox(-2.5F, -5.5F, -3, 5, 5, 6, noDeform), PartPose.offsetAndRotation(0, -6.5F, 0, 0, 0, -0.6545F));

        PartDefinition backLeaf3 = head3.addOrReplaceChild("backLeaf3", CubeListBuilder.create(), PartPose.offset(0, -4.5F, 3));
        backLeaf3.addOrReplaceChild("backLeaf31", CubeListBuilder.create().texOffs(26, 38).addBox(-1.75F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(2, 0, 0, -0.7418F, 0, 0.0873F));
        backLeaf3.addOrReplaceChild("backLeaf32", CubeListBuilder.create().texOffs(26, 43).addBox(-1.75F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(-1.5F, 0, 0, -0.7418F, 0, -0.0873F));
        backLeaf3.addOrReplaceChild("backLeaf33", CubeListBuilder.create().texOffs(26, 48).addBox(-1.5F, -2, 0, 3, 2, 3, noDeform), PartPose.offsetAndRotation(0, 2, 0, -1.2217F, 0, 0));

        PartDefinition barrel3 = head3.addOrReplaceChild("barrel3", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -2.25F, -2.5F));
        barrel3.addOrReplaceChild("barrelTrim3", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
//        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (entity.isPlantAlive()) {
            head.yRot = netHeadYaw * ((float)Math.PI / 180F);
            head.xRot = -1.2654F + headPitch * ((float)Math.PI / 180F);
        }

        animate(entity.idleAnim, ThreepeaterAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

    @Override
    public void prepareMobModel(T pEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick) {
        super.prepareMobModel(pEntity, pLimbSwing, pLimbSwingAmount, pPartialTick);
    }

//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setPart(stem1).posRot(0, -2, 1, 0.3491, 0, 0);
//        setPart(head).posRot(0, -8.5, 0, -0.3054, 0, 0);
//        setPart(backLeaf).pos(0, -4.5, 3);
//        setPart(backLeaf1).rot(-0.7418, 0, 0);
//        setPart(barrel).pos(0, -2.25, -2.5);
//        setPart(barrelTrim).pos(0.5, 0.5, -1.5);
//
//        setPart(stem2).posRot(-1, -2, 0, 0.1309, 0, -0.7854);
//        setPart(head2).posRot(0, -6.5, 0, 0, 0, 0.5672);
//        setPart(backLeaf2).pos(0, -4.5, 3);
//        setPart(backLeaf21).posRot(2, 0, 0, -0.7418, 0, 0.0873);
//        setPart(backLeaf22).posRot(-1.5, 0, 0, -0.7418, 0, -0.0873);
//        setPart(barrel2).pos(0, -2.25, -2.5);
//        setPart(barrelTrim2).pos(0.5, 0.5, -1.5);
//
//        setPart(stem3).posRot(1, -2, 0, 0.1309, 0, 0.7854);
//        setPart(head3).posRot(0, -6.5, 0, 0, 0, -0.5672);
//        setPart(backLeaf3).pos(0, -4.5, 3);
//        setPart(backLeaf31).posRot(2, 0, 0, -0.7418, 0, 0.0873);
//        setPart(backLeaf32).posRot(-1.5, 0, 0, -0.7418, 0, -0.0873);
//        setPart(backLeaf33).posRot(0, 2, 0, -1.2217, 0, 0);
//        setPart(barrel3).pos(0, -2.25, -2.5);
//        setPart(barrelTrim3).pos(0.5, 0.5, -1.5);
//    }

    @Override public @NotNull ModelPart getHead() { return head; }

    private static <T extends WitherBoss> void setupHeadRotation(T pWither, ModelPart pPart, int pHead) {
        pPart.yRot = (pWither.getHeadYRot(pHead) - pWither.yBodyRot) * ((float)Math.PI / 180F);
        pPart.xRot = pWither.getHeadXRot(pHead) * ((float)Math.PI / 180F);
    }

    public void setupHead(T entity, ModelPart head, float yBodyRotO, float yBodyRot, float yHeadRotO, float yHeadRot, float partialTick, boolean shouldSit) {
        float f = Mth.rotLerp(partialTick, yBodyRotO, yBodyRot);
        float f1 = Mth.rotLerp(partialTick, yHeadRotO, yHeadRot);
        float f2 = f1 - f;
        if (shouldSit && entity.getVehicle() instanceof LivingEntity livingentity) {
            f = Mth.rotLerp(partialTick, livingentity.yBodyRotO, livingentity.yBodyRot);
            f2 = f1 - f;
            float f3 = Mth.wrapDegrees(f2);
            if (f3 < -85) f3 = -85;

            if (f3 >= 85) f3 = 85;

            f = f1 - f3;
            if (f3 * f3 > 2500) f += f3 * 0.2F;

            f2 = f1 - f;
        }
        float f6 = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());
        if (isEntityUpsideDown(entity)) {
            f6 *= -1;
            f2 *= -1;
        }

        head.yRot = f2;
        head.xRot = f6;
    }
}