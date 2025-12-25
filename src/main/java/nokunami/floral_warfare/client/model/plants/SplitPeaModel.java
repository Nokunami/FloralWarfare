package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.appease.SplitPea;
import org.jetbrains.annotations.NotNull;

public class SplitPeaModel<T extends SplitPea> extends AbstractPeashooterModel<T> {
	private final ModelPart backHead;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart backBarrel;
	private final ModelPart backBarrelTrim;

	public SplitPeaModel(ModelPart root) {
        super(root);
		this.backHead = this.backLeaf.getChild("backHead");
		this.eyeBrows = this.backHead.getChild("eyeBrows");
		this.leftBrow = this.eyeBrows.getChild("leftBrow");
		this.rightBrow = this.eyeBrows.getChild("rightBrow");
		this.backBarrel = this.backHead.getChild("backBarrel");
		this.backBarrelTrim = this.backBarrel.getChild("backBarrelTrim");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");
		PartDefinition backHead = backLeaf.addOrReplaceChild("backHead", CubeListBuilder.create().texOffs(0, 32).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 4.0F));
		PartDefinition eyeBrows = backHead.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, 6.0F));
		PartDefinition leftBrow = eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 43).addBox(-1.75F, -1.0F, -2.75F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 0.0F, 0.0F));
		PartDefinition rightBrow = eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 43).addBox(-0.25F, -1.0F, -2.75F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 0.0F, 0.0F));
		PartDefinition backBarrel = backHead.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.75F, 5.5F));
		PartDefinition backBarrelTrim = backBarrel.addOrReplaceChild("backBarrelTrim", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, 2.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
//        ModelHelper.setDefaults(backHead, 0, -2, 4);
        FWModelUtils.defaultPos(eyeBrows, 0, -0.5, 6);
        FWModelUtils.defaultPos(leftBrow, 2.5, 0, 0);
        FWModelUtils.defaultPos(rightBrow, -2.5, 0, 0);
        FWModelUtils.defaultPos(backBarrel, 0, 0.75, 5.5);
        FWModelUtils.defaultPos(backBarrelTrim, 0.5, 0.5, 2.5);
    }

    public void getHeadRotations(float netHeadYaw, float headPitch) {
        this.backHead.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.05F;
        this.backHead.xRot = headPitch * ((float)Math.PI / 180F) * 0.05F;
    }

    @Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}