package nokunami.floral_warfare.client.model.plants.abstractModel;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractShroomModel<T extends BasePlant> extends FWHierarchicalModel<T> implements HeadedModel {
    public final ModelPart bone;
    public final ModelPart stemBase;

    public AbstractShroomModel(ModelPart root) {
        super(root);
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
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

//    @Override public @NotNull ModelPart root() { return bone; }

    @Override public @NotNull ModelPart getHead() { return stemBase; }

    @Override
    public void extraAnim(T entity, FWModelProperties properties) {
        super.extraAnim(entity, properties);
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float leafSwing = properties.leafSwing();
        float leafSwingAmount = properties.leafSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

//        float wRot1 = (float) ((Math.max(0, Math.sin(limbSwing)) + Math.max(0, Math.sin(limbSwing))) * limbSwingAmount * 2);
//        final double max = Math.max(0, Math.sin(limbSwing + Mth.PI));
//        float wRot2 = (float) ((max + max) * limbSwingAmount * 2);
//        float wRot3 = (float) (Math.cos(-limbSwing) * limbSwingAmount * 0.2);
//        float squish = (float) (Math.cos(limbSwing) * limbSwingAmount * 0.25);
        float wRot1 = (float) ((Math.max(0, Math.sin(leafSwing)) + Math.max(0, Math.sin(leafSwing))) * leafSwingAmount * 2);
        final double max = Math.max(0, Math.sin(leafSwing + Mth.PI));
        float wRot2 = (float) ((max + max) * leafSwingAmount * 2);
        float wRot3 = (float) (Math.cos(-leafSwing) * leafSwingAmount * 0.2);
        float squish = (float) (Math.cos(leafSwing) * leafSwingAmount * 0.25);

        bone.y -= wRot1;
        bone.z -= wRot2;
        bone.yScale -= squish;
        stemBase.xRot += wRot3;
    }

    @Override
    public void blink(T entity, float partialTick) {
        if (entity.isPlantSleeping()) {
            blinkParts().forEach(m -> m.visible = true);
        } else super.blink(entity, partialTick);
    }
}
