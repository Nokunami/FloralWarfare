package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.winter.Snowpea;

public class SnowpeaModel<T extends Snowpea> extends AbstractPeashooterModel<T> {
	private final ModelPart iceTop;
	private final ModelPart iceBottom;

	public SnowpeaModel(ModelPart root) {
        super(root);
		this.iceTop = this.backLeaf.getChild("iceTop");
		this.iceBottom = this.backLeaf.getChild("iceBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0.0F, -2.5F, -2.0F));
		iceTop.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 14).addBox(-0.75F, -2.0F, -0.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.0F, 6.0F, 0.0873F, -0.4363F, -0.2618F));
		iceTop.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0873F, 0.0F, 0.0F));
		iceTop.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(28, 14).addBox(-1.25F, -2.0F, -0.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.0F, 6.0F, 0.0873F, 0.4363F, 0.2618F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, 4.0F));
		iceBottom.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 14).addBox(0.0F, 0.0F, -0.25F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, -0.5672F, 0.2182F, 0.0F));
		iceBottom.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(28, 14).addBox(-2.0F, 0.0F, -0.25F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, -0.5672F, -0.2182F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    public void resetPosRot() {
        super.resetPosRot();
        ModelHelper.setDefaults(iceTop, 0, -2.5, -2);
        ModelHelper.setDefaults(iceBottom, 0, -2, 4);
    }
}