package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.CherryBombAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class CherryBombModel<T extends CherryBomb> extends FWHierarchicalModel<T> implements HeadedModel {
	private final ModelPart bone;
	private final ModelPart stem;
	private final ModelPart leaf;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart bigCherryStem;
	private final ModelPart bigCherry;
	private final ModelPart smallCherryStem;
	private final ModelPart smallCherry;

	public CherryBombModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stem = bone.getChild("stem");
		leaf = stem.getChild("leaf");
		leaf1 = leaf.getChild("leaf1");
		leaf2 = leaf.getChild("leaf2");
		leaf3 = leaf.getChild("leaf3");
		bigCherryStem = stem.getChild("bigCherryStem");
		bigCherry = bigCherryStem.getChild("bigCherry");
		smallCherryStem = stem.getChild("smallCherryStem");
		smallCherry = smallCherryStem.getChild("smallCherry");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(48, 16).addBox(-1, -17, -1, 2, 2, 2, noDeform), PartPose.offset(0, 0, 0));

        PartDefinition leaf = stem.addOrReplaceChild("leaf", CubeListBuilder.create(), PartPose.offset(0, -17, 0));

        PartDefinition leaf1 = leaf.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 2, 0, 0.1745F, 0, -0.6109F));
        leaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(40, 27).addBox(-2, -1, -5, 4, 2, 5, noDeform), PartPose.offsetAndRotation(0, -2, 0, 0, 0.7854F, 0));

        PartDefinition leaf2 = leaf.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 2, 0, 0.1745F, 0, 0.5236F));
        leaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                .texOffs(40, 34).addBox(-2, -1, -5, 4, 2, 5, noDeform), PartPose.offsetAndRotation(0, -2, 0, 0, -1.1781F, 0));

        PartDefinition leaf3 = leaf.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 2, 0, -0.3927F, 0, -0.0873F));
        leaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                .texOffs(40, 41).addBox(-2, -1, -5, 4, 2, 5, noDeform), PartPose.offsetAndRotation(0, -2, 0, 0, 2.9671F, 0));

        PartDefinition bigCherryStem = stem.addOrReplaceChild("bigCherryStem", CubeListBuilder.create()
                .texOffs(44, 16).addBox(-0.5F, 0, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, -16, 0, 0, 0, 0.6981F));
        bigCherryStem.addOrReplaceChild("bigCherry", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-5, 0, -5, 10, 10, 10, noDeform), PartPose.offsetAndRotation(0, 7, 0, 0, 0.1745F, -0.48F));

        PartDefinition smallCherryStem = stem.addOrReplaceChild("smallCherryStem", CubeListBuilder.create()
                .texOffs(40, 16).mirror().addBox(-0.5F, 0, -0.5F, 1, 10, 1, noDeform).mirror(false), PartPose.offsetAndRotation(0, -16, 0, 0, 0, -0.7418F));
        smallCherryStem.addOrReplaceChild("smallCherry", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4, 0, -4, 8, 8, 8, noDeform), PartPose.offsetAndRotation(0, 9, 0, 0, -0.1309F, 0.6981F));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.idleAnim, CherryBombAnimation.idle, ageInTicks);
        animate(entity.actionAnim1, CherryBombAnimation.explode, ageInTicks);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

//    @Override public @NotNull ModelPart root() { return bone; }

    @Override public @NotNull ModelPart getHead() { return stem; }

//	@Override
//	public void resetPosRot(float partialTicks, T entity) {
//		setBone(bone);
//		setZero(stem);
//		setPart(leaf).pos(0, -17, 0);
//		setPart(leaf1).posRot(0, 2, 0, 0.1745, 0, -0.6109);
//		setPart(leaf2).posRot(0, 2, 0, 0.1745, 0, -0.5236);
//		setPart(leaf3).posRot(0, 2, 0, -0.3927, 0, -0.0873);
//		setPart(bigCherryStem).posRot(0, -16, 0, 0, 0, 0.6981);
//		setPart(bigCherry).posRot(0, 7, 0, 0, 0.1745, -0.48);
//		setPart(smallCherryStem).posRot(0, -16, 0, 0, 0, -0.7418);
//		setPart(smallCherry).posRot(0, 9, 0, 0, -0.1309, 0.6981);
//	}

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