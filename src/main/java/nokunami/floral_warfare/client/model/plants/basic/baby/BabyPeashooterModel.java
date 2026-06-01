package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.client.model.plants.basic.PeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class BabyPeashooterModel<T extends Peashooter> extends PeashooterModel<T> {

	public BabyPeashooterModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.PEASHOOTER_BABY));
	}

	public BabyPeashooterModel(ModelPart modelPart) { super(modelPart); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMeshBaby(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition backLeaf = getPart(partdefinition).backLeaf();
		backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create().texOffs(22, 5).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(0, -3, 3, -0.7418F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}