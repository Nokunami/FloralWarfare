package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class ShadowPeaModel<T extends ShadowPea> extends AbstractPeashooterModel<T> {
	private final ModelPart shadowLeaf;

	public ShadowPeaModel(ModelPart root) {
		super(root);
		shadowLeaf = backLeaf.getChild("shadowLeaf");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition stemBase = getPart(partdefinition).stemBase();

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2618F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2), PartPose.offset(0, 2, 0));

		stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0, -8, 0, 0.48F, 0, 0));
		PartDefinition head = getPart(partdefinition).head();

		PartDefinition backLeaf = getPart(partdefinition).backLeaf();
		backLeaf.addOrReplaceChild("shadowLeaf", CubeListBuilder.create().texOffs(0, 34).addBox(-3, -8, 0, 6, 8, 0), PartPose.offsetAndRotation(0, -3, 4, -0.2182F, 0, 0));

		PartDefinition shadowLeaf = backLeaf.addOrReplaceChild("shadowLeaf", CubeListBuilder.create().texOffs(0, 34).addBox(-3, -8, 0, 6, 8, 0), PartPose.offsetAndRotation(0, -3, 4, -0.2182F, 0, 0));
		shadowLeaf.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-3, -8, 0, 6, 8, 0).mirror(false), PartPose.offsetAndRotation(0, 0, 0, 0, 3.1416F, 0));

		head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offsetAndRotation(0, -0.75F, -3.5F, -0.1309F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.ZERO);
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.ZERO);
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.ZERO);
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	public void fire(PoseStack stack, EntityRenderDispatcher dispatcher) {
//		stack.mulPose(Axis.XN.rotationDegrees(180));
		stack.mulPose(dispatcher.cameraOrientation());
		stack.mulPose(Axis.YP.rotationDegrees(180));
//		stack.translate(0, -1.875, 0.25);
		shadowLeaf.translateAndRotate(stack);
	}
}