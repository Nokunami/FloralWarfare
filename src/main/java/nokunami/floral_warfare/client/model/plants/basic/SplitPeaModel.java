package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.SplitPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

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
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("neckBase").getChild("head").getChild("backLeaf");
		PartDefinition backHead = backLeaf.addOrReplaceChild("backHead", CubeListBuilder.create().texOffs(0, 32).addBox(-2.5F, -2.5F, 0, 5, 5, 6, noDeform), PartPose.offset(0, -2, 4));
		PartDefinition eyeBrows = backHead.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 6));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 43).addBox(-1.75F, -1, -2.75F, 2, 1, 3, noDeform), PartPose.offset(2.5F, 0, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 43).addBox(-0.25F, -1, -2.75F, 2, 1, 3, noDeform), PartPose.offset(-2.5F, 0, 0));
		PartDefinition backBarrel = backHead.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, 0, 3, 3, 2, noDeform), PartPose.offset(0, 0.75F, 5.5F));
		backBarrel.addOrReplaceChild("backBarrelTrim", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -1, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, 2.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
	}

//    @Override
//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//		setPart(eyeBrows).pos(0, -0.5, 6);
//		setPart(leftBrow).pos(2.5, 0, 0);
//		setPart(rightBrow).pos(-2.5, 0, 0);
//		setPart(backBarrel).pos(0, 0.75, 5.5);
//		setPart(backBarrelTrim).pos(0.5, 0.5, 2.5);
//    }

    public void getHeadRotations(float netHeadYaw, float headPitch) {
        this.backHead.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.05F;
        this.backHead.xRot = headPitch * ((float)Math.PI / 180F) * 0.05F;
    }
}