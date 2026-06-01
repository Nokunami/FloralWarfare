package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;

public class SnowPeaProjectileModel<T extends PeaProjectile> extends PeaProjectileModel<T> {
	private final ModelPart outline;

	public SnowPeaProjectileModel(ModelPart root) {
		super(root);
		outline = bone.getChild("outline");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = PeaProjectileModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.getChild("bone").addOrReplaceChild("outline", CubeListBuilder.create().texOffs(0, 8).addBox(-2, -2, -2, 4, 4, 4, new CubeDeformation(0.25F)), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 32, 32);
	}
}