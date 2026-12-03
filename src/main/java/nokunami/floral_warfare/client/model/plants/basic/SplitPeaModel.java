package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.SplitPeaAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.SplitPea;

import static nokunami.floral_warfare.client.model.FWModelUtils.setupPartHead;
import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class SplitPeaModel<T extends SplitPea> extends AbstractPeashooterModel<T> {
	private final ModelPart backHeadJoint;
	private final ModelPart backHead;
	private final ModelPart backHeadBlink;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart backBarrel;
	private final ModelPart backBarrelTrim;

	public SplitPeaModel(ModelPart root) {
        super(root);
//		backHead = backLeaf.getChild("backHead");
//		eyeBrows = backHead.getChild("eyeBrows");
//		leftBrow = eyeBrows.getChild("leftBrow");
//		rightBrow = eyeBrows.getChild("rightBrow");
//		backBarrel = backHead.getChild("backBarrel");
//		backBarrelTrim = backBarrel.getChild("backBarrelTrim");
		backHeadJoint = neckBase.getChild("backHeadJoint");
		backHead = backHeadJoint.getChild("backHead");
		backHeadBlink = backHead.getChild("backHeadBlink");
		eyeBrows = backHead.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		backBarrel = backHead.getChild("backBarrel");
		backBarrelTrim = backBarrel.getChild("backBarrelTrim");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("neckBase").getChild("head").getChild("backLeaf");
//		PartDefinition backHead = backLeaf.addOrReplaceChild("backHead", CubeListBuilder.create().texOffs(0, 32).addBox(-2.5F, -2.5F, 0, 5, 5, 6), PartPose.offset(0, -2, 4));
//		PartDefinition eyeBrows = backHead.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -0.5F, 6));
//		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 43).addBox(-1.75F, -1, -2.75F, 2, 1, 3), PartPose.offset(2.5F, 0, 0));
//		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 43).addBox(-0.25F, -1, -2.75F, 2, 1, 3), PartPose.offset(-2.5F, 0, 0));
//		PartDefinition backBarrel = backHead.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(16, 32).addBox(-1.5F, -1.5F, 0, 3, 3, 2), PartPose.offset(0, 0.75F, 5.5F));
//		backBarrel.addOrReplaceChild("backBarrelTrim", CubeListBuilder.create().texOffs(26, 32).addBox(-2.5F, -2.5F, -1, 4, 4, 2), PartPose.offset(0.5F, 0.5F, 2.5F));

		PartDefinition neckBase = getPart(partdefinition).neckBase();
		PartDefinition backHeadJoint = neckBase.addOrReplaceChild("backHeadJoint", CubeListBuilder.create(), PartPose.offset(0, -1, 0));

		PartDefinition backHead = backHeadJoint.addOrReplaceChild("backHead", CubeListBuilder.create().texOffs(0, 34).addBox(-2.5F, -2.5F, -6, 5, 5, 6), PartPose.offsetAndRotation(0, -2.25F, 3.5F, 0, 3.1416F, 0));
		backHead.addOrReplaceChild("backHeadBlink", CubeListBuilder.create().texOffs(0, 45).addBox(-2.5F, -2.5F, -6, 5, 5, 6), PartPose.offset(0, 0, 0));

		PartDefinition eyeBrows = backHead.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, 0, 0));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 56).addBox(-1.75F, -1, -0.25F, 2, 1, 3), PartPose.offset(2.5F, -0.5F, -6));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 56).addBox(-0.25F, -1, -0.25F, 2, 1, 3), PartPose.offset(-2.5F, -0.5F, -6));
		
		PartDefinition backBarrel = backHead.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, 0.75F, -5.5F));
		backBarrel.addOrReplaceChild("backBarrelTrim", CubeListBuilder.create().texOffs(26, 34).addBox(-2, -2, -2, 4, 4, 2), PartPose.offset(0, 0, -1.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		var split = entity.getHeads(0);
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, SplitPeaAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, SplitPeaAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, SplitPeaAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, SplitPeaAnimation.revive, ageInTicks);
		animate(entity.actionAnim, AbstractPeashooterAnimation.shoot, ageInTicks, i);
		if (split != null)
			animate(split.actionAnim, SplitPeaAnimation.backShoot, ageInTicks, i);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		var split = entity.getHeads(0);
		if (split != null) setupPartHead(entity, backHead, split, properties.partialTick(), false);
	}

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		var split = entity.getHeads(0);
		backHeadBlink.visible = split == null || split.isBlinking();
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof SplitPeaModel<?> peaModel) {
			backHeadJoint.visible = peaModel.backHeadJoint.visible;
			backHead.visible = peaModel.backHead.visible;
			backHeadBlink.visible = peaModel.backHeadBlink.visible;
			eyeBrows.visible = peaModel.eyeBrows.visible;
			leftBrow.visible = peaModel.leftBrow.visible;
			rightBrow.visible = peaModel.rightBrow.visible;
			backBarrel.visible = peaModel.backBarrel.visible;
			backBarrelTrim.visible = peaModel.backBarrelTrim.visible;
		}
	}
}