package nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead;// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class ShadesFlowerHeadCosmetic<T extends LivingEntity> extends EntityModel<T> {
	private final ModelPart redShades;
	private final ModelPart glasses;

	public ShadesFlowerHeadCosmetic(ModelPart root) {
		this.redShades = root.getChild("redShades");
		this.glasses = this.redShades.getChild("glasses");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition redShades = partdefinition.addOrReplaceChild("redShades", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -3, -1.24F, 11, 1, 3), PartPose.offset(0, 24, 0));

		redShades.addOrReplaceChild("glasses", CubeListBuilder.create()
				.texOffs(0, 4).addBox(-5.25F, -5, -1.25F, 5, 5, 0)
				.texOffs(10, 4).addBox(0.25F, -5, -1.25F, 5, 5, 0), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		redShades.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}