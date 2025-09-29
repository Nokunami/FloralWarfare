package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.appease.Repeater;

public class RepeaterModel<T extends Repeater> extends AbstractPeashooterModel<T> {
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart backLeafTop;
	private final ModelPart backLeafBottom;

	public RepeaterModel(ModelPart root) {
        super(root);
		this.eyeBrows = this.head.getChild("eyeBrows");
		this.leftBrow = this.eyeBrows.getChild("leftBrow");
		this.rightBrow = this.eyeBrows.getChild("rightBrow");
		this.backLeafTop = this.backLeaf.getChild("backLeafTop");
		this.backLeafBottom = this.backLeaf.getChild("backLeafBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head");
        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftBrow = eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(8, 20).addBox(-1.75F, -1.0F, -0.25F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -3.0F, -4.0F));
        PartDefinition rightBrow = eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(18, 20).addBox(-0.25F, -1.0F, -0.25F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.0F, -4.0F));

        PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition backLeafTop = backLeaf.addOrReplaceChild("backLeafTop", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 4.0F));
		backLeafTop.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, -0.5236F, 0.2618F, 0.0F));
		backLeafTop.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, -0.5236F, -0.2618F, 0.0F));
		PartDefinition backLeafBottom = backLeaf.addOrReplaceChild("backLeafBottom", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.25F, 4.0F, -0.9599F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    public void resetPosRot() {
        super.resetPosRot();
        ModelHelper.setDefaults(this.eyeBrows);
        ModelHelper.setDefaults(this.leftBrow, 3, -3, -4);
        ModelHelper.setDefaults(this.rightBrow, -3, -3, -4);
        ModelHelper.setDefaults(this.backLeafTop, 0, -4, 4);
        ModelHelper.setDefaults(this.backLeafBottom, 0, -2.25, 4, -0.9599, 0, 0);
    }
}