package nokunami.floral_warfare.client.model.zombies;// Made with Blockbench 5.0.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class BrowncoatZombieModel<T extends AbstractBrainMuncher> extends AbstractBaseZombieModel<T> {
	private final ModelPart tie;

	public BrowncoatZombieModel(ModelPart root) {
        super(root);
		tie = body.getChild("tie");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseZombieModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.getChild("bone").getChild("body");
		body.addOrReplaceChild("tie", CubeListBuilder.create().texOffs(48, 20).addBox(-4, -2, 0, 8, 12, 0, noDeform), PartPose.offsetAndRotation(0, -10, -2.025F, -0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
	}

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(tie, 0, -10, -2.025, -0.2182, 0, 0);
    }
}