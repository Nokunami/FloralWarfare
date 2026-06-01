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

public class CharredPeaProjectileModel<T extends PeaProjectile> extends PeaProjectileModel<T> {
	private final ModelPart outline;

	public CharredPeaProjectileModel(ModelPart root) {
		super(root);
		outline = bone.getChild("outline");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = PeaProjectileModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -2, -2, 4, 4, 4)
				.texOffs(0, 8).addBox(-2, -2, -2, 4, 4, 4), PartPose.offset(0, 24, 0));

		bone.addOrReplaceChild("outline", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -2.5F, -2.5F, 5, 8, 5), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 32, 32);
	}
}