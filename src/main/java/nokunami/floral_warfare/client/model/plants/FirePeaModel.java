package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.pepper.FirePea;

public class FirePeaModel<T extends FirePea> extends AbstractPeashooterModel<T> {
    private final ModelPart backFire;

	public FirePeaModel(ModelPart root) {
        super(root);
        this.backFire = this.backLeaf.getChild("backFire");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");

        PartDefinition backFire = backLeaf.addOrReplaceChild("backFire", CubeListBuilder.create().texOffs(23, 23).mirror().addBox(-3.0F, -8.0F, 4.0F, 6.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(26, 12).addBox(-3.0F, -8.0F, 1.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        ModelHelper.setDefaults(backFire);
    }
}