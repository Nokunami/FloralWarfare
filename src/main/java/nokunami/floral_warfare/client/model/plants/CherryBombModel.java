package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.CherryBombAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.bombard.CherryBomb;

public class CherryBombModel<T extends CherryBomb> extends HierarchicalModel<T> {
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
		this.bone = root.getChild("bone");
		this.stem = this.bone.getChild("stem");
		this.leaf = this.stem.getChild("leaf");
		this.leaf1 = this.leaf.getChild("leaf1");
		this.leaf2 = this.leaf.getChild("leaf2");
		this.leaf3 = this.leaf.getChild("leaf3");
		this.bigCherryStem = this.stem.getChild("bigCherryStem");
		this.bigCherry = this.bigCherryStem.getChild("bigCherry");
		this.smallCherryStem = this.stem.getChild("smallCherryStem");
		this.smallCherry = this.smallCherryStem.getChild("smallCherry");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(8, 16).addBox(-1.0F, -15.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition leaf = stem.addOrReplaceChild("leaf", CubeListBuilder.create(), PartPose.offset(0.0F, -15.0F, 0.0F));
		PartDefinition leaf1 = leaf.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1745F, 0.0F, -0.6109F));
		PartDefinition cube_r1 = leaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(16, 16).addBox(-2.0F, -1.0F, -5.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition leaf2 = leaf.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1745F, 0.0F, 0.5236F));
		PartDefinition cube_r2 = leaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 23).addBox(-2.0F, -1.0F, -5.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
		PartDefinition leaf3 = leaf.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.3927F, 0.0F, -0.0873F));
		PartDefinition cube_r3 = leaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 30).addBox(-2.0F, -1.0F, -5.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 2.9671F, 0.0F));
		PartDefinition bigCherryStem = stem.addOrReplaceChild("bigCherryStem", CubeListBuilder.create().texOffs(4, 16).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, 0.6109F));
		PartDefinition bigCherry = bigCherryStem.addOrReplaceChild("bigCherry", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
		PartDefinition smallCherryStem = stem.addOrReplaceChild("smallCherryStem", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -14.0F, 0.0F, 0.0F, 0.0F, -0.48F));
		PartDefinition smallCherry = smallCherryStem.addOrReplaceChild("smallCherry", CubeListBuilder.create().texOffs(32, 0).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.48F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();

        animate(entity.idleAnim, CherryBombAnimation.idle, ageInTicks);
        animate(entity.actionAnim1, CherryBombAnimation.explode, ageInTicks);
	}

    private void resetPosRot() {
        ModelHelper.setDefaults(this.bone, 0, 24, 0);
        ModelHelper.setDefaults(this.stem);
        ModelHelper.setDefaults(this.leaf, 0, -15, 0);
        ModelHelper.setDefaults(this.leaf1, 0, 2, 0, 0.1745F, 0, -0.6109F);
        ModelHelper.setDefaults(this.leaf2, 0, 2, 0, 0.1745F, 0, 0.5236F);
        ModelHelper.setDefaults(this.leaf3, 0, 2, 0, -0.3927F, 0, -0.0873F);
        ModelHelper.setDefaults(this.bigCherryStem, 0, -14, 0, 0, 0, 0.6109F);
        ModelHelper.setDefaults(this.bigCherry, 0, 7, 0, 0, 0, -0.5236F);
        ModelHelper.setDefaults(this.smallCherryStem, 0, -14, 0, 0, 0, -0.48F);
        ModelHelper.setDefaults(this.smallCherry, 0, 9, 0, 0, 0, 0.48F);
    }

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return bone;
    }
}