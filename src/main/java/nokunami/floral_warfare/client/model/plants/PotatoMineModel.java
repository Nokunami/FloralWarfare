package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.PotatoMineAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class PotatoMineModel<T extends PotatoMine> extends FWHierarchicalModel<T> implements HeadedModel {
	private final ModelPart bone;
	private final ModelPart dirtPatch;
	private final ModelPart frontPatch;
	private final ModelPart rightPatch;
	private final ModelPart backPatch;
	private final ModelPart leftPatch;
	private final ModelPart potatoMine;
	private final ModelPart detectorStem;
	private final ModelPart detectorGray;
	private final ModelPart detectorRed;

	public PotatoMineModel(ModelPart root) {
		bone = root.getChild("bone");
		dirtPatch = bone.getChild("dirtPatch");
		frontPatch = dirtPatch.getChild("frontPatch");
		rightPatch = dirtPatch.getChild("rightPatch");
		backPatch = dirtPatch.getChild("backPatch");
		leftPatch = dirtPatch.getChild("leftPatch");
		potatoMine = bone.getChild("potatoMine");
		detectorStem = potatoMine.getChild("detectorStem");
		detectorGray = detectorStem.getChild("detectorGray");
		detectorRed = detectorStem.getChild("detectorRed");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition dirtPatch = bone.addOrReplaceChild("dirtPatch", CubeListBuilder.create(), PartPose.ZERO);

		dirtPatch.addOrReplaceChild("frontPatch", CubeListBuilder.create()
				.texOffs(0, 32).addBox(3.0F, -0.25F, -5.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 32).addBox(1.0F, -0.5F, -6.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(6, 32).addBox(0.0F, -0.25F, -5.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(8, 32).addBox(-2.0F, -0.5F, -6.25F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(16, 32).addBox(-4.0F, -0.5F, -5.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(22, 32).addBox(-4.75F, -0.25F, -5.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(26, 32).addBox(-0.75F, -2.5F, -1.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(29, 32).addBox(-0.25F, -2.0F, -1.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

		dirtPatch.addOrReplaceChild("rightPatch", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-5.75F, -0.75F, -4.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(8, 35).addBox(-5.75F, -0.25F, -2.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(14, 35).addBox(-5.25F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(16, 35).addBox(-6.0F, -0.75F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(24, 35).addBox(-6.25F, -0.5F, 2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(30, 35).addBox(-5.25F, -0.75F, 3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

		dirtPatch.addOrReplaceChild("backPatch", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-5.5F, -0.25F, 3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(6, 38).addBox(-3.5F, -0.5F, 4.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(8, 38).addBox(-2.5F, -1.0F, 4.25F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(14, 38).addBox(-0.5F, -0.75F, 4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(14, 38).addBox(0.5F, -0.5F, 4.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(16, 38).addBox(1.25F, -1.0F, 4.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(24, 38).addBox(2.75F, -0.75F, 3.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(32, 38).addBox(-1.25F, -1.75F, -0.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

		dirtPatch.addOrReplaceChild("leftPatch", CubeListBuilder.create()
				.texOffs(0, 41).addBox(3.75F, -1.0F, 2.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(8, 41).addBox(4.25F, -0.75F, 0.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(14, 41).addBox(4.25F, -0.5F, -0.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(16, 41).addBox(4.0F, -0.25F, -2.25F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(25, 41).addBox(4.0F, -0.75F, -4.25F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
		PartDefinition potatoMine = bone.addOrReplaceChild("potatoMine", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.0F, -4.5F, 9.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition detectorStem = potatoMine.addOrReplaceChild("detectorStem", CubeListBuilder.create().texOffs(0, 18).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
		detectorStem.addOrReplaceChild("detectorGray", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));
		detectorStem.addOrReplaceChild("detectorRed", CubeListBuilder.create().texOffs(8, 14).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        detectorRed.visible = entity.detectorTick > 0.5F;

        animate(entity.idleAnim, PotatoMineAnimation.idle, ageInTicks);
        if (entity.isPrimed())
            animate(entity.actionAnim1, PotatoMineAnimation.primed, ageInTicks);
        else applyStatic(PotatoMineAnimation.priming);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override public @NotNull ModelPart root() { return bone; }

	@Override public @NotNull ModelPart getHead() { return bone; }

	@Override
	public void resetPosRot(float partialTicks, T entity) {
		setBone(bone);
		setZero(dirtPatch);
		setZero(frontPatch);
		setZero(rightPatch);
		setZero(backPatch);
		setZero(leftPatch);
		setPart(potatoMine).rot(-0.2182, 0, 0);
		setZero(detectorStem);
		setPart(detectorGray).pos(0, -7, 0);
		setPart(detectorRed).pos(0, -7, 0);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();


	}
}