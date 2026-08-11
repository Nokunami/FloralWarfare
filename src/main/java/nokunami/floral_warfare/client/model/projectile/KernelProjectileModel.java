package nokunami.floral_warfare.client.model.projectile;// Made with Blockbench 5.0.7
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
import nokunami.floral_warfare.common.entity.projectile.lobbed.KernelProjectile;
import org.jetbrains.annotations.NotNull;

public class KernelProjectileModel<T extends KernelProjectile> extends EntityModel<T> {
	private final ModelPart projectile;
	private final ModelPart kernel;
	private final ModelPart butter;

	public KernelProjectileModel(ModelPart root) {
		projectile = root.getChild("projectile");
		kernel = projectile.getChild("kernel");
		butter = projectile.getChild("butter");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition projectile = partdefinition.addOrReplaceChild("projectile", CubeListBuilder.create(), PartPose.ZERO);
		projectile.addOrReplaceChild("kernel", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -1, -1, 2, 2, 2), PartPose.ZERO);
		projectile.addOrReplaceChild("butter", CubeListBuilder.create().texOffs(8, 0).addBox(-3.5F, -4.5F, -2, 7, 9, 4), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		projectile.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setVisible(boolean kernel, boolean butter) {
		this.kernel.visible = kernel;
		this.butter.visible = butter;
	}
}