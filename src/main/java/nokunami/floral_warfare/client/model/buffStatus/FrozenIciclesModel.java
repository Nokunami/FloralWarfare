package nokunami.floral_warfare.client.model.buffStatus;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.render.FWRenderType;

public class FrozenIciclesModel extends Model {
	private final ModelPart bone;
	private final ModelPart Icicles;

	public FrozenIciclesModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.FROZEN_ICICLES)); }
	public FrozenIciclesModel(ModelPart root) {
        super(FWRenderType::noShading);
        bone = root.getChild("bone");
		Icicles = bone.getChild("Icicles");
	}

	public static LayerDefinition createLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.ZERO);
//		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition Icicles = bone.addOrReplaceChild("Icicles", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -1, -8, 16, 1, 16)
				.texOffs(0, 17).addBox(-8, -5, -8, 16, 4, 16)
				.texOffs(0, 37).addBox(-7, -6, -7, 14, 2, 14)
				.texOffs(34, 53).addBox(-4, -7, -4, 8, 3, 8), PartPose.offset(0, 0.5F, 0));

		Icicles.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 53).addBox(-13, -14, -3, 14, 14, 3), PartPose.offsetAndRotation(6, -1, -7, -1.5708F, 0, 0));

		return LayerDefinition.create(meshdefinition, 80, 80);
	}

	public void render(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight) {
		renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}