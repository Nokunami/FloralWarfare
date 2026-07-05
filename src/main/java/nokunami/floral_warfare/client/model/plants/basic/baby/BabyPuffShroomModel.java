package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.PuffShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;

public class BabyPuffShroomModel<T extends PuffShroom> extends PuffShroomModel<T> {

	public BabyPuffShroomModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.PUFF_SHROOM_BABY));
	}
	
	public BabyPuffShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 10).addBox(-2, -4, -2, 4, 4, 4), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(16, 10).addBox(-2, -4, -2, 4, 4, 4), PartPose.ZERO);
		head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(0, 18).addBox(-1.5F, -1.5F, -1.25F, 3, 3, 2), PartPose.offset(0, -1.75F, -2));
		stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -4, -3, 6, 4, 6), PartPose.offsetAndRotation(0, -3.25F, 0, -0.2182F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}