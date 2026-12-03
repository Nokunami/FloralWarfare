package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.GhostPepperAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;

import java.util.List;

import static nokunami.floral_warfare.client.model.FWModelUtils.setValue;

public class GhostPepperModel<T extends GhostPepper> extends FWHierarchicalModel<T> {
	protected final ModelPart bone;
	protected final ModelPart stemBase;
	protected final ModelPart headBase;
	protected final ModelPart stemBaseLeave;
	protected final ModelPart stem;
	protected final ModelPart stemTip;
	protected final ModelPart stemLeaves;
	protected final ModelPart stemLeaf1;
	protected final ModelPart stemLeaf11;
	protected final ModelPart stemLeaf2;
	protected final ModelPart stemLeaf21;
	protected final ModelPart stemLeaf3;
	protected final ModelPart stemLeaf31;
	protected final ModelPart stemLeaf4;
	protected final ModelPart stemLeaf41;
	protected final ModelPart head;
	protected final ModelPart headPart;
	protected final ModelPart headBlink;
	protected final ModelPart headOutline;
	protected final ModelPart cloth;
	protected final ModelPart clothPart;
	protected final ModelPart clothBlink;
	protected final ModelPart tail;
	protected final ModelPart tailOutline;
	protected final ModelPart tailSeg;
	protected final ModelPart tailSegOutline;
	protected final ModelPart tailSegTip;
	protected final ModelPart tailSegTipOutline;

	public GhostPepperModel(ModelPart root) {
		super(root, RenderType::entityTranslucent);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		headBase = stemBase.getChild("headBase");
		stemBaseLeave = headBase.getChild("stemBaseLeave");
		stem = stemBaseLeave.getChild("stem");
		stemTip = stem.getChild("stemTip");
		stemLeaves = stemBaseLeave.getChild("stemLeaves");
		stemLeaf1 = stemLeaves.getChild("stemLeaf1");
		stemLeaf11 = stemLeaf1.getChild("stemLeaf11");
		stemLeaf2 = stemLeaves.getChild("stemLeaf2");
		stemLeaf21 = stemLeaf2.getChild("stemLeaf21");
		stemLeaf3 = stemLeaves.getChild("stemLeaf3");
		stemLeaf31 = stemLeaf3.getChild("stemLeaf31");
		stemLeaf4 = stemLeaves.getChild("stemLeaf4");
		stemLeaf41 = stemLeaf4.getChild("stemLeaf41");
		head = headBase.getChild("head");
		headPart = head.getChild("headPart");
		headBlink = head.getChild("headBlink");
		headOutline = head.getChild("headOutline");
		cloth = headBase.getChild("cloth");
		clothPart = cloth.getChild("clothPart");
		clothBlink = cloth.getChild("clothBlink");
		tail = stemBase.getChild("tail");
		tailOutline = tail.getChild("tailOutline");
		tailSeg = tail.getChild("tailSeg");
		tailSegOutline = tailSeg.getChild("tailSegOutline");
		tailSegTip = tailSeg.getChild("tailSegTip");
		tailSegTipOutline = tailSegTip.getChild("tailSegTipOutline");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -7, 0));

		PartDefinition stemBaseLeave = headBase.addOrReplaceChild("stemBaseLeave", CubeListBuilder.create().texOffs(52, 59).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, -8.75F, 0));

		PartDefinition stem = stemBaseLeave.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(60, 53).addBox(-0.5F, -5, -0.5F, 1, 5, 1), PartPose.offset(0, -0.5F, 0));
		stem.addOrReplaceChild("stemTip", CubeListBuilder.create().texOffs(58, 51).addBox(-2, -0.5F, -0.5F, 2, 1, 1), PartPose.offset(-0.5F, -4.5F, 0));

		PartDefinition stemLeaves = stemBaseLeave.addOrReplaceChild("stemLeaves", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition stemLeaf1 = stemLeaves.addOrReplaceChild("stemLeaf1", CubeListBuilder.create().texOffs(0, 52).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(1.5F, -0.5F, -1.5F, -0.1745F, -0.7854F, 0));
		stemLeaf1.addOrReplaceChild("stemLeaf11", CubeListBuilder.create().texOffs(5, 56).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf2 = stemLeaves.addOrReplaceChild("stemLeaf2", CubeListBuilder.create().texOffs(14, 52).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(-1.5F, -0.5F, -1.5F, -0.1745F, 0.7854F, 0));
		stemLeaf2.addOrReplaceChild("stemLeaf21", CubeListBuilder.create().texOffs(19, 56).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf3 = stemLeaves.addOrReplaceChild("stemLeaf3", CubeListBuilder.create().texOffs(28, 52).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(1.5F, -0.5F, 1.5F, -0.1745F, -2.3562F, 0));
		stemLeaf3.addOrReplaceChild("stemLeaf31", CubeListBuilder.create().texOffs(33, 56).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));
		PartDefinition stemLeaf4 = stemLeaves.addOrReplaceChild("stemLeaf4", CubeListBuilder.create().texOffs(42, 52).addBox(-2, -1, -2, 4, 1, 3), PartPose.offsetAndRotation(-1.5F, -0.5F, 1.5F, -0.1745F, 2.3562F, 0));
		stemLeaf4.addOrReplaceChild("stemLeaf41", CubeListBuilder.create().texOffs(47, 56).addBox(-1.5F, 0, -3, 3, 0, 3), PartPose.offsetAndRotation(0, 0, -2, 0.3927F, 0, 0));

//		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -9, -3.5F, 7, 9, 7), PartPose.ZERO);
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
		head.addOrReplaceChild("headPart", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -9, -3.5F, 7, 9, 7), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 16).addBox(-3.5F, -9, -3.5F, 7, 9, 7), PartPose.ZERO);
		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(28, 0).addBox(-3.5F, -9, -3.5F, 7, 9, 7, new CubeDeformation(0.125F)), PartPose.ZERO);

//		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 34).addBox(-3.5F, -10, -3.5F, 7, 11, 7, new CubeDeformation(0.25F)), PartPose.offset(0, 1, 0));
		PartDefinition cloth = headBase.addOrReplaceChild("cloth", CubeListBuilder.create(), PartPose.offset(0, 1, 0));
		cloth.addOrReplaceChild("clothPart", CubeListBuilder.create().texOffs(0, 34).addBox(-3.5F, -10, -3.5F, 7, 11, 7, new CubeDeformation(0.25F)), PartPose.ZERO);
		cloth.addOrReplaceChild("clothBlink", CubeListBuilder.create().texOffs(28, 34).addBox(-3.5F, -10, -3.5F, 7, 11, 7, new CubeDeformation(0.25F)), PartPose.ZERO);

		PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(28, 16).addBox(-2.5F, -1, -2.5F, 5, 4, 5), PartPose.offsetAndRotation(0, -7, 0, 0.2618F, 0, 0));
		tail.addOrReplaceChild("tailOutline", CubeListBuilder.create().texOffs(28, 25).addBox(-2.5F, -1, -2.5F, 5, 4, 5, new CubeDeformation(0.125F)), PartPose.ZERO);
		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(48, 16).addBox(-1.5F, -1, -1.5F, 3, 4, 3), PartPose.offsetAndRotation(0, 3, 0, 0.6981F, 0, 0));
		tailSeg.addOrReplaceChild("tailSegOutline", CubeListBuilder.create().texOffs(48, 25).addBox(-1.5F, 0, -1.5F, 3, 4, 3, new CubeDeformation(0.125F)), PartPose.offset(0, -1, 0));
		PartDefinition tailSegTip = tailSeg.addOrReplaceChild("tailSegTip", CubeListBuilder.create().texOffs(60, 16).addBox(-0.5F, 0, -0.5F, 1, 3, 1), PartPose.offsetAndRotation(0, 3, 0, 0.9599F, 0, 0));
		tailSegTip.addOrReplaceChild("tailSegTipOutline", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, 0, -0.5F, 1, 3, 1, new CubeDeformation(0.125F)), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		if (entity.getScareState() == 0) {
			headBase.xRot += headPitch * Mth.DEG_TO_RAD;
			headBase.yRot = setValue(headBase.yRot, netHeadYaw * Mth.DEG_TO_RAD, invert);

			tail.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.75F;
			tail.yRot = setValue(tail.yRot, (netHeadYaw * -Mth.DEG_TO_RAD) * 0.25F, invert);

			tailSeg.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.5F;
			tailSeg.yRot = setValue(tail.yRot, (netHeadYaw * -Mth.DEG_TO_RAD) * 0.5F, invert);

			tailSegTip.xRot += (headPitch * Mth.DEG_TO_RAD) * 0.25F;
			tailSegTip.yRot = setValue(tail.yRot, (netHeadYaw * -Mth.DEG_TO_RAD) * 0.75F, invert);
		}
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.spawnAnim, GhostPepperAnimation.spawn, ageInTicks);
		animate(entity.actionAnim, GhostPepperAnimation.initateSpook, ageInTicks);
		animate(entity.spookIdleAnim, GhostPepperAnimation.spookIdle, ageInTicks);
		animate(entity.stopSpookAnim, GhostPepperAnimation.stopSpook, ageInTicks);
		animate(entity.sitAnim, GhostPepperAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, GhostPepperAnimation.unsit, ageInTicks);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

//		float f = entity.getIdleAgeTick(partialTick) * 0.125F;
		float f = ageInTicks * 0.125F;
		float v = 1 - entity.getIdleTick(partialTick);
		float limit = 0.25F;
		float limit2 = -limit;

		float c1 = Mth.cos(f) * v;
		float c11 = limit + Math.min(limit2, c1);
		float c1p = Mth.cos(f + (float) Math.PI) * v;
		float c11p = limit + Math.min(limit2, c1p);

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
		leafSwing *= 0.8F;

		float s1 = Mth.cos(leafSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float brsm = Math.min(0.5F, 3 * bodyRotAmount);

		float b1 = Mth.cos(bodyRot) * brsm;
		float b11 = Math.min(0, b1);
		float b1p = Mth.cos(bodyRot + Mth.PI) * brsm;
		float b11p = Math.min(0, b1p);

		if (entity.getScareState() == 0) {
			stemBase.y += c1 * 0.75F;

			tail.xRot += c1 * 0.25F;
			tailSeg.xRot += c1 * 0.125F;
		}
	}

	@Override public List<ModelPart> blinkParts() { return ImmutableList.of(headBlink, clothBlink); }

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		headPart.visible = !headBlink.visible || entity.getScareState() == 2;
		clothPart.visible = !clothBlink.visible || entity.getScareState() == 2;
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof GhostPepperModel<?> ghostPepperModel) {
			bone.visible = ghostPepperModel.bone.visible;
			stemBase.visible = ghostPepperModel.stemBase.visible;
			headBase.visible = ghostPepperModel.headBase.visible;
			stemBaseLeave.visible = ghostPepperModel.stemBaseLeave.visible;
			stem.visible = ghostPepperModel.stem.visible;
			stemTip.visible = ghostPepperModel.stemTip.visible;
			stemLeaves.visible = ghostPepperModel.stemLeaves.visible;
			stemLeaf1.visible = ghostPepperModel.stemLeaf1.visible;
			stemLeaf11.visible = ghostPepperModel.stemLeaf11.visible;
			stemLeaf2.visible = ghostPepperModel.stemLeaf2.visible;
			stemLeaf21.visible = ghostPepperModel.stemLeaf21.visible;
			stemLeaf3.visible = ghostPepperModel.stemLeaf3.visible;
			stemLeaf31.visible = ghostPepperModel.stemLeaf31.visible;
			stemLeaf4.visible = ghostPepperModel.stemLeaf4.visible;
			stemLeaf41.visible = ghostPepperModel.stemLeaf41.visible;
			head.visible = ghostPepperModel.head.visible;
			headPart.visible = ghostPepperModel.headPart.visible;
			headBlink.visible = ghostPepperModel.headBlink.visible;
			headOutline.visible = ghostPepperModel.headOutline.visible;
			cloth.visible = ghostPepperModel.cloth.visible;
			clothPart.visible = ghostPepperModel.clothPart.visible;
			clothBlink.visible = ghostPepperModel.clothBlink.visible;
			tail.visible = ghostPepperModel.tail.visible;
			tailOutline.visible = ghostPepperModel.tailOutline.visible;
			tailSeg.visible = ghostPepperModel.tailSeg.visible;
			tailSegOutline.visible = ghostPepperModel.tailSegOutline.visible;
			tailSegTip.visible = ghostPepperModel.tailSegTip.visible;
			tailSegTipOutline.visible = ghostPepperModel.tailSegTipOutline.visible;
		}
	}
}