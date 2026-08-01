package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.LightningReedModel;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;

public class BabyLightningReedModel<T extends LightningReed> extends LightningReedModel<T> {

	public BabyLightningReedModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.LIGHTNING_REED_BABY));
	}
	
	public BabyLightningReedModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(56, 8).addBox(-1, -1, -1, 2, 1, 2), PartPose.offset(0, 0, 0));

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.ZERO);
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 15).addBox(0, -6, -2, 0, 6, 4), PartPose.ZERO);

		PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -6, -1.5F, 3, 6, 3)
				.texOffs(12, 0).addBox(-1.5F, -5, -1.5F, 3, 4, 3, new CubeDeformation(0.25F))
				.texOffs(0, 18).addBox(-0.5F, -8, -0.5F, 1, 2, 1), PartPose.offset(0, -6, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 9).addBox(-1.5F, -6, -1.5F, 3, 6, 3), PartPose.ZERO);

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(54, 0).addBox(-1.5F, 0, -2, 3, 2, 2), PartPose.offsetAndRotation(1, 0, 0, -1.2654F, -1.5708F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(54, 4).addBox(-1.5F, 0, -2, 3, 2, 2), PartPose.offsetAndRotation(-1, 0, 0, -1.2654F, 1.5708F, 0));

		PartDefinition baseLeaves1 = stemBase.addOrReplaceChild("baseLeaves1", CubeListBuilder.create(), PartPose.offset(0, 0, 0));
		baseLeaves1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(50, 11).addBox(-3.5F, -4, 0, 7, 4, 0), PartPose.rotation(0, 0.9163F, 0));
		baseLeaves1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 15).addBox(-3.5F, -4, 0, 7, 4, 0), PartPose.rotation(0, -0.9163F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}