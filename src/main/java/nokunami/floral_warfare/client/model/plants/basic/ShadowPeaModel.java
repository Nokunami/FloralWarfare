package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.ShadowPeaAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;

import static nokunami.floral_warfare.api.Easing.easeInExpo;
import static nokunami.floral_warfare.api.Easing.easeInOutExpo;
import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class ShadowPeaModel<T extends ShadowPea> extends AbstractPeashooterModel<T> {
	private final ModelPart shadowLeaf;
	private final ModelPart shadow;

	public ShadowPeaModel(ModelPart root) {
		super(root);
		shadowLeaf = backLeaf.getChild("shadowLeaf");
		shadow = bone.getChild("shadow");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();
		
		PartDefinition stemBase = getPart(partdefinition).stemBase();

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.2618F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2), PartPose.offset(0, 2, 0));

		stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0, -8, 0, 0.48F, 0, 0));
		PartDefinition head = getPart(partdefinition).head();

		PartDefinition backLeaf = getPart(partdefinition).backLeaf();
		backLeaf.addOrReplaceChild("shadowLeaf", CubeListBuilder.create().texOffs(0, 34).addBox(-3, -8, -3, 6, 8, 3, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0, -1, 5, -0.2182F, 0, 0));

		head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offsetAndRotation(0, -0.75F, -3.5F, -0.1309F, 0, 0));

		getPart(partdefinition).bone().addOrReplaceChild("shadow", CubeListBuilder.create().texOffs(22, 46).addBox(-7, 0, -7, 14, 0, 14), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
		super.mathAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, invert);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, AbstractPeashooterAnimation.sit, ageInTicks);
		animate(entity.unSitAnim, AbstractPeashooterAnimation.unSit, ageInTicks);
		animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
		animate(entity.actionAnim, AbstractPeashooterAnimation.shoot, ageInTicks, i);
//		animate(entity.actionAnim2, ShadowPeaAnimation.showShadow, ageInTicks);
//		animate(entity.actionAnim3, ShadowPeaAnimation.hideShadow, ageInTicks);
//		animate(entity.actionAnim4, ShadowPeaAnimation.jumpIntoShadow, ageInTicks);
//		animate(entity.actionAnim5, ShadowPeaAnimation.hopOutOfShadow, ageInTicks);
		animate(entity.hidingAnim, ShadowPeaAnimation.hide, ageInTicks);
		animate(entity.unhideAnim, ShadowPeaAnimation.unhide, ageInTicks);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
		super.extraAnim(entity, properties, invert);
		float fall = entity.shadowFall(properties.partialTick());
		boolean onGround = entity.onGround();
		boolean shadowVisibility = entity.isShadowVisible();

		float stemY = shadowVisibility && onGround ? easeInOutExpo.apply(fall) : easeInExpo.apply(fall);
		float shadowScale = (shadowVisibility && onGround ? easeInOutExpo.apply(fall) : easeInExpo.apply(fall)) - 1;
		float leafScale = shadowVisibility && onGround ? easeInOutExpo.apply(fall) : easeInExpo.apply(fall);
		float leafRot = (float) (easeInOutExpo.apply(fall) * Math.toRadians(-15));

		stemBase.y += stemY / 2;
		shadow.xScale += shadowScale;
		shadow.zScale += shadowScale;
		var leafList = ImmutableList.of(leaf1, leaf2, leaf3, leaf4);
		leafList.forEach(part -> {
			part.xScale -= leafScale;
			part.yScale -= leafScale;
			part.zScale -= leafScale;
			part.xRot += leafRot;
		});

		float bodyRot = Mth.rotLerp(properties.partialTick(), entity.yBodyRotO, entity.yBodyRot);
		shadow.yRot = -bodyRot * Mth.DEG_TO_RAD;
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof ShadowPeaModel<?> peaModel) {
			shadowLeaf.visible = peaModel.shadowLeaf.visible;
			shadow.visible = peaModel.shadow.visible;
		}
	}
}