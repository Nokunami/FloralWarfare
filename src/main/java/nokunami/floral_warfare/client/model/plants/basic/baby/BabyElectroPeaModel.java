package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;

import java.util.function.Supplier;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class BabyElectroPeaModel<T extends ElectroPea> extends ElectroPeaModel<T> {

	public BabyElectroPeaModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.ELECTRO_PEA_BABY));
	}

	public BabyElectroPeaModel(ModelPart root) { super(root); }

	public static Supplier<LayerDefinition> createBodyLayer(FWModelType type) {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMeshBaby(type);
		PartDefinition partdefinition = meshdefinition.getRoot();
		boolean justFeatures = type.equals(FWModelType.JUST_FEATURES);
		CubeDeformation deform = new CubeDeformation(0.25F);

		PartDefinition stemPart = getPart(partdefinition).stemPart();
		PartDefinition neckBase = getPart(partdefinition).neckBase();
		PartDefinition head = getPart(partdefinition).head();
		PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition barrel = head.getChild("barrel");
		PartDefinition barrelTrim = barrel.getChild("barrelTrim");

		stemPart.addOrReplaceChild("stemPartOutline", CubeListBuilder.create().texOffs(60, 33).addBox(-0.5F, -6, -0.5F, 1, 7, 1, deform), PartPose.offset(0, -2, 0));

		neckBase.addOrReplaceChild("neckBaseOutline", CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -1, -1.5F, 3, 2, 3, deform), PartPose.ZERO);
		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -4, -3, 5, 5, 6, new CubeDeformation(0.5F)), PartPose.ZERO);

		PartDefinition backBolt = backLeaf.addOrReplaceChild("backBolt", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create()
				.texOffs(22, 7).addBox(-0.5F, -2, 0, 1, 2, 1)
				.texOffs(22, 4).addBox(-0.0005F, -4, 1, 0, 2, 1), PartPose.offsetAndRotation(0, -3, 3, -0.7418F, 0, 0));
		backBolt.addOrReplaceChild("cube_r1", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create()
				.texOffs(22, 4).addBox(-0.0005F, -2, -0.5F, 0, 2, 1), PartPose.offsetAndRotation(0, -2, 1.5F, 0, 3.1416F, 0));

		backLeaf.addOrReplaceChild("backBoltOutline", CubeListBuilder.create()
				.texOffs(22, 35).addBox(-0.5F, -2, 0, 1, 2, 1, deform)
				.texOffs(22, 32).addBox(-0.5F, -4, 1, 1, 2, 1, new CubeDeformation(0.225F)), PartPose.offsetAndRotation(0, -3, 3, -0.7418F, 0, 0));

		barrel.addOrReplaceChild("barrelOutline", CubeListBuilder.create().texOffs(16, 16).addBox(-1.5F, -1.5F, -2, 3, 3, 2, new CubeDeformation(0.2501F)), PartPose.ZERO);
		barrelTrim.addOrReplaceChild("barrelTrimOutline", CubeListBuilder.create(), PartPose.ZERO);
		
		return () -> LayerDefinition.create(meshdefinition, 64, 64);
	}
}