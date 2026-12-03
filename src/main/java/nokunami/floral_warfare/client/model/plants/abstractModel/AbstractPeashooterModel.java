package nokunami.floral_warfare.client.model.plants.abstractModel;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.api.client.ICustomHeadedModel;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.List;

import static net.minecraft.client.model.geom.PartPose.ZERO;
import static nokunami.floral_warfare.api.util.ModelPartUtils.deformCube;
import static nokunami.floral_warfare.client.model.FWModelUtils.setValue;
import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class AbstractPeashooterModel<T extends AbstractPeashooter> extends AbstractBaseLeafModel<T> implements HeadedModel, ICustomHeadedModel {
    public final ModelPart stem;
    public final ModelPart stemPart;
    public final ModelPart neckBase;
    public final ModelPart head;
    public final ModelPart headBlink;
	public final ModelPart backLeaf;
	public final ModelPart barrel;
	public final ModelPart barrelTrim;

	public AbstractPeashooterModel(ModelPart root) {
        super(root);
		stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        neckBase = stem.getChild("neckBase");
        head = neckBase.getChild("head");
        headBlink = head.getChild("headBlink");
		backLeaf = head.getChild("backLeaf");
		barrel = head.getChild("barrel");
		barrelTrim = barrel.getChild("barrelTrim");
	}

    public static MeshDefinition createMesh(FWModelType type) {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(type);
        PartDefinition partdefinition = meshdefinition.getRoot();
        boolean justFeatures = type.equals(FWModelType.JUST_FEATURES);

        PartDefinition stem = getPart(partdefinition).stemBase().addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

        stem.addOrReplaceChild("stemPart", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2), PartPose.offset(0, 2, 0));

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, deformCube(0.001)), PartPose.offset(0, -8, 0));
        PartDefinition head = neckBase.addOrReplaceChild("head", justFeatures ? CubeListBuilder.create() :
                CubeListBuilder.create().texOffs(0, 0).addBox(-3, -5, -4, 6, 6, 8), PartPose.offset(0, -1, 0));
        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 20).addBox(-3, -5, -4, 6, 6, 8), ZERO);
        head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), ZERO);

        PartDefinition barrel = head.addOrReplaceChild("barrel", justFeatures ? CubeListBuilder.create() :
                CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -3.5F));
        barrel.addOrReplaceChild("barrelTrim", justFeatures ? CubeListBuilder.create() :
                CubeListBuilder.create().texOffs(30, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2), PartPose.offset(0.5F, 0.5F, -1.5F));

        return meshdefinition;
    }

    public static MeshDefinition createMeshBaby(FWModelType type) {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMeshBaby(type);
        PartDefinition partdefinition = meshdefinition.getRoot();
        boolean justFeatures = type.equals(FWModelType.JUST_FEATURES);

        PartDefinition stem = getPart(partdefinition).stemBase().addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
        stem.addOrReplaceChild("stemPart", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -6, -0.5F, 1, 7, 1), ZERO);

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -1, -1.5F, 3, 2, 3), PartPose.offset(0, -5, 0));
        PartDefinition head = neckBase.addOrReplaceChild("head", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.offset(0, -1, 0));

        head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -4, -3, 5, 5, 6), ZERO);
        head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), ZERO);

        PartDefinition barrel = head.addOrReplaceChild("barrel", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -2.75F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create(), PartPose.offset(0.5F, 0.5F, -1.5F));

        return meshdefinition;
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
            if (invert) {
                head.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.75F;
                head.yRot -= (netHeadYaw * Mth.DEG_TO_RAD) * 0.75F;
                stem.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.25F;
                stem.yRot -= (netHeadYaw * Mth.DEG_TO_RAD) * 0.25F;
            } else {
//                head.yRot += (netHeadYaw * Mth.DEG_TO_RAD * 0.75F);
//                head.xRot += headPitch * (Mth.DEG_TO_RAD * 0.75F);
//                stem.yRot += (netHeadYaw * Mth.DEG_TO_RAD * 0.25F);
//                stem.xRot += headPitch * (Mth.DEG_TO_RAD * 0.25F);
                head.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.75F;
                head.yRot += (netHeadYaw * Mth.DEG_TO_RAD) * 0.75F;
                stem.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.25F;
                stem.yRot += (netHeadYaw * Mth.DEG_TO_RAD) * 0.25F;
            }


//            head.yRot = setValue(head.yRot, netHeadYaw * Mth.DEG_TO_RAD * 0.75F, invert);
////            head.xRot = setValue(head.xRot, headPitch * Mth.DEG_TO_RAD * 0.75F, false);
//            head.xRot += headPitch * (Mth.DEG_TO_RAD * 0.75F);
//            stem.yRot = setValue(stem.yRot, netHeadYaw * Mth.DEG_TO_RAD * 0.25F, invert);
////            stem.xRot = setValue(stem.xRot, headPitch * Mth.DEG_TO_RAD * 0.25F, false);
//            stem.xRot += headPitch * (Mth.DEG_TO_RAD * 0.25F);
        }
        if (entity.walkAnimation.speed() > 0.01) {
            if (invert) {
                stem.offsetRotation(new Vector3f(-(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f), 0, 0));
                head.offsetRotation(new Vector3f(-(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f), 0, 0));
            } else {
                stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
                head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            }
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks, i);
        animate(entity.leafAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks, i);
        animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
        animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.sleepStartAnim, AbstractPeashooterAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, AbstractPeashooterAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, AbstractPeashooterAnimation.sleepIdle, ageInTicks);
        animate(entity.actionAnim, AbstractPeashooterAnimation.shoot, ageInTicks, i);
    }

    @Override
    protected void walkAnim(T entity, FWModelProperties properties, boolean invert) {
        super.walkAnim(entity, properties, invert);

        float leafSwing = properties.leafSwing();
        float leafSwingAmount = properties.leafSwingAmount();

        float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
        float s2 = Mth.sin(leafSwing) * lfsm;

//        stem.zRot += s2 * -0.1F;
        stem.zRot = setValue(stem.zRot, s2 * -0.1F, invert);
    }

    @Override public @NotNull ModelPart getHead() { return head; }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

    @Override
    public void blink(T entity, float partialTick) {
        if (entity.isPlantSleeping()) blinkParts().forEach(part -> part.visible = true);
        else super.blink(entity, partialTick);
    }

    @Override
    public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
        super.copyTo(model);
        if (model instanceof AbstractPeashooterModel<?> peaModel) {
            stem.visible = peaModel.stem.visible;
            stemPart.visible = peaModel.stemPart.visible;
            neckBase.visible = peaModel.neckBase.visible;
            head.visible = peaModel.head.visible;
            headBlink.visible = peaModel.headBlink.visible;
            backLeaf.visible = peaModel.backLeaf.visible;
            barrel.visible = peaModel.barrel.visible;
            barrelTrim.visible = peaModel.barrelTrim.visible;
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

    public static class PeaPart {
        PartDefinition definition;

        public PeaPart(PartDefinition partDefinition) { definition = partDefinition; }
        public static PeaPart getPart(PartDefinition definition) { return new PeaPart(definition); }
        public PartDefinition bone() { return definition.getChild("bone"); }
        public PartDefinition stemBase() { return bone().getChild("stemBase"); }
        public PartDefinition stem() { return stemBase().getChild("stem"); }
        public PartDefinition stemPart() { return stem().getChild("stemPart"); }
        public PartDefinition neckBase() { return stem().getChild("neckBase"); }
        public PartDefinition head() { return neckBase().getChild("head"); }
        public PartDefinition backLeaf() { return head().getChild("backLeaf"); }
    }
}