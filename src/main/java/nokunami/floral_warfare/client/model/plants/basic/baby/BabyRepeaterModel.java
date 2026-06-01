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
import nokunami.floral_warfare.client.model.plants.basic.RepeaterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Repeater;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class BabyRepeaterModel<T extends Repeater> extends RepeaterModel<T> {

	public BabyRepeaterModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.REPEATER_BABY));
	}

	public BabyRepeaterModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMeshBaby(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = getPart(partdefinition).head();

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 27).addBox(-1.75F, -1, -0.25F, 2, 1, 2), PartPose.offset(2.5F, -2, -3));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(8, 27).addBox(-0.25F, -1, -0.25F, 2, 1, 2), PartPose.offset(-2.5F, -2, -3));

		PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition backLeafTop = backLeaf.addOrReplaceChild("backLeafTop", CubeListBuilder.create(), PartPose.offset(0, -3, 3));
		backLeafTop.addOrReplaceChild("leftTopLeaf", CubeListBuilder.create().texOffs(22, 9).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(1.5F, 0, 0, -0.5236F, 0.2618F, 0));
		backLeafTop.addOrReplaceChild("rightTopLeaf", CubeListBuilder.create().texOffs(22, 5).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(-1.5F, 0, 0, -0.5236F, -0.2618F, 0));

		backLeaf.addOrReplaceChild("backLeafBottom", CubeListBuilder.create().texOffs(22, 13).addBox(-1.5F, -1, 0, 3, 1, 3), PartPose.offsetAndRotation(0, -1.25F, 3, -0.9599F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}