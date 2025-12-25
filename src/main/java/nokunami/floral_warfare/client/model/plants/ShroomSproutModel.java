package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.6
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
import nokunami.floral_warfare.client.animations.ShroomSproutAnimation;
import nokunami.floral_warfare.common.entity.living.plants.sprout.Sprout;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setBone;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class ShroomSproutModel<T extends Sprout> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart dirt;
	private final ModelPart stem;
	private final ModelPart cap;

	public ShroomSproutModel(ModelPart root) {
		bone = root.getChild("bone");
		dirt = bone.getChild("dirt");
		stem = bone.getChild("stem");
		cap = stem.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition dirt = bone.addOrReplaceChild("dirt", CubeListBuilder.create().texOffs(4, 5).addBox(-2.25F, -0.75F, -1.5F, 2, 2, 2, noDeform)
		.texOffs(20, 5).addBox(-1.75F, -1, 0, 2, 2, 2, noDeform)
		.texOffs(12, 5).addBox(-0.5F, -0.5F, -1, 2, 2, 2, noDeform), PartPose.offset(0.5F, 0, 0));

		PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 5).addBox(-0.5F, -6, -0.5F, 1, 6, 1, noDeform), PartPose.offset(0, 2, 0));
        stem.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -8, -1, 2, 3, 2, noDeform), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        setBone(bone);
        setPart(dirt).pos(0.5, 0, 0);
        setPart(stem).pos(0, 2, 0);
        setPart(cap).zero();

        animate(entity.idleAnim, ShroomSproutAnimation.idle, ageInTicks, 0.25F);
        animate(entity.actionAnim1, ShroomSproutAnimation.growthStage0, ageInTicks);
        animate(entity.actionAnim2, ShroomSproutAnimation.grow, ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return bone;
    }
}