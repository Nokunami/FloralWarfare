package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.*;
import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public abstract class AbstractBaseLeafModel<T extends BasePlant> extends FWHierarchicalModel<T> {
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

    public static MeshDefinition createNoCubeMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.rotation(-0.1745F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.rotation(-0.1745F, 0.829F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.rotation(-0.1745F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.rotation(-0.1745F, 2.3562F, 0));

        return meshdefinition;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.sit, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSit, BaseLeafAnimation.plantUnsit, ageInTicks);
    }

    public void resetPosRot() {
        setBone(bone);
        setBase(stemBase);
        setPart(leaf1).rot(-0.2618, -0.7854, 0);
        setPart(leaf1).rot(-0.2618, -0.7854, 0);
        setPart(leaf2).rot(-0.2618, 0.7854, 0);
        setPart(leaf3).rot(-0.2618, -2.3562, 0);
        setPart(leaf4).rot(-0.2618, 2.3562, 0);
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public @NotNull ModelPart root() { return bone; }

    @Override
    public ModelPart modelRoot() { return bone; }

    @Override
    public void extraAnim(T entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, float fall, float partialTicks, float ageInTicks) {
        float fallX = (float) (fall * Math.toRadians(30));
        float fallZ = (float) (fall * Math.toRadians(30));
        ModelPart stemBase = modelRoot().getChild("stemBase");
        ModelPart leaf1 = stemBase.getChild("leaf1");
        ModelPart leaf2 = stemBase.getChild("leaf2");
        ModelPart leaf3 = stemBase.getChild("leaf3");
        ModelPart leaf4 = stemBase.getChild("leaf4");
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
        leaf1.offsetRotation(new Vector3f(wRot1 + walkRot + fallX + bRot1, cosRot1, wRot2 + bRot2));
        leaf2.offsetRotation(new Vector3f(wRot2 + walkRot + fallX + bRot2, cosRot1, wRot2 + bRot2));
        leaf3.offsetRotation(new Vector3f(wRot2 + walkRot + fallX + bRot2, cosRot2, wRot3 + bRot3));
        leaf4.offsetRotation(new Vector3f(wRot1 + walkRot + fallX + bRot1, cosRot2, wRot3 + bRot3));
    }
}
