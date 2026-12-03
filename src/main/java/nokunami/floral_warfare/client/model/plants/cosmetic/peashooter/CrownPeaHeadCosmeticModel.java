package nokunami.floral_warfare.client.model.plants.cosmetic.peashooter;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.client.model.plants.cosmetic.PlantCosmeticModel;

public class CrownPeaHeadCosmeticModel<T extends LivingEntity> extends PlantCosmeticModel<T> {
	private final ModelPart hat;

	public CrownPeaHeadCosmeticModel(ModelPart root) {
		super(root);
		hat = root.getChild("hat");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 7).addBox(-2, -4, -2, 4, 4, 4)
				.texOffs(0, 0).addBox(-2.5F, -6, -2.5F, 5, 2, 5, new CubeDeformation(0)), PartPose.offset(0, 19, 1.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}