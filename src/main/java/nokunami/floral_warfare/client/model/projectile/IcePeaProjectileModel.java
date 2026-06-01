package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;

public class IcePeaProjectileModel<T extends PeaProjectile> extends PeaProjectileModel<T> {
	
	public IcePeaProjectileModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = PeaProjectileModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -4, -2.5F, 5, 8, 5)
				.texOffs(-5, 13).addBox(-2.5F, 1, -2.5F, 5, 0, 5), PartPose.offset(0, 24, 0));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}
}