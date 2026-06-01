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

public class FlowerHeadGiftRibbonCosmetic<T extends LivingEntity> extends EntityModel<T> {
	private final ModelPart ribbon;
	private final ModelPart base;
	private final ModelPart rosette1;
	private final ModelPart rosette2;
	private final ModelPart rosette3;
	private final ModelPart sidestreamer1;
	private final ModelPart sidestreamer2;

	public FlowerHeadGiftRibbonCosmetic(ModelPart root) {
		ribbon = root.getChild("ribbon");
		base = ribbon.getChild("base");
		rosette1 = base.getChild("rosette1");
		rosette2 = base.getChild("rosette2");
		rosette3 = base.getChild("rosette3");
		sidestreamer1 = ribbon.getChild("sideStreamer1");
		sidestreamer2 = ribbon.getChild("sideStreamer2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ribbon = partdefinition.addOrReplaceChild("ribbon", CubeListBuilder.create(), PartPose.offsetAndRotation(-4, 18, -1, 1.5708F, 0.1745F, -0.3927F));
		PartDefinition base = ribbon.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -1, -1, 2, 1, 2), PartPose.offset(0, 0, 0));

		base.addOrReplaceChild("rosette1", CubeListBuilder.create().texOffs(16, 0).addBox(-1, -2, 0, 2, 2, 2), PartPose.offsetAndRotation(0, 0, 1, -0.2618F, 0, 0));
		base.addOrReplaceChild("rosette2", CubeListBuilder.create().texOffs(8, 0).addBox(-1, -2, 0, 2, 2, 2), PartPose.offsetAndRotation(-1, 0, 0, -0.2618F, -1.5708F, 0));
		base.addOrReplaceChild("rosette3", CubeListBuilder.create().texOffs(24, 0).addBox(-1, -2, 0, 2, 2, 2), PartPose.offsetAndRotation(1, 0, 0, -0.2618F, 1.5708F, 0));

		ribbon.addOrReplaceChild("sideStreamer1", CubeListBuilder.create().texOffs(0, 4).addBox(-1, 0, 0, 2, 2, 5), PartPose.rotation(0.5236F, -0.7418F, 0));
		ribbon.addOrReplaceChild("sideStreamer2", CubeListBuilder.create().texOffs(14, 4).addBox(-1, 0, 0, 2, 2, 4), PartPose.rotation(0.6545F, 0.829F, 0));


		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		ribbon.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}