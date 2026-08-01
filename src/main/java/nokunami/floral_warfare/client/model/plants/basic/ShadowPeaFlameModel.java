package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;

public class ShadowPeaFlameModel<T extends ShadowPea> extends ShadowPeaModel<T> {

	public ShadowPeaFlameModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.JUST_FEATURES);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.offset(0, 0, 0));
		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create(), PartPose.offset(0, 2, 0));

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create(), PartPose.offset(0, -8, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0, 0, 0));

		PartDefinition shadowLeaf = backLeaf.addOrReplaceChild("shadowLeaf", CubeListBuilder.create().texOffs(0, 34).addBox(-3, -8, 0, 6, 8, 0), PartPose.offset(0, 11, 0));
		shadowLeaf.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-3, -8, 0, 6, 8, 0).mirror(false), PartPose.offsetAndRotation(0, 0, 0, 0, 3.1416F, 0));

		PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.75F, -3.5F, -0.1309F, 0, 0));

		barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create(), PartPose.offset(0.5F, 0.5F, -1.5F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, -0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

//	@Override
//	public void fire(PoseStack stack, EntityRenderDispatcher dispatcher) {
//		super.fire(stack, dispatcher);
//	}
}