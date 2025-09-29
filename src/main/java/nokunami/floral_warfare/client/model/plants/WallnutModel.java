package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

public class WallnutModel<T extends WallNut> extends EntityModel<T> {
	private final ModelPart bone;
	private final ModelPart bone2;

	public WallnutModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.bone2 = this.bone.getChild("bone2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -8.0F, -4.0F, 12.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-6.0F, -8.0F, -4.1F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 24).addBox(-5.0F, -7.0F, -3.0F, 10.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        ModelHelper.setDefaults(this.bone, 0, 24, 0);
        ModelHelper.setDefaults(this.bone2, 0, -8, 0);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}