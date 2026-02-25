package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrowncoat;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class BrowncoatZombieModel<T extends AbstractBrowncoat> extends AbstractBaseZombieModel<T> {
	private final ModelPart tie;

	public BrowncoatZombieModel(ModelPart root) {
        super(root);
		tie = body.getChild("tie");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseZombieModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.getChild("bone").getChild("body");
		body.addOrReplaceChild("tie", CubeListBuilder.create().texOffs(60, 23).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 9.0F, 0.0F, noDeform), PartPose.offset(0, -10, -2.025F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//		setPart(tie).pos(0, -10, -2.025);
//    }
}