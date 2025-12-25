package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.SunflowerAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerModel<T extends Sunflower> extends AbstractBaseLeafModel<T> {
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
        petalsTop.addOrReplaceChild("petalsTopRight", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-4, -3, -0.5F, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(-1.5F, 0, 0.25F, 0, 0, -0.3927F));
        petalsTop.addOrReplaceChild("petalsTopMid", CubeListBuilder.create()
                .texOffs(10, 12).addBox(-2, -3, -0.5F, 4, 4, 1, noDeform),
                PartPose.ZERO);
        petalsTop.addOrReplaceChild("petalsTopLeft", CubeListBuilder.create()
                .texOffs(20, 12).addBox(0, -3, -0.5F, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(1.5F, 0, 0.25F, 0, 0, 0.3927F));

        PartDefinition petalsLeft = petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create(), PartPose.offset(-5, 0, -1));
        petalsLeft.addOrReplaceChild("petalsLeftTop", CubeListBuilder.create()
                .texOffs(0, 17).addBox(0, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, -0.0436F, -1.4399F));
        petalsLeft.addOrReplaceChild("petalsLeftBottom", CubeListBuilder.create()
                .texOffs(10, 17).addBox(-4, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0.0436F, -1.7017F));

        PartDefinition petalsRight = petals.addOrReplaceChild("petalsRight", CubeListBuilder.create(), PartPose.offset(5, 0, -1));
        petalsRight.addOrReplaceChild("petalsRightTop", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-4, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0.0436F, 1.4399F));
        petalsRight.addOrReplaceChild("petalsRightBottom", CubeListBuilder.create()
                .texOffs(10, 22).addBox(0, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, -0.0436F, 1.7017F));

        PartDefinition petalsBottom = petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create(), PartPose.offset(0, 4, -1));
        petalsBottom.addOrReplaceChild("petalsBottomRight", CubeListBuilder.create()
                .texOffs(0, 27).addBox(0, -3, -1, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(-1.5F, 0, 0.75F, 0, 0, -2.7925F));
        petalsBottom.addOrReplaceChild("petalsBottomMid", CubeListBuilder.create()
                .texOffs(10, 27).addBox(-2, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0, -3.1416F));
        petalsBottom.addOrReplaceChild("petalsBottomLeft", CubeListBuilder.create()
                .texOffs(20, 27).addBox(-4, -3, -1, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(1.5F, 0, 0.75F, 0, 0, 2.7925F));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createGlowLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createNoCubeMesh();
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
        petalsTop.addOrReplaceChild("petalsTopRight", CubeListBuilder.create()
                        .texOffs(0, 12).addBox(-4, -3, -0.5F, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(-1.5F, 0, 0.25F, 0, 0, -0.3927F));
        petalsTop.addOrReplaceChild("petalsTopMid", CubeListBuilder.create()
                        .texOffs(10, 12).addBox(-2, -3, -0.5F, 4, 4, 1, noDeform),
                PartPose.ZERO);
        petalsTop.addOrReplaceChild("petalsTopLeft", CubeListBuilder.create()
                        .texOffs(20, 12).addBox(0, -3, -0.5F, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(1.5F, 0, 0.25F, 0, 0, 0.3927F));

        PartDefinition petalsLeft = petals.addOrReplaceChild("petalsLeft", CubeListBuilder.create(), PartPose.offset(-5, 0, -1));
        petalsLeft.addOrReplaceChild("petalsLeftTop", CubeListBuilder.create()
                        .texOffs(0, 17).addBox(0, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, -0.0436F, -1.4399F));
        petalsLeft.addOrReplaceChild("petalsLeftBottom", CubeListBuilder.create()
                        .texOffs(10, 17).addBox(-4, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0.0436F, -1.7017F));

        PartDefinition petalsRight = petals.addOrReplaceChild("petalsRight", CubeListBuilder.create(), PartPose.offset(5, 0, -1));
        petalsRight.addOrReplaceChild("petalsRightTop", CubeListBuilder.create()
                        .texOffs(0, 22).addBox(-4, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0.0436F, 1.4399F));
        petalsRight.addOrReplaceChild("petalsRightBottom", CubeListBuilder.create()
                        .texOffs(10, 22).addBox(0, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, -0.0436F, 1.7017F));

        PartDefinition petalsBottom = petals.addOrReplaceChild("petalsBottom", CubeListBuilder.create(), PartPose.offset(0, 4, -1));
        petalsBottom.addOrReplaceChild("petalsBottomRight", CubeListBuilder.create()
                        .texOffs(0, 27).addBox(0, -3, -1, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(-1.5F, 0, 0.75F, 0, 0, -2.7925F));
        petalsBottom.addOrReplaceChild("petalsBottomMid", CubeListBuilder.create()
                        .texOffs(10, 27).addBox(-2, -3, -1, 4, 4, 1, noDeform),
                PartPose.offsetAndRotation(0, 0, 0.5F, 0, 0, -3.1416F));
        petalsBottom.addOrReplaceChild("petalsBottomLeft", CubeListBuilder.create()
                        .texOffs(20, 27).addBox(-4, -3, -1, 4, 3, 1, noDeform),
                PartPose.offsetAndRotation(1.5F, 0, 0.75F, 0, 0, 2.7925F));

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
        float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;

        if (entity.isPlantAlive() && !entity.isPlantSleeping() || !(entity.getSunDelay() < entity.getSunAnim())) {
            float pitch = headPitch * ((float) Math.PI / 180F);
            head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            if (headPitch < 0)
                head.xRot = (float) (pitch - (pitch * 0.1));
            stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            if (headPitch > 0)
                stem.xRot = (float) (pitch - (pitch * 0.1));
        }
        animate(entity.idleAnim, SunflowerAnimation.idle, ageInTicks, speed);
        animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks, speed);
        animate(entity.sleepingStopAnim, SunflowerAnimation.sleepStop, ageInTicks, speed);
        animate(entity.sleepingStartAnim, SunflowerAnimation.sleepStart, ageInTicks, speed);
        animate(entity.sleepingIdleAnim, SunflowerAnimation.sleepIdle, ageInTicks);
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
        animate(entity.dyingAnim, SunflowerAnimation.deadOrDown, ageInTicks);
        if (!entity.getMood(IS_DEPRESSED)) animate(entity.actionAnim1, SunflowerAnimation.produceSun, ageInTicks, speed);
	}

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.defaultPos(stem, 0, -2, 0);
        FWModelUtils.defaultPos(stemPart, -0.0873, 0, 0);
        FWModelUtils.setDefaults(head, 0, -9, 0, -0.0873, 0, 0);
        FWModelUtils.setDefaults(petals);
        FWModelUtils.defaultPos(petalsTop, 0, -4, -1);
        FWModelUtils.setDefaults(petalsTopRight, -1.5, 0, 0.25, 0, 0, -0.3927);
        FWModelUtils.setDefaults(petalsTopMid);
        FWModelUtils.setDefaults(petalsTopLeft, 1.5, 0, 0.25, 0, 0, 0.3927);
        FWModelUtils.defaultPos(petalsLeft, -5, 0, -1);
        FWModelUtils.setDefaults(petalsLeftTop, 0, 0, 0.5, 0, -0.0436, -1.4399);
        FWModelUtils.setDefaults(petalsLeftBottom, 0, 0, 0.5, 0, 0.0436, -1.7017);
        FWModelUtils.defaultPos(petalsRight, 5, 0, -1);
        FWModelUtils.setDefaults(petalsRightTop, 0, 0, 0.5, 0, 0.0436, 1.4399);
        FWModelUtils.setDefaults(petalsRightBottom, 0, 0, 0.5, 0, -0.0436, 1.7017);
        FWModelUtils.defaultPos(petalsBottom, 0, 4, -1);
        FWModelUtils.setDefaults(petalsBottomRight, -1.5, 0, 0.75, 0, 0, -2.7925);
        FWModelUtils.setDefaults(petalsBottomMid, 0, 0, 0.5, 0, 0, -3.1416);
        FWModelUtils.setDefaults(petalsBottomLeft, 1.5, 0, 0.75, 0, 0, 2.7925);
    }
}