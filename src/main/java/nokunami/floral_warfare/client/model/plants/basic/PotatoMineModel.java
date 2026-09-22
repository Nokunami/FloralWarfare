package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.PotatoMineAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class PotatoMineModel<T extends PotatoMine> extends FWHierarchicalModel<T> implements HeadedModel {
	private final ModelPart bone;
	private final ModelPart dirtPatch;
	private final ModelPart frontLeftPatch;
	private final ModelPart frontRightPatch;
	private final ModelPart backLeftPatch;
	private final ModelPart backRightPatch;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart detectorStem;
	private final ModelPart detectorBulb;

	public PotatoMineModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		dirtPatch = bone.getChild("dirtPatch");
		frontLeftPatch = dirtPatch.getChild("frontLeftPatch");
		frontRightPatch = dirtPatch.getChild("frontRightPatch");
		backLeftPatch = dirtPatch.getChild("backLeftPatch");
		backRightPatch = dirtPatch.getChild("backRightPatch");
		body = bone.getChild("body");
		head = body.getChild("head");
		headBlink = head.getChild("headBlink");
		detectorStem = body.getChild("detectorStem");
		detectorBulb = detectorStem.getChild("detectorBulb");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition dirtPatch = bone.addOrReplaceChild("dirtPatch", CubeListBuilder.create(), PartPose.ZERO);

		dirtPatch.addOrReplaceChild("frontLeftPatch", CubeListBuilder.create().texOffs(0, 32).addBox(-2, -1, -6.5F, 2, 2, 2)
				.texOffs(0, 36).addBox(0, -0.5F, -6, 2, 1, 1)
				.texOffs(0, 38).addBox(1.5F, -0.75F, -6.25F, 5, 2, 4)
				.texOffs(0, 44).addBox(4, -1, -3, 2, 1, 3), PartPose.ZERO);
		dirtPatch.addOrReplaceChild("frontRightPatch", CubeListBuilder.create().texOffs(18, 32).addBox(1.5F, -0.75F, -6.25F, 5, 2, 4)
				.texOffs(18, 38).addBox(1, -1.75F, -3, 2, 2, 5), PartPose.offset(-7.25F, 0, 0));
		dirtPatch.addOrReplaceChild("backLeftPatch", CubeListBuilder.create().texOffs(0, 48).addBox(2.5F, -1.75F, 0, 4, 2, 4)
				.texOffs(0, 54).addBox(4, -1, 4, 2, 1, 2)
				.texOffs(0, 57).addBox(-0.5F, -1.75F, 4.5F, 5, 2, 2), PartPose.ZERO);
		dirtPatch.addOrReplaceChild("backRightPatch", CubeListBuilder.create().texOffs(16, 48).addBox(-2.25F, -1, 5, 2, 1, 1)
				.texOffs(16, 50).addBox(-6.75F, -1.5F, 1.5F, 5, 2, 5), PartPose.ZERO);

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.5F, 0, -0.0436F, 0, 0));
		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -5, -5, 10, 6, 10), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 16).addBox(-5, -5, -5, 10, 6, 10), PartPose.ZERO);
		PartDefinition detectorStem = body.addOrReplaceChild("detectorStem", CubeListBuilder.create().texOffs(40, 6).addBox(-1, -9, -1, 2, 5, 2), PartPose.ZERO);
		detectorStem.addOrReplaceChild("detectorBulb", CubeListBuilder.create().texOffs(40, 0).addBox(-1.5F, -3, -1.5F, 3, 3, 3), PartPose.offset(0, -8, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
//        detectorRed.visible = entity.detectorTick > 0.5F;
		body.xRot += headPitch * ((float)Math.PI / 180F);
		body.yRot += netHeadYaw * ((float)Math.PI / 180F);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.idleAnim, PotatoMineAnimation.idle, ageInTicks);
		if (entity.isPrimed()) animate(entity.actionAnim, PotatoMineAnimation.primed, ageInTicks);
		else applyStatic(PotatoMineAnimation.priming);
		animate(entity.spawnAnim, PotatoMineAnimation.spawnAlt, ageInTicks);
	}

	@Override public @NotNull ModelPart getHead() { return bone; }

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }
}