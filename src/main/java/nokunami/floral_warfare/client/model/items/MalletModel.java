package nokunami.floral_warfare.client.model.items;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import nokunami.floral_warfare.common.item.MalletItem;
import org.jetbrains.annotations.NotNull;

public class MalletModel<T extends MalletItem> extends Model {
	private final ModelPart bone;

	public MalletModel(ModelPart root) {
		super(RenderType::entityCutoutNoCull);
		bone = root.getChild("bone");
	}

	public static LayerDefinition createLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(34, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-3.5F, 9.0F, -5.0F, 7.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 0.0F, 8.0F));

		bone.addOrReplaceChild("front", CubeListBuilder.create().texOffs(0, 25).addBox(-3.5F, -4.5F, 0.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(2, 18).addBox(3.5F, -3.5F, 0.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 18).addBox(-4.5F, -3.5F, 0.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 17).addBox(-3.5F, 3.5F, 0.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.5F, -5.0F));

		bone.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 27).addBox(-4.5F, -3.5F, 0.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(2, 27).addBox(3.5F, -3.5F, 0.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 34).addBox(-3.5F, -4.5F, 0.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 26).addBox(-3.5F, 3.5F, 0.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.5F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}