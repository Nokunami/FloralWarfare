package nokunami.floral_warfare.client.model.items;// Made with Blockbench 5.1.4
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
import net.minecraft.client.renderer.RenderType;
import nokunami.floral_warfare.common.item.WateringCanItem;

public class WateringCanModel<T extends WateringCanItem> extends Model {
	private final ModelPart vessel;
	private final ModelPart handle;
	private final ModelPart spout;
	private final ModelPart sprinkler;
	private final ModelPart liquid;

	public WateringCanModel(ModelPart root) {
		super(RenderType::entityCutoutNoCull);
		vessel = root.getChild("vessel");
		handle = vessel.getChild("handle");
		spout = vessel.getChild("spout");
		sprinkler = spout.getChild("sprinkler");
		liquid = vessel.getChild("liquid");
	}

	public static LayerDefinition createLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition vessel = partdefinition.addOrReplaceChild("vessel", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -7, -4, 8, 7, 8)
				.texOffs(0, 15).addBox(-3, -7, -3, 6, 6, 6), PartPose.offset(0, 24, 0));

		vessel.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(32, 0).addBox(-1, -6, -5, 2, 1, 9)
				.texOffs(32, 10).addBox(-1, -5, -5, 2, 4, 1)
				.texOffs(38, 10).addBox(-1, -5, 3, 2, 7, 1), PartPose.offset(0, -6, 1));

		PartDefinition spout = vessel.addOrReplaceChild("spout", CubeListBuilder.create().texOffs(8, 34).addBox(-1.5F, -4, -1.5F, 3, 6, 3)
				.texOffs(0, 34).addBox(-1, -8, -1, 2, 9, 2), PartPose.offsetAndRotation(0, -2.75F, -3.5F, 0.7854F, 0, 0));

		spout.addOrReplaceChild("sprinkler", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -2, -2.5F, 5, 2, 5), PartPose.offsetAndRotation(0, -7.25F, 0, 0.4363F, 0, 0));

		vessel.addOrReplaceChild("liquid", CubeListBuilder.create(), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createWaterLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition vessel = partdefinition.addOrReplaceChild("vessel", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		vessel.addOrReplaceChild("handle", CubeListBuilder.create(), PartPose.offset(0, -6, 1));
		PartDefinition spout = vessel.addOrReplaceChild("spout", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2.75F, -3.5F, 0.7854F, 0, 0));
		spout.addOrReplaceChild("sprinkler", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -7.25F, 0, 0.4363F, 0, 0));

		vessel.addOrReplaceChild("liquid", CubeListBuilder.create().texOffs(0, 57).addBox(-3, -1, -3, 6, 1, 6), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setWaterLevel(float percent) {
		vessel.getAllParts().forEach(ModelPart::resetPose);
		liquid.y -= 5.75F * percent;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		vessel.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void renderWater(float percent, PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		liquid.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		vessel.getAllParts().forEach(ModelPart::resetPose);
		liquid.y -= 5.75F * percent;
	}
}