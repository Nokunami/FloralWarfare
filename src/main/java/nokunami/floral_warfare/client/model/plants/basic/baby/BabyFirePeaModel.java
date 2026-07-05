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
import nokunami.floral_warfare.client.model.plants.basic.FirePeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;

import java.util.function.Supplier;

import static nokunami.floral_warfare.client.model.ModelPartUtils.deformCube;
import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class BabyFirePeaModel<T extends FirePea> extends FirePeaModel<T> {

	public BabyFirePeaModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.FIRE_PEA_BABY));
	}

	public BabyFirePeaModel(ModelPart root) { super(root); }

	public static Supplier<LayerDefinition> createBodyLayer(FWModelType type) {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMeshBaby(type);
		PartDefinition partdefinition = meshdefinition.getRoot();
		boolean justFeatures = type.equals(FWModelType.JUST_FEATURES);

		PartDefinition backLeaf = getPart(partdefinition).backLeaf();
		backLeaf.addOrReplaceChild("backLeaf1", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create().texOffs(22, 5).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(0, -3, 3, -0.7418F, 0, 0));
		backLeaf.addOrReplaceChild("backFire", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -7, 0, 5, 8, 3, deformCube(0.25F)), PartPose.ZERO);
		
		return () -> LayerDefinition.create(meshdefinition, 64, 64);
	}
}