package nokunami.floral_warfare.client.model.plants.basic;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.api.client.ICustomHeadedModel;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.SunflowerAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerModel<T extends Sunflower> extends AbstractBaseLeafModel<T> implements ICustomHeadedModel {
    protected final ModelPart stem;
    protected final ModelPart stemPart;
    protected final ModelPart neckBase;
    protected final ModelPart head;
    protected final ModelPart headBlink;
    protected final ModelPart headAlt;
    protected final ModelPart petals;
    protected final ModelPart petalsTop;
    protected final ModelPart petalsLeft;
    protected final ModelPart petalsRight;
    protected final ModelPart petalsBottom;

	public SunflowerModel(ModelPart root) {
        super(root);
        stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        neckBase = stem.getChild("neckBase");
        head = neckBase.getChild("head");
        headBlink = head.getChild("headBlink");
        headAlt = head.getChild("headAlt");
        petals = head.getChild("petals");
        petalsTop = petals.getChild("petalsTop");
        petalsLeft = petals.getChild("petalsLeft");
        petalsRight = petals.getChild("petalsRight");
        petalsBottom = petals.getChild("petalsBottom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.0873F, 0, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 34).addBox(-1, -9, -1, 2, 10, 2), PartPose.offset(0, 0, 0));

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(44, 34).addBox(-1.5F, -3, -1.5F, 3, 3, 3), PartPose.offset(0, -7, 0));

        PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -5.5F, -2, 11, 9, 2), PartPose.offset(0, -1.5F, -1.25F));
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 27).addBox(-5.5F, -5.5F, -2, 11, 9, 2), PartPose.ZERO);
        head.addOrReplaceChild("headAlt", CubeListBuilder.create().texOffs(0, 38).addBox(-5.5F, -5.5F, -2, 11, 9, 2), PartPose.ZERO);

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 0));

        petals.addOrReplaceChild("petalsTop", CubeListBuilder.create().texOffs(0, 11).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(0, -5, -1, 0.3491F, 0, 0));
        petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create().texOffs(0, 15).addBox(-6, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(5.5F, 0, -1, 0.3491F, 0, 1.5708F));
        petals.addOrReplaceChild("petalsRight", CubeListBuilder.create().texOffs(0, 19).addBox(-5, -3, 0, 11, 4, 0), PartPose.offsetAndRotation(-5.5F, 0, -1, 0.3491F, 0, -1.5708F));
        petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create().texOffs(0, 23).addBox(-6.5F, -3, 0, 13, 4, 0), PartPose.offsetAndRotation(0, 4, -1, 0.3491F, 0, -3.1416F));

        return LayerDefinition.create(meshdefinition, 64, 64);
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
        if (entity.canPerformActions()) {
//            if (!(entity.getActTick() < entity.getStartAnimDelay())) {
//            }
            float pitch = headPitch * Mth.DEG_TO_RAD;
            neckBase.yRot = netHeadYaw * Mth.DEG_TO_RAD;
            if (headPitch < 0)
                neckBase.xRot = (float) (pitch - (pitch * 0.1));
            if (entity.walkAnimation.speed() > 0.01) {
                neckBase.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            }
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        super.keyFramedAnim(entity, ageInTicks);
        float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;
        float i = (float) (entity.getActionSpeed() * speed);
        boolean isProducing = entity.isProducingSun();
        animate(entity.spawnAnim, SunflowerAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, isProducing ? SunflowerAnimation.idle : SunflowerAnimation.idleAlt, ageInTicks, i);
        if (isProducing) animate(entity.idleAnim, SunflowerAnimation.idlePetals, ageInTicks, i);
        animate(entity.leafAnim, BaseLeafAnimation.leafIdle, ageInTicks, i);
        animate(entity.dyingAnim, SunflowerAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, SunflowerAnimation.revive, ageInTicks);
        if (!entity.getMood(IS_DEPRESSED)) animate(entity.actionAnim, SunflowerAnimation.produceSun, ageInTicks, i);
        animate(entity.sleepStartAnim, SunflowerAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, SunflowerAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, SunflowerAnimation.sleepIdle, ageInTicks);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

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

//        idleAnim(entity, properties);
        walkAnim(entity, properties, false);
    }

    void idleAnim(T entity, FWModelProperties properties) {
        float partialTick = properties.partialTick();

        float v = 1 - entity.getIdleTick(partialTick);

        float idle = entity.getIdleAgeTick(partialTick) * 0.1F;
        float iLimit = 0.95F;
        float iLimit2 = -iLimit;

        float c1 = Mth.cos(idle) * v;
        float c11p = iLimit + Math.min(iLimit2, c1);
        float c11n = iLimit2 + Math.max(iLimit, c1);
        float c11 = c11p + c11n;
        float c1pi = Mth.cos(idle + (float) Math.PI) * v;
        float c11pip = iLimit + Math.min(iLimit2, c1pi);
        float c11pin = iLimit2 + Math.max(iLimit, c1pi);
        float c11pi = c11pip + c11pin;
        float c12 = Mth.cos(idle) * (v / 2);
        float c121p = iLimit + Math.min(iLimit2, c12);
        float c121n = iLimit2 + Math.max(iLimit, c12);
        float c121 = c121p + c121n;
        float c12pi = Mth.cos(idle + (float) Math.PI) * (v / 4);
        float c122p = iLimit + Math.min(iLimit2, c12);
        float c122n = iLimit2 + Math.max(iLimit, c12);
        float c122 = c122p + c122n;

        float c2 = Mth.sin(idle) * v;
        float c21p = iLimit + Math.min(iLimit2, c1);
        float c21n = iLimit2 + Math.max(iLimit, c1);
        float c21 = c21p + c21n;
        float c2p = Mth.sin(idle + (float) Math.PI) * v;
        float c21pi = iLimit + Math.min(iLimit2, c2p);

        float eased = (c11pi * 0.3F) + c12;

        float blink = entity.getBlinkInterval(partialTick) * 0.1F;
        float bLimit = 0.95F;
        float bLimit2 = -bLimit;

        float b1 = Mth.cos(blink) * (-v / 2);
        float b1pi = Mth.cos(blink + (float) Math.PI) * -v;
        float b11pip = bLimit + Math.min(bLimit2, b1pi);
        float b11pin = bLimit2 + Math.max(bLimit, b1pi);
        float b11pi = b11pip + b11pin;

        float eased1 = (b11pi * 0.3F) + b1;

//        stem.zRot += eased + eased1;
//        neckBase.zRot += (eased + eased1) * -0.375F;
//        head.zRot += (eased + eased1) * -0.375F;
        stem.zRot += eased;
        neckBase.zRot += (eased) * -0.375F;
        head.zRot += (eased) * -0.375F;

//        neckBase.zRot += 0.1F * (c1 + c11p - c11pi);
//        neckBase.y += (c11p + c11pi) * 3;

//        stem.zRot += 0.25F * c1pi;

//        stem.zRot += 0.25F * (c1pi + c12p);
    }

    public void walkAnim(T entity, FWModelProperties properties, boolean invert) {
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
        leafSwing *= 0.8F;

        float s1 = Mth.cos(leafSwing) * lfsm;
        float s11 = Math.min(0, s1);
        float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
        float s11p = Math.min(0, s1p);

        float s2 = Mth.sin(leafSwing) * lfsm;
        float s21 = Math.min(0, s2);
        float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
        float s21p = Math.min(0, s2p);

        float l1 = (s11 * 2) + (s11p * -0.5F);
        float r1 = (s11p * 2) + (s11 * -0.5F);

        float brsm = Math.min(0.5F, 3 * bodyRotAmount);

        float b1 = Mth.cos(bodyRot) * brsm;
        float b11 = Math.min(0, b1);
        float b1p = Mth.cos(bodyRot + Mth.PI) * brsm;
        float b11p = Math.min(0, b1p);

        float b2 = Mth.sin(bodyRot) * brsm;
        float b21 = Math.min(0, b2);
        float b2p = Mth.sin(bodyRot + Mth.PI) * brsm;
        float b21p = Math.min(0, b2p);

        stemBase.y += ((s21 + s21p) * 2) + -lfsm * 2;
        stemBase.zRot -= s2 / 2;
        stem.zRot += s2 / 2;

        leaf1.offsetRotation(new Vector3f(-l1 + fallX, s11 / 2, s11 * 2));
        leaf2.offsetRotation(new Vector3f(-r1 + fallX, -s11p / 2, -s11p * 2));
        leaf3.offsetRotation(new Vector3f(-l1 + fallX, -s11p / 2, s11 * 2));
        leaf4.offsetRotation(new Vector3f(-r1 + fallX, s11p / 2, -s11p * 2));
        if (!entity.getMood(IS_SAD)) {

//        leaf1.offsetRotation(new Vector3f(b1, b2p / 2, b1p));
//        leaf2.offsetRotation(new Vector3f(b1p, b2p / 2, b1p));
//        leaf3.offsetRotation(new Vector3f(b1, b2p / 2, b1p));
//        leaf4.offsetRotation(new Vector3f(b1p, b2p / 2, b1p));
        }
    }

    @Override
    public void translateToHead(PoseStack poseStack) {
        poseStack.translate(0, 1.5, 0);
        root().translateAndRotate(poseStack);
        stemBase.translateAndRotate(poseStack);
        stem.translateAndRotate(poseStack);
        neckBase.translateAndRotate(poseStack);
        head.translateAndRotate(poseStack);
    }

    @Override public @Nullable List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

    @Override
    public void blink(T entity, float partialTick) {
        if (!entity.isPlantSleeping()) {
//            super.blink(entity, partialTick);
            blinkParts().forEach(p -> p.visible = entity.isBlinking() || !entity.isPlantAlive() || entity.getActionState().is(ActionState.PRE_ACTION) );
            headAlt.visible = entity.getActTick() <= entity.getPostAnimDelay() && entity.isAct() || entity.hasPlantPose(PlantPose.SPAWN);
//            headAlt.visible = entity.isAct() || entity.hasPlantPose(PlantPose.SPAWN);
        } else {
            headBlink.visible = true;
            headAlt.visible = false;
        }
    }

    @Override
    public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
        super.copyTo(model);
        if (model instanceof SunflowerModel<?> sunflowerModel) {
            stem.visible = sunflowerModel.stem.visible;
            stemPart.visible = sunflowerModel.stemPart.visible;
            neckBase.visible = sunflowerModel.neckBase.visible;
            head.visible = sunflowerModel.head.visible;
            headBlink.visible = sunflowerModel.headBlink.visible;
            headAlt.visible = sunflowerModel.headAlt.visible;
            petals.visible = sunflowerModel.petals.visible;
            petalsTop.visible = sunflowerModel.petalsTop.visible;
            petalsLeft.visible = sunflowerModel.petalsLeft.visible;
            petalsRight.visible = sunflowerModel.petalsRight.visible;
            petalsBottom.visible = sunflowerModel.petalsBottom.visible;
        }
    }
}