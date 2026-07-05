package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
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
import nokunami.floral_warfare.client.model.plants.basic.WallNutModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;

public class BabyWallNutModel<T extends WallNut> extends WallNutModel<T> {

	public BabyWallNutModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.WALL_NUT_BABY));
	}

	public BabyWallNutModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -2, -3.5F, 8, 10, 7)
		.texOffs(0, 17).addBox(-3, -1, -2.5F, 6, 8, 5), PartPose.offset(0, -8, 0));

		body.addOrReplaceChild("face", CubeListBuilder.create().texOffs(30, 0).addBox(-3, -3, 0, 6, 6, 0), PartPose.offset(0, 1, -3.55F));
		body.addOrReplaceChild("faceBlink", CubeListBuilder.create().texOffs(30, 6).addBox(-3, -3, 0, 6, 6, 0), PartPose.offset(0, 1, -3.55F));

		PartDefinition pupils = body.addOrReplaceChild("pupils", CubeListBuilder.create(), PartPose.offset(0, 0, -3.5F));
		pupils.addOrReplaceChild("leftPupil", CubeListBuilder.create().texOffs(30, 12).addBox(-1, -1, -0.1F, 2, 2, 0), PartPose.offset(2, 1, 0));
		pupils.addOrReplaceChild("rightPupil", CubeListBuilder.create().texOffs(30, 14).addBox(-1, -1, -0.1F, 2, 2, 0), PartPose.offset(-2, 1, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}