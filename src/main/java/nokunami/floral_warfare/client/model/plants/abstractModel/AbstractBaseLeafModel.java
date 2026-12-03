package nokunami.floral_warfare.client.model.plants.abstractModel;

import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.joml.Vector3f;

import java.util.function.Function;

import static nokunami.floral_warfare.client.model.FWModelUtils.setValue;

public abstract class AbstractBaseLeafModel<T extends AbstractPlant> extends FWHierarchicalModel<T> implements HeadedModel {
    protected final ModelPart bone;
    protected final ModelPart stemBase;
    protected final ModelPart leaf1;
    protected final ModelPart leaf2;
    protected final ModelPart leaf3;
    protected final ModelPart leaf4;

    public AbstractBaseLeafModel(ModelPart root) { this(root, RenderType::entityCutoutNoCull); }
    public AbstractBaseLeafModel(ModelPart root, Function<ResourceLocation, RenderType> renderTypeFunction) {
        super(root, renderTypeFunction);
        bone = root.getChild("bone");
        stemBase = bone.getChild("stemBase");
        leaf1 = stemBase.getChild("leaf1");
        leaf2 = stemBase.getChild("leaf2");
        leaf3 = stemBase.getChild("leaf3");
        leaf4 = stemBase.getChild("leaf4");
    }

    public static MeshDefinition createMesh(FWModelType type) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        boolean defaultModel = type.equals(FWModelType.DEFAULT);

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);

        stemBase.addOrReplaceChild("leaf1", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5), PartPose.rotation(-0.2618F, 2.3562F, 0));

        return meshdefinition;
    }

    public static MeshDefinition createMeshBaby(FWModelType type) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        boolean defaultModel = type.equals(FWModelType.DEFAULT);

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(52, 20).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.ZERO);

        stemBase.addOrReplaceChild("leaf1", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", !defaultModel ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 2.3562F, 0));

        return meshdefinition;
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
    }

    @Override
    public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
        super.extraAnim(entity, properties, invert);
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
//        float fallZ = (float) (fall * Math.toRadians(30));
//        boolean flag = entity.getFallFlyingTicks() > 4;
//        float limit = 1.5F;
//        if (flag) {
//            limit = (float)entity.getDeltaMovement().lengthSqr();
//            limit /= 0.25F;
//            limit *= limit * limit;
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
//        float bRot1 = Mth.sin(bodyRot * swingW1) * 4 * bodyRotAmount * rot1 / limit;
//        float bRot2 = Mth.sin((bodyRot * swingW1) + Mth.PI) * 4 * bodyRotAmount * rot1 / limit;
//        float bRot3 = Mth.sin(bodyRot * swingW1) * 1.25F * bodyRotAmount * rot1 / limit;
//        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//
//        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
//            root().y -= limbSwingAmount * 2;
//            bRot1 = 0;
//            bRot2 = 0;
//            bRot3 = 0;
//        }
//        float walkRot = limbSwingAmount * 0.25F;
//        wRot1 += walkRot + fallX;
//        wRot2 += walkRot + fallX;
//        leaf1.offsetRotation(new Vector3f(wRot1 + bRot1, cosRot1, wRot2 + bRot2));
//        leaf2.offsetRotation(new Vector3f(wRot2 + bRot2, cosRot1, wRot2 + bRot2));
//        leaf3.offsetRotation(new Vector3f(wRot2 + bRot2, cosRot2, wRot3 + bRot3));
//        leaf4.offsetRotation(new Vector3f(wRot1 + bRot1, cosRot2, wRot3 + bRot3));
        walkAnim(entity, properties, invert);
        baseLeafFallAnimation(entity, properties, invert);
    }

    protected void walkAnim(T entity, FWModelProperties properties, boolean invert) {
//        float partialTick = properties.partialTick();
//        float ageInTicks = properties.ageInTicks();
//        float limbSwing = properties.limbSwing();
//        float limbSwingAmount = properties.limbSwingAmount();
        float leafSwing = properties.leafSwing();
        float leafSwingAmount = properties.leafSwingAmount();
//        float bodyRot = properties.bodyRotation();
//        float bodyRotAmount = properties.bodyRotationAmount();
//        float fall = properties.fall();

//        float fallX = (float) (fall * Math.toRadians(30));

        float lfsm = Math.min(0.5F, 3 * leafSwingAmount);

        float s1 = Mth.cos(leafSwing) * lfsm;
//        float s11 = Math.min(0, s1);
        float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
//        float s11p = Math.min(0, s1p);

        float s2 = Mth.sin(leafSwing) * lfsm;
//        float s21 = Math.min(0, s2);
        float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
//        float s21p = Math.min(0, s2p);

        stemBase.y += -lfsm * 2;
//        stemBase.zRot += s2 * 0.15F;
        stemBase.zRot = setValue(stemBase.zRot, s2 * 0.15F, invert);
        leaf1.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
        leaf2.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
        leaf3.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
        leaf4.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
    }

    protected void baseLeafFallAnimation(T entity, FWModelProperties properties, boolean invert) {
        FWModelUtils.baseLeafPhysicsAnim(leaf1, entity, properties);
        FWModelUtils.baseLeafPhysicsAnim(leaf2, entity, properties);
        FWModelUtils.baseLeafPhysicsAnim(leaf3, entity, properties);
        FWModelUtils.baseLeafPhysicsAnim(leaf4, entity, properties);
    }

    @Override
    public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
        super.copyTo(model);
        if (model instanceof AbstractBaseLeafModel<?> leafModel) {
            bone.visible = leafModel.bone.visible;
            stemBase.visible = leafModel.stemBase.visible;
            leaf1.visible = leafModel.leaf1.visible;
            leaf2.visible = leafModel.leaf2.visible;
            leaf3.visible = leafModel.leaf3.visible;
            leaf4.visible = leafModel.leaf4.visible;
        }
    }
}