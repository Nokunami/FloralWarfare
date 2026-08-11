package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.client.animations.entity.GloomShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.GloomShroom;

import java.util.List;

public class GloomShroomModel<T extends GloomShroom> extends AbstractShroomModel<T> {
	private final ModelPart head;
	private final ModelPart cap;
	private final ModelPart headBlink;
	private final ModelPart headAlt;
	private final ModelPart barrels;
	private final ModelPart group1;
	private final ModelPart frontBarrel;
	private final ModelPart leftLeftBarrel;
	private final ModelPart backBarrel;
	private final ModelPart rightBarrel;
	private final ModelPart group2;
	private final ModelPart leftFrontBarrel;
	private final ModelPart leftBackBarrel;
	private final ModelPart rightBackBarrel;
	private final ModelPart rightFrontBarrel;

	public GloomShroomModel(ModelPart root) {
		super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
		headBlink = cap.getChild("headBlink");
		headAlt = cap.getChild("headAlt");
		barrels = cap.getChild("barrels");
		group1 = barrels.getChild("group1");
		frontBarrel = group1.getChild("frontBarrel");
		leftLeftBarrel = group1.getChild("leftLeftBarrel");
		backBarrel = group1.getChild("backBarrel");
		rightBarrel = group1.getChild("rightBarrel");
		group2 = barrels.getChild("group2");
		leftFrontBarrel = group2.getChild("leftFrontBarrel");
		leftBackBarrel = group2.getChild("leftBackBarrel");
		rightBackBarrel = group2.getChild("rightBackBarrel");
		rightFrontBarrel = group2.getChild("rightFrontBarrel");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 0).addBox(-5, -5, -5, 10, 5, 10), PartPose.ZERO);
		PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -6, -6, 12, 6, 12), PartPose.offsetAndRotation(0, -3.75F, 0, 0.1745F, 0, 0));
		cap.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 18).addBox(-6, -6, -6, 12, 6, 12), PartPose.ZERO);
		cap.addOrReplaceChild("headAlt", CubeListBuilder.create().texOffs(0, 36).addBox(-6, -6, -6, 12, 6, 12), PartPose.ZERO);

		PartDefinition barrels = cap.addOrReplaceChild("barrels", CubeListBuilder.create(), PartPose.offset(0, -3, 0));

		PartDefinition group1 = barrels.addOrReplaceChild("group1", CubeListBuilder.create(), PartPose.ZERO);
		group1.addOrReplaceChild("frontBarrel", CubeListBuilder.create().texOffs(0, 54).addBox(-2, -2, -2.75F, 4, 4, 4), PartPose.offset(0, 0, -6));
		group1.addOrReplaceChild("leftLeftBarrel", CubeListBuilder.create().texOffs(16, 54).addBox(-2, -2, -2.75F, 4, 4, 4), PartPose.offsetAndRotation(6, 0, 0, 0, -1.5708F, 0));
		group1.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(32, 54).addBox(-2, -2, -2.75F, 4, 4, 4), PartPose.offsetAndRotation(0, 0, 6, 0, 3.1416F, 0));
		group1.addOrReplaceChild("rightBarrel", CubeListBuilder.create().texOffs(48, 54).addBox(-2, -2, -2.75F, 4, 4, 4), PartPose.offsetAndRotation(-6, 0, 0, 0, 1.5708F, 0));

		PartDefinition group2 = barrels.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, 0, -0.7854F, 0));
		group2.addOrReplaceChild("leftFrontBarrel", CubeListBuilder.create().texOffs(0, 62).addBox(-2, -2, -2, 4, 4, 4), PartPose.offset(0, 0, -7.5F));
		group2.addOrReplaceChild("leftBackBarrel", CubeListBuilder.create().texOffs(16, 62).addBox(-2, -2, -2, 4, 4, 4), PartPose.offsetAndRotation(7.5F, 0, 0, 0, -1.5708F, 0));
		group2.addOrReplaceChild("rightBackBarrel", CubeListBuilder.create().texOffs(32, 62).addBox(-2, -2, -2, 4, 4, 4), PartPose.offsetAndRotation(0, 0, 7.5F, 0, 3.1416F, 0));
		group2.addOrReplaceChild("rightFrontBarrel", CubeListBuilder.create().texOffs(48, 62).addBox(-2, -2, -2, 4, 4, 4), PartPose.offsetAndRotation(-7.5F, 0, 0, 0, 1.5708F, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.canPerformActions()) {
			bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
			bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, GloomShroomAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, GloomShroomAnimation.idle, ageInTicks, i);
		animate(entity.dyingAnim, GloomShroomAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, GloomShroomAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, GloomShroomAnimation.shoot, ageInTicks, i);
		animate(entity.sleepStartAnim, GloomShroomAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, GloomShroomAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, GloomShroomAnimation.sleepIdle, ageInTicks);
	}

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		headAlt.visible = entity.getActionState().is(ActionState.POST_ACTION) && entity.canPerformActions();
	}
}