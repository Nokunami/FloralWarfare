package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.SunflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerModel<T extends Sunflower> extends AbstractBaseLeafModel<T> implements HeadedModel {
	private final ModelPart stem;
	private final ModelPart stemPart;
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

	public SunflowerModel(ModelPart root) {
        super(root);
		stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
		head = stem.getChild("head");
		petals = head.getChild("petals");
		petalsTop = petals.getChild("petalsTop");
		petalsTopRight = petalsTop.getChild("petalsTopRight");
		petalsTopMid = petalsTop.getChild("petalsTopMid");
		petalsTopLeft = petalsTop.getChild("petalsTopLeft");
		petalsLeft = petals.getChild("petalsLeft");
		petalsLeftTop = petalsLeft.getChild("petalsLeftTop");
		petalsLeftBottom = petalsLeft.getChild("petalsLeftBottom");
		petalsRight = petals.getChild("petalsRight");
		petalsRightTop = petalsRight.getChild("petalsRightTop");
		petalsRightBottom = petalsRight.getChild("petalsRightBottom");
		petalsBottom = petals.getChild("petalsBottom");
		petalsBottomRight = petalsBottom.getChild("petalsBottomRight");
		petalsBottomMid = petalsBottom.getChild("petalsBottomMid");
		petalsBottomLeft = petalsBottom.getChild("petalsBottomLeft");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

        stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-1, -9, -1, 2, 10, 2, noDeform),
                PartPose.rotation(-0.0873F, 0, 0));
        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5, -4, -2, 10, 8, 2, noDeform), 
                PartPose.offsetAndRotation(0, -9, 0, -0.0873F, 0, 0));

        PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition petalsTop = petals.addOrReplaceChild("petalsTop", CubeListBuilder.create(), PartPose.offset(0, -4, -1));
        petalsTop.addOrReplaceChild("petalsTopLeft", CubeListBuilder.create().texOffs(20, 10).addBox(-2, -2.5F, -0.5F, 4, 4, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(3.75F, 0, 0, 0, 0, 0.4363F));
        petalsTop.addOrReplaceChild("petalsTopMid", CubeListBuilder.create().texOffs(10, 10).addBox(-2, -3.25F, -0.5F, 4, 4, 1, noDeform), PartPose.offset(0, 0, 0));
        petalsTop.addOrReplaceChild("petalsTopRight", CubeListBuilder.create().texOffs(0, 10).mirror().addBox(-2, -2.5F, -0.5F, 4, 4, 1, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-3.75F, 0, 0, 0, 0, -0.4363F));

        PartDefinition petalsLeft = petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create(), PartPose.offsetAndRotation(5, 0, -1, 0, 0, 1.5708F));
        petalsLeft.addOrReplaceChild("petalsLeftTop", CubeListBuilder.create().texOffs(0, 15).addBox(-2, -2.75F, -0.5F, 4, 4, 1, noDeform), PartPose.offsetAndRotation(-2, 0, 0, 0, 0, -0.1745F));
        petalsLeft.addOrReplaceChild("petalsLeftBottom", CubeListBuilder.create().texOffs(10, 15).mirror().addBox(-2, -2.75F, -0.5F, 4, 4, 1, noDeform).mirror(false), PartPose.offsetAndRotation(2, 0, 0, 0, 0, 0.1745F));

        PartDefinition petalsRight = petals.addOrReplaceChild("petalsRight", CubeListBuilder.create(), PartPose.offsetAndRotation(-5, 0, -1, 0, 0, -1.5708F));
        petalsRight.addOrReplaceChild("petalsRightTop", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-2, -2.75F, -0.5F, 4, 4, 1, noDeform).mirror(false), PartPose.offsetAndRotation(2, 0, 0, 0, 0, 0.1745F));
        petalsRight.addOrReplaceChild("petalsRightBottom", CubeListBuilder.create().texOffs(10, 20).addBox(-2, -2.75F, -0.5F, 4, 4, 1, noDeform), PartPose.offsetAndRotation(-2, 0, 0, 0, 0, -0.1745F));

        PartDefinition petalsBottom = petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 4, -1, 0, 0, -3.1416F));
        petalsBottom.addOrReplaceChild("petalsBottomLeft", CubeListBuilder.create().texOffs(20, 25).addBox(-2, -2.5F, -0.5F, 4, 4, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(3.75F, 0, 0, 0, 0, 0.4363F));
        petalsBottom.addOrReplaceChild("petalsBottomMid", CubeListBuilder.create().texOffs(10, 25).addBox(-2, -3.25F, -1, 4, 4, 1, noDeform), PartPose.offset(0, 0, 0.5F));
        petalsBottom.addOrReplaceChild("petalsBottomRight", CubeListBuilder.create().texOffs(0, 25).mirror().addBox(-2, -2.5F, -0.5F, 4, 4, 1, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-3.75F, 0, 0, 0, 0, -0.4363F));

        return LayerDefinition.create(meshdefinition, 64, 64);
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
        float speed = entity.isMood(IS_DEPRESSED) ? 0.6F : entity.isMood(IS_SAD) ? 0.8F : 1;

        if (entity.canPerformActions() || !(entity.getActTick() < entity.getAnimDelay())) {
            float pitch = headPitch * ((float) Math.PI / 180F);
            head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            if (headPitch < 0)
                head.xRot = (float) (pitch - (pitch * 0.1));
            stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            if (headPitch > 0)
                stem.xRot = (float) (pitch - (pitch * 0.1));
        }
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
        animate(entity.spawnAnim, SunflowerAnimation.spawn, ageInTicks, speed);
        animate(entity.idleAnim, SunflowerAnimation.idle, ageInTicks, speed);
        animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks, speed);
        animate(entity.dyingAnim, SunflowerAnimation.deadOrDown, ageInTicks);
        if (!entity.isMood(IS_DEPRESSED)) animate(entity.actionAnim1, SunflowerAnimation.produceSun, ageInTicks, speed);
        animate(entity.sleepStartAnim, SunflowerAnimation.sleepStart, ageInTicks, speed);
        animate(entity.sleepStopAnim, SunflowerAnimation.sleepStop, ageInTicks, speed);
        animate(entity.sleepIdleAnim, SunflowerAnimation.sleepIdle, ageInTicks);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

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

        List<ModelPart> stemHead = List.of(stem, head);
        List<ModelPart> petals = List.of(petalsTop, petalsLeft, petalsRight, petalsBottom);
//        stemHead.forEach(p -> headStemSleepAnim(p, entity));
        headStemSleepAnim(stem, entity, properties);
        headStemSleepAnim(head, entity, properties);
//        petals.forEach(p -> petalsSleepAnim(p, entity));
        petalsSleepAnim(petalsTop, entity, properties);
        petalsSleepAnim(petalsLeft, entity, properties);
        petalsSleepAnim(petalsRight, entity, properties);
        petalsSleepAnim(petalsBottom, entity, properties);
    }

    private void headStemSleepAnim(ModelPart modelPart, T entity, FWModelProperties properties) {
        if (entity.isPlantSleeping() && entity.sleepDelay <= 0) {
//            float a = (Math.max(1, Mth.catmullrom(entity.blinkInterval, 3, 7, 13, 17)) / 20) - 0.5F;
            float a = entity.blinkInterval < 11 ? entity.blinkInterval : entity.blinkInterval - 10;
            float b = Math.max(1, a) / 10;
            float i = entity.blink ? 1 : -1;
            float e = modelPart.getInitialPose().xRot;
            setPart(modelPart, 1, 0.01).posRot();
//            modelPart.xRot += Mth.rotLerp(0.1F, e, (float) (e + (Math.toRadians(5) * (i * b))));
            modelPart.xRot += (float) Math.toRadians(0.1666) * (i * b);
        }
        modelPart.resetPose();
    }

    private void petalsSleepAnim(ModelPart modelPart, T entity, FWModelProperties properties) {
        if (entity.isPlantSleeping() && entity.sleepDelay <= 0) {
            float a = (Math.max(1, Mth.catmullrom(entity.blinkInterval, 3, 7, 13, 17)) / 20);
            float i = entity.blink ? 1 : -1;
            float e = modelPart.getInitialPose().xRot;
            setPart(modelPart, 1, 0.5).posRot();
            modelPart.xRot += Mth.rotLerp(0.1F, e, (float) (e + (Math.toRadians(2) * (i * a))));
        }
    }
}