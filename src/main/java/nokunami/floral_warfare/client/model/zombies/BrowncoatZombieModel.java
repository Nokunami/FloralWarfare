package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrowncoat;

public class BrowncoatZombieModel<T extends AbstractBrowncoat> extends AbstractBaseZombieModel<T> {
	protected final ModelPart tie;

	public BrowncoatZombieModel(ModelPart root) {
        super(root);
		tie = body.getChild("tie");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseZombieModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.getChild("bone").addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4, -12, -2, 8, 12, 4)
				.texOffs(64, 16).addBox(-4, -12, -2, 8, 12, 4, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0, -12, 0, 0.2182F, 0, 0));

		body.addOrReplaceChild("tie", CubeListBuilder.create().texOffs(24, 20).addBox(-1, 0, 0, 2, 9, 0), PartPose.offsetAndRotation(0, -10, -2.025F, -0.2182F, 0, 0));
		
		return LayerDefinition.create(meshdefinition, 128, 128);
	}
}