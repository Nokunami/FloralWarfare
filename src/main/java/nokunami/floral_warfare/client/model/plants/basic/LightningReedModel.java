package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BabyLightningReedAnimation;
import nokunami.floral_warfare.client.animations.entity.LightningReedAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;

import java.util.List;

import static nokunami.floral_warfare.api.util.ModelPartUtils.deformCube;
import static nokunami.floral_warfare.client.model.FWModelUtils.setValue;

public class LightningReedModel<T extends LightningReed> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart head;
	private final ModelPart headBlink;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart baseLeaves1;

	public LightningReedModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		stem = stemBase.getChild("stem");
		head = stem.getChild("head");
		headBlink = head.getChild("headBlink");
		leaf1 = stemBase.getChild("leaf1");
		leaf2 = stemBase.getChild("leaf2");
		baseLeaves1 = stemBase.getChild("baseLeaves1");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(56, 12).addBox(-1, -1, -1, 2, 1, 2), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.ZERO);
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(52, 19).addBox(0, -8, -3, 0, 8, 6), PartPose.ZERO);

		PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -8, -1.5F, 3, 8, 3)
				.texOffs(12, 0).addBox(-1.5F, -7, -1.5F, 3, 6, 3, deformCube(0.25F))
				.texOffs(0, 22).addBox(-0.5F, -10, -0.5F, 1, 2, 1), PartPose.offset(0, -8, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -8, -1.5F, 3, 8, 3), PartPose.ZERO);

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(50, 0).addBox(-1.5F, 0, -4, 3, 2, 4), PartPose.offsetAndRotation(1, 0, 0, -1.2654F, -1.5708F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(50, 6).addBox(-1.5F, 0, -4, 3, 2, 4), PartPose.offsetAndRotation(-1, 0, 0, -1.2654F, 1.5708F, 0));

		PartDefinition baseLeaves1 = stemBase.addOrReplaceChild("baseLeaves1", CubeListBuilder.create(), PartPose.ZERO);
		baseLeaves1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 15).addBox(-4.5F, -5, 0, 9, 5, 0), PartPose.rotation(0, 0.9163F, 0));
		baseLeaves1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 20).addBox(-4.5F, -5, 0, 9, 5, 0), PartPose.rotation(0, -0.9163F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		head.xRot += headPitch * Mth.DEG_TO_RAD;
//		head.yRot += netHeadYaw * ((float)Math.PI / 180F);
		head.yRot = setValue(head.yRot, netHeadYaw * Mth.DEG_TO_RAD, invert);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, LightningReedAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, LightningReedAnimation.idle, ageInTicks, i);
		animate(entity.sitAnim, entity.isBaby() ? BabyLightningReedAnimation.sit : LightningReedAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, entity.isBaby() ? BabyLightningReedAnimation.unsit : LightningReedAnimation.unsit, ageInTicks);
		animate(entity.dyingAnim, entity.isBaby() ? BabyLightningReedAnimation.deadOrDown : LightningReedAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, entity.isBaby() ? BabyLightningReedAnimation.revive : LightningReedAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, LightningReedAnimation.zap, ageInTicks, i);
	}

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink); }

//	public void setupInvertedAnim(@NotNull T entity, FWModelProperties properties, float netHeadYaw, float headPitch) {
//		root().getAllParts().forEach(ModelPart::resetPose);
//
//		head.xRot += headPitch * ((float)Math.PI / 180F);
//		head.yRot -= netHeadYaw * ((float)Math.PI / 180F);
//		var ageInTicks = properties.ageInTicks();
//
//		float i = (float) entity.getActionSpeed();
//		animate(entity.spawnAnim, LightningReedAnimation.spawn, ageInTicks, i);
//		animate(entity.idleAnim, LightningReedAnimation.idle, ageInTicks, i);
//		animate(entity.sitAnim, entity.isBaby() ? BabyLightningReedAnimation.sit : LightningReedAnimation.sit, ageInTicks, i);
//		animate(entity.unSitAnim, entity.isBaby() ? BabyLightningReedAnimation.unsit : LightningReedAnimation.unsit, ageInTicks, i);
//		animate(entity.dyingAnim, entity.isBaby() ? BabyLightningReedAnimation.deadOrDown : LightningReedAnimation.deadOrDown, ageInTicks, i);
//		animate(entity.reviveAnim, entity.isBaby() ? BabyLightningReedAnimation.revive : LightningReedAnimation.revive, ageInTicks, i);
//		animate(entity.actionAnim1, LightningReedAnimation.zap, ageInTicks, i);
//	}
}