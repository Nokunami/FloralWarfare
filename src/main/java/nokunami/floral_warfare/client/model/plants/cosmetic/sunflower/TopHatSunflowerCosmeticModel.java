package nokunami.floral_warfare.client.model.plants.cosmetic.sunflower;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.client.model.plants.cosmetic.PlantCosmeticModel;

public class TopHatSunflowerCosmeticModel<T extends LivingEntity> extends PlantCosmeticModel<T> {
	private final ModelPart hat;

	public TopHatSunflowerCosmeticModel(ModelPart root) {
		super(root);
		hat = root.getChild("hat");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 9).addBox(-3, -1, -3, 6, 1, 6)
				.texOffs(0, 0).addBox(-2.5F, -5, -2.5F, 5, 4, 5), PartPose.offset(0, 18.5F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}