package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.cosValues;
import static nokunami.floral_warfare.client.model.FWModelUtils.sinValues;
import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public abstract class AbstractBaseLeafModel<T extends BasePlant> extends FWHierarchicalModel<T> implements HeadedModel {
    public final ModelPart bone;
    public final ModelPart stemBase;
    public final ModelPart leaf1;
    public final ModelPart leaf2;
    public final ModelPart leaf3;
    public final ModelPart leaf4;

    public AbstractBaseLeafModel(ModelPart root) {
        bone = root.getChild("bone");
        stemBase = bone.getChild("stemBase");
        leaf1 = stemBase.getChild("leaf1");
        leaf2 = stemBase.getChild("leaf2");
        leaf3 = stemBase.getChild("leaf3");
        leaf4 = stemBase.getChild("leaf4");
    }

    public static MeshDefinition createMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create()
                .texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.ZERO);

        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 2.3562F, 0));

        return meshdefinition;
    }

    public static void baseLeaf(PartDefinition part, int leafCount, int texXOffset, int texYOffset, double xCube, double yCube, double zCube, double xOffset, double yOffset, double zOffset, double scale, double posXOffset, double posYOffset, double posZOffset, double rotXOffset, double rotYOffset, double rotZOffset) {
        for (int i = 0; i < leafCount; i++) {
            part.addOrReplaceChild("leaf" + i, CubeListBuilder.create().texOffs(texXOffset, texYOffset)
                    .addBox((float) xCube, (float) yCube, (float) zCube, (float) xOffset, (float) yOffset, (float) zOffset, new CubeDeformation((float) scale)), PartPose.offsetAndRotation((float) posXOffset, (float) posYOffset, (float) posZOffset, (float) rotXOffset, (float) rotYOffset, (float) rotZOffset));
        }
    }

    public static MeshDefinition createMesh(ModelType type) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        if (type.equals(ModelType.DEFAULT)) {
            PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.ZERO);

            stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -0.7854F, 0));
            stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 0.7854F, 0));
            stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, -2.3562F, 0));
            stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1, -6.5F, 5, 2, 5, noDeform), PartPose.rotation(-0.2618F, 2.3562F, 0));
        } else {
            PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

            stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.rotation(-0.1745F, -0.7854F, 0));
            stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.rotation(-0.1745F, 0.829F, 0));
            stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.rotation(-0.1745F, -2.3562F, 0));
            stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.rotation(-0.1745F, 2.3562F, 0));
        }

        return meshdefinition;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override public @NotNull ModelPart root() { return bone; }

    @Override public abstract @NotNull ModelPart getHead();

    @Override
    public void extraAnim(T entity, FWModelProperties properties) {
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

        float fallX = (float) (fall * Math.toRadians(30));
        float fallZ = (float) (fall * Math.toRadians(30));
        boolean flag = entity.getFallFlyingTicks() > 4;
        float limit = 1.5F;
        if (flag) {
            limit = (float)entity.getDeltaMovement().lengthSqr();
            limit /= 0.25F;
            limit *= limit * limit;
        }

        float rot1 = 0.25F;
        float rot2 = 0.25F;
        float swingM1 = 1F;
        float swingW1 = 1F;
        float[] sinRotLimb = sinValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
        float[] sinRotLimb1 = sinValues(-limbSwing, 1, -limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
        float[] sinRotBody = sinValues(bodyRot, 1, bodyRot, 1, 2, bodyRotAmount, 0.25F, limit);
        float[] cosRot = cosValues(limbSwing, 1, limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
        float[] cosRotBody = cosValues(bodyRot, 1, -bodyRot, 1, 2, bodyRotAmount, 0.25F, limit);
        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
        float wRot1 = Mth.sin(limbSwing * swingW1) * 4 * limbSwingAmount * rot1 / limit;
        float wRot2 = Mth.sin((limbSwing * swingW1) + Mth.PI) * 4 * limbSwingAmount * rot1 / limit;
        float wRot3 = Mth.sin(limbSwing * swingW1) * 1.25F * limbSwingAmount * rot1 / limit;
        float bRot1 = Mth.sin(bodyRot * swingW1) * 4 * bodyRotAmount * rot1 / limit;
        float bRot2 = Mth.sin((bodyRot * swingW1) + Mth.PI) * 4 * bodyRotAmount * rot1 / limit;
        float bRot3 = Mth.sin(bodyRot * swingW1) * 1.25F * bodyRotAmount * rot1 / limit;
        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;

        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
            root().y -= limbSwingAmount * 2;
            bRot1 = 0;
            bRot2 = 0;
            bRot3 = 0;
        }
        float walkRot = limbSwingAmount * 0.25F;
        wRot1 += walkRot + fallX;
        wRot2 += walkRot + fallX;
        leaf1.offsetRotation(new Vector3f(wRot1 + bRot1, cosRot1, wRot2 + bRot2));
        leaf2.offsetRotation(new Vector3f(wRot2 + bRot2, cosRot1, wRot2 + bRot2));
        leaf3.offsetRotation(new Vector3f(wRot2 + bRot2, cosRot2, wRot3 + bRot3));
        leaf4.offsetRotation(new Vector3f(wRot1 + bRot1, cosRot2, wRot3 + bRot3));
    }

    public enum ModelType {
        DEFAULT, LEAFLESS, JUST_FEATURES
    }
}
