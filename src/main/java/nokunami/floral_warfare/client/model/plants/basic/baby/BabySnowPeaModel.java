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
import nokunami.floral_warfare.client.model.plants.basic.SnowPeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;

public class BabySnowPeaModel<T extends SnowPea> extends SnowPeaModel<T> {

	public BabySnowPeaModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.SNOW_PEA_BABY));
	}

	public BabySnowPeaModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMeshBaby(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition backLeaf = PeaPart.getPart(partdefinition).backLeaf();

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -1.5F, -2));
		iceTop.addOrReplaceChild("iceShardLeft", CubeListBuilder.create().texOffs(22, 11).addBox(-0.5F, -0.5F, 0, 1, 1, 3), PartPose.offsetAndRotation(1.25F, -0.5F, 4.75F, 0, 0.48F, -0.3927F));
		iceTop.addOrReplaceChild("iceShardMid", CubeListBuilder.create().texOffs(22, 5).addBox(-1, -1, 0, 2, 2, 4), PartPose.offsetAndRotation(0, -1, 4.75F, 0.1555F, -0.1536F, 0.7734F));
		iceTop.addOrReplaceChild("iceShardRight", CubeListBuilder.create().texOffs(22, 15).addBox(-0.5F, -0.5F, 0, 1, 1, 3), PartPose.offsetAndRotation(-1.25F, -0.5F, 4.75F, 0, -0.48F, 0.3927F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 3));
		iceBottom.addOrReplaceChild("iceShardBottomLeft", CubeListBuilder.create().texOffs(22, 19).addBox(0, 0, 0.75F, 2, 2, 3), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, 0.48F, 0));
		iceBottom.addOrReplaceChild("iceShardBottomRight", CubeListBuilder.create().texOffs(22, 24).addBox(-2, 0, 0.75F, 2, 2, 3), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, -0.48F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}