package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.SolarPeaAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class SolarPeaModel<T extends SolarPea> extends AbstractPeashooterModel<T> {
	protected final ModelPart backLeaf1;
	protected final ModelPart headHalo;
	protected final ModelPart haloBig;
	protected final ModelPart haloSmall;
	protected final ModelPart leftHalo;
	protected final ModelPart haloBig2;
	protected final ModelPart haloSmall2;
	protected final ModelPart rightHalo;
	protected final ModelPart haloBig3;
	protected final ModelPart haloSmall3;

	public SolarPeaModel(ModelPart root) {
		super(root);
		backLeaf1 = backLeaf.getChild("backLeaf1");
		headHalo = backLeaf.getChild("headHalo");
		haloBig = headHalo.getChild("haloBig");
		haloSmall = headHalo.getChild("haloSmall");
		leftHalo = backLeaf.getChild("leftHalo");
		haloBig2 = leftHalo.getChild("haloBig2");
		haloSmall2 = leftHalo.getChild("haloSmall2");
		rightHalo = backLeaf.getChild("rightHalo");
		haloBig3 = rightHalo.getChild("haloBig3");
		haloSmall3 = rightHalo.getChild("haloSmall3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition backLeaf = getPart(partdefinition).backLeaf();
		backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4), PartPose.offsetAndRotation(0, -4, 4, 0.3491F, 0, 0));

		PartDefinition headHalo = backLeaf.addOrReplaceChild("headHalo", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -5.5F, 5, 0.3927F, 0, 0));
		headHalo.addOrReplaceChild("haloBig", CubeListBuilder.create().texOffs(0, 34).addBox(-5.5F, -5.5F, 0, 11, 11, 0), PartPose.offset(0, 0, 0));
		headHalo.addOrReplaceChild("haloSmall", CubeListBuilder.create().texOffs(0, 45).addBox(-4.5F, -4.5F, 0, 9, 9, 0), PartPose.offsetAndRotation(0, 0, 2, 0, 0, -0.7854F));

		PartDefinition leftHalo = backLeaf.addOrReplaceChild("leftHalo", CubeListBuilder.create(), PartPose.offsetAndRotation(5, 1.5F, 4, 0, 1.1345F, 0.6109F));
		leftHalo.addOrReplaceChild("haloBig2", CubeListBuilder.create().texOffs(0, 34).addBox(-5.5F, -5.5F, 0, 11, 11, 0), PartPose.offset(0, 0, 0));
		leftHalo.addOrReplaceChild("haloSmall2", CubeListBuilder.create().texOffs(0, 45).addBox(-4.5F, -4.5F, 0, 9, 9, 0), PartPose.offsetAndRotation(0, 0, 2, 0, 0, -0.7854F));

		PartDefinition rightHalo = backLeaf.addOrReplaceChild("rightHalo", CubeListBuilder.create(), PartPose.offsetAndRotation(-5, 1.5F, 4, 0, -1.1345F, -0.6109F));
		rightHalo.addOrReplaceChild("haloBig3", CubeListBuilder.create().texOffs(0, 34).addBox(-5.5F, -5.5F, 0, 11, 11, 0), PartPose.offset(0, 0, 0));
		rightHalo.addOrReplaceChild("haloSmall3", CubeListBuilder.create().texOffs(0, 45).addBox(-4.5F, -4.5F, 0, 9, 9, 0), PartPose.offsetAndRotation(0, 0, 2, 0, 0, -0.7854F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
		animate(entity.spawnAnim, SolarPeaAnimation.spawnUnique, ageInTicks);
		animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks, i);
		animate(entity.idleAnim, SolarPeaAnimation.idleHalo, ageInTicks, i);
		animate(entity.leafAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, SolarPeaAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, SolarPeaAnimation.revive, ageInTicks);
		animate(entity.actionAnim, entity.isLobbingMode() ? SolarPeaAnimation.lob : SolarPeaAnimation.shoot, ageInTicks, i);
		animate(entity.hideHalosAnim, SolarPeaAnimation.hideHalos, ageInTicks);
		animate(entity.revealHalosAnim, SolarPeaAnimation.showHalos, ageInTicks);
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof SolarPeaModel<?> peaModel) {
			backLeaf1.visible = peaModel.backLeaf1.visible;
			headHalo.visible = peaModel.headHalo.visible;
			haloBig.visible = peaModel.haloBig.visible;
			haloSmall.visible = peaModel.haloSmall.visible;
			leftHalo.visible = peaModel.leftHalo.visible;
			haloBig2.visible = peaModel.haloBig2.visible;
			haloSmall2.visible = peaModel.haloSmall2.visible;
			rightHalo.visible = peaModel.rightHalo.visible;
			haloBig3.visible = peaModel.haloBig3.visible;
			haloSmall3.visible = peaModel.haloSmall3.visible;
		}
	}
}