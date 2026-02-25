package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.PlanternAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class PlanternModel<T extends Plantern> extends FWHierarchicalModel<T> implements HeadedModel {
    private final ModelPart bone;
    private final ModelPart stem;
    private final ModelPart frame;
    private final ModelPart head;
    private final ModelPart eyes;
    private final ModelPart leaves;
    private final ModelPart frameLeaf1;
    private final ModelPart leaf1;
    private final ModelPart frameLeaf2;
    private final ModelPart leaf2;
    private final ModelPart frameLeaf3;
    private final ModelPart leaf3;
    private final ModelPart frameLeaf4;
    private final ModelPart leaf4;

	public PlanternModel(ModelPart root) {
        bone = root.getChild("bone");
        stem = bone.getChild("stem");
        frame = bone.getChild("frame");
        head = frame.getChild("head");
        eyes = head.getChild("eyes");
        leaves = frame.getChild("leaves");
        frameLeaf1 = leaves.getChild("frameLeaf1");
        leaf1 = frameLeaf1.getChild("leaf1");
        frameLeaf2 = leaves.getChild("frameLeaf2");
        leaf2 = frameLeaf2.getChild("leaf2");
        frameLeaf3 = leaves.getChild("frameLeaf3");
        leaf3 = frameLeaf3.getChild("leaf3");
        frameLeaf4 = leaves.getChild("frameLeaf4");
        leaf4 = frameLeaf4.getChild("leaf4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        bone.addOrReplaceChild("stem", CubeListBuilder.create()
                .texOffs(22, 30).addBox(-7, 0, -7, 14, 0, 14, noDeform)
                .texOffs(48, 16).addBox(-2, -2, -2, 4, 2, 4, noDeform)
                .texOffs(56, 22).addBox(-1, -7.99F, -1, 2, 6, 2, noDeform), PartPose.ZERO);

        PartDefinition frame = bone.addOrReplaceChild("frame", CubeListBuilder.create()
                .texOffs(0, 26).addBox(-3.5F, -8, -3.5F, 7, 2, 7, noDeform)
                .texOffs(40, 0).addBox(-1, -18.5F, -1, 2, 2, 2, noDeform)
                .texOffs(0, 0).addBox(-5, -16.5F, -5, 10, 1, 10, noDeform)
                .texOffs(0, 35).addBox(-3, -15.25F, -3, 6, 7, 6, noDeform)
                .texOffs(0, 11).addBox(-3.5F, -16, -3.5F, 7, 8, 7, noDeform), PartPose.ZERO);

        PartDefinition head = frame.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2, -2, -2, 4, 4, 4, noDeform), PartPose.offset(0, -12.5F, 0));
        head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(16, 48).addBox(-2, -2, -2, 4, 4, 4, new CubeDeformation(0.25F)), PartPose.ZERO);
        
        PartDefinition leaves = frame.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.offset(0, -16, 0));

        PartDefinition frameLeaf1 = leaves.addOrReplaceChild("frameLeaf1", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
        frameLeaf1.addOrReplaceChild("leaf1", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.75F, -0.25F, -0.75F, 2, 4, 2, noDeform), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf2 = leaves.addOrReplaceChild("frameLeaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, -1.5708F, 0));
        frameLeaf2.addOrReplaceChild("leaf2", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.75F, -0.25F, -0.75F, 2, 4, 2, noDeform), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf3 = leaves.addOrReplaceChild("frameLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, 1.5708F, 0));
        frameLeaf3.addOrReplaceChild("leaf3", CubeListBuilder.create()
                .texOffs(48, 6).addBox(-0.75F, -0.25F, -0.75F, 2, 4, 2, noDeform), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf4 = leaves.addOrReplaceChild("frameLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, 3.1416F, 0));
        frameLeaf4.addOrReplaceChild("leaf4", CubeListBuilder.create()
                .texOffs(56, 6).addBox(-0.75F, -0.25F, -0.75F, 2, 4, 2, noDeform), PartPose.offset(-4, -0.5F, -4));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createInvertLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        bone.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition frame = bone.addOrReplaceChild("frame", CubeListBuilder.create()
                .texOffs(0, 35).addBox(-3, -15.25F, -3, 6, 7, 6, noDeform), PartPose.ZERO);

        PartDefinition head = frame.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0, -12.5F, 0));
        head.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition leaves = frame.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.offset(0, -16, 0));
        PartDefinition frameLeaf1 = leaves.addOrReplaceChild("frameLeaf1", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
        frameLeaf1.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf2 = leaves.addOrReplaceChild("frameLeaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, -1.5708F, 0));
        frameLeaf2.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf3 = leaves.addOrReplaceChild("frameLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, 1.5708F, 0));
        frameLeaf3.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offset(-4, -0.5F, -4));

        PartDefinition frameLeaf4 = leaves.addOrReplaceChild("frameLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 1, 0, 0, 3.1416F, 0));
        frameLeaf4.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offset(-4, -0.5F, -4));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isPlantAlive()) {
            head.yRot = netHeadYaw * ((float)Math.PI / 180F);
            head.xRot = headPitch * ((float)Math.PI / 180F);
        }

        animate(entity.idleAnim, PlanternAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, PlanternAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, PlanternAnimation.revive, ageInTicks);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override public @NotNull ModelPart root() { return bone; }

    @Override public @NotNull ModelPart getHead() { return frame; }

    @Override
    public void resetPosRot(float partialTicks, T entity) {
        setBone(bone);
        setZero(stem);
        setZero(frame);
        setPart(head).pos(0, -12.5, 0);
        setZero(eyes);
        setPart(leaves).pos(0, -16, 0);
        setPart(frameLeaf1).pos(0, 1, 0);
        setPart(leaf1).pos(-4, -0.5, -4);
        setPart(frameLeaf2).posRot(0, 1, 0, 0, -1.5708, 0);
        setPart(leaf2).pos(-4, -0.5, -4);
        setPart(frameLeaf3).posRot(0, 1, 0, 0, 1.5708, 0);
        setPart(leaf3).pos(-4, -0.5, -4);
        setPart(frameLeaf4).posRot(0, 1, 0, 0, 3.1416, 0);
        setPart(leaf4).pos(-4, -0.5, -4);
    }

    @Override
    public void extraAnim(T entity, FWModelProperties properties) {
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();

    }
}