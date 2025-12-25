package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractShroomModel<T extends BasePlant> extends FWHierarchicalModel<T> {
    public final ModelPart bone;
    public final ModelPart stemBase;

    public AbstractShroomModel(ModelPart root) {
        bone = root.getChild("bone");
        stemBase = bone.getChild("stemBase");
    }

    public static MeshDefinition createMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

        return meshdefinition;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
    }

    public void resetPosRot() {
        FWModelUtils.defaultBone(bone);
        FWModelUtils.setDefaults(stemBase);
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
        float wRot1 = (float) ((Math.max(0, Math.sin(limbSwing)) + Math.max(0, Math.sin(limbSwing))) * limbSwingAmount * 2);
        final double max = Math.max(0, Math.sin(limbSwing + Mth.PI));
        float wRot2 = (float) ((max + max) * limbSwingAmount * 2);
        float wRot3 = (float) (Math.cos(-limbSwing) * limbSwingAmount * 0.2);
        float squish = (float) (Math.cos(limbSwing) * limbSwingAmount * 0.25);

        bone.y -= wRot1;
        bone.z -= wRot2;
        bone.yScale -= squish;
        stemBase.xRot += wRot3;
    }
}
