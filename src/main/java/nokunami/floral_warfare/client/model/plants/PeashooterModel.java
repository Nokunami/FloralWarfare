package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.appease.Peashooter;

public class PeashooterModel<T extends Peashooter> extends AbstractPeashooterModel<T> {
    private final ModelPart backLeaf1;

	public PeashooterModel(ModelPart root) {
        super(root);
        this.backLeaf1 = this.backLeaf.getChild("backLeaf1");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");
        PartDefinition backLeaf1 = backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 4.0F));
        backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
//        this.backLeaf1.setPos(0, -4, 4);
//        this.backLeaf1.setRotation(0, 0, 0);
//        this.backLeaf1.xScale = 1;
//        this.backLeaf1.yScale = 1;
//        this.backLeaf1.zScale = 1;
        ModelHelper.setDefaults(this.backLeaf1, 0, -4, 4);
    }
}