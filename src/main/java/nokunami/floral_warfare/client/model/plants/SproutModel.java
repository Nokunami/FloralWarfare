package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.SproutAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.sprout.Sprout;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class SproutModel<T extends Sprout> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart dirt;
	private final ModelPart stem;
	private final ModelPart petals;
	private final ModelPart petal1;
	private final ModelPart petal2;
	private final ModelPart petal3;

	public SproutModel(ModelPart root) {
		bone = root.getChild("bone");
		dirt = bone.getChild("dirt");
		stem = bone.getChild("stem");
		petals = stem.getChild("petals");
		petal1 = petals.getChild("petal1");
		petal2 = petals.getChild("petal2");
		petal3 = petals.getChild("petal3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		bone.addOrReplaceChild("dirt", CubeListBuilder.create()
                .texOffs(4, 4).addBox(-2.25F, -0.75F, -1.5F, 2, 2, 2, noDeform)
                .texOffs(20, 4).addBox(-1.75F, -1, 0, 2, 2, 2, noDeform)
                .texOffs(12, 4).addBox(-0.5F, -0.5F, -1, 2, 2, 2, noDeform),
                PartPose.offset(0.5F, 0, 0));

		PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create()
                .texOffs(0, 4).addBox(-0.5F, -6, -0.5F, 1, 6, 1, noDeform),
                PartPose.offset(0, 0, 0));

		PartDefinition petals = stem.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(0, 0, 0));

		petals.addOrReplaceChild("petal1", CubeListBuilder.create()
                .texOffs(10, 0).addBox(-1, -1, -3.25F, 2, 1, 3, noDeform),
                PartPose.offsetAndRotation(0, -6, 0, 0.3927F, 0, 0));

		petals.addOrReplaceChild("petal2", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1, -1, -3.25F, 2, 1, 3, noDeform),
                PartPose.offsetAndRotation(0, -6, 0, -2.7489F, -1.0472F, 3.1416F));

		petals.addOrReplaceChild("petal3", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1, -1, -3.25F, 2, 1, 3, noDeform),
                PartPose.offsetAndRotation(0, -6, 0, -2.7489F, 1.0472F, 3.1416F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        FWModelUtils.defaultPos(bone, 0, 24, 0);
        FWModelUtils.defaultPos(dirt, 0.5, 0, 0);
        FWModelUtils.setDefaults(stem);
        FWModelUtils.setDefaults(petals);
        FWModelUtils.setDefaults(petal1, 0, -6, 0, 0.3927, 0, 0);
        FWModelUtils.setDefaults(petal2, 0, -6, 0, -2.7489F, -1.0472, 3.1416);
        FWModelUtils.setDefaults(petal3, 0, -6, 0, -2.7489F, 1.0472, 3.1416);

        animate(entity.idleAnim, SproutAnimation.idle, ageInTicks, 0.25F);
        animate(entity.actionAnim1, SproutAnimation.growthStage0, ageInTicks);
        animate(entity.actionAnim2, SproutAnimation.grow, ageInTicks);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return bone;
    }
}