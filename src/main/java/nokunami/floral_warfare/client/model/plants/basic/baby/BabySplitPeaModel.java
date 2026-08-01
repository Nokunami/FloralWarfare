package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.BabySplitPeaAnimation;
import nokunami.floral_warfare.client.animations.entity.SplitPeaAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.SplitPeaModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.SplitPea;
import org.joml.Vector3f;

public class BabySplitPeaModel<T extends SplitPea> extends SplitPeaModel<T> {

	public BabySplitPeaModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.SPLIT_PEA_BABY)); }
	public BabySplitPeaModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(52, 20).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -7, -0.5F, 1, 6, 1), PartPose.offset(0, 2, 0));

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -1, -1.5F, 3, 2, 3), PartPose.offset(0, -5, 0));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.offset(0, -1, 0));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 16).addBox(-2.5F, -4, -3, 5, 5, 6), PartPose.ZERO);
		head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, -0.75F, -2.75F));
		barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create(), PartPose.offset(0.5F, 0.5F, -1.5F));

		PartDefinition backHeadJoint = neckBase.addOrReplaceChild("backHeadJoint", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, 0, 0, 0));
		PartDefinition backHead = backHeadJoint.addOrReplaceChild("backHead", CubeListBuilder.create().texOffs(0, 27).addBox(-2, -2, -5, 4, 4, 5), PartPose.offsetAndRotation(0, -1.75F, 2.5F, 0, 3.1416F, 0));

		PartDefinition backHeadBlink = backHead.addOrReplaceChild("backHeadBlink", CubeListBuilder.create(), PartPose.rotation(0, 0, 0));
		backHeadBlink.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 36).addBox(-2, -12.25F, -1.5F, 4, 4, 5), PartPose.offsetAndRotation(0, 10.25F, -3.5F, 0, 0, 0));

		PartDefinition eyeBrows = backHead.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 45).addBox(-0.75F, -1, -0.25F, 1, 1, 2), PartPose.offset(2, -0.5F, -5));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(6, 45).addBox(-0.25F, -1, -0.25F, 1, 1, 2), PartPose.offset(-2, -0.5F, -5));

		PartDefinition backBarrel = backHead.addOrReplaceChild("backBarrel", CubeListBuilder.create().texOffs(13, 27).addBox(-1.5F, -1.5F, -2, 3, 3, 2), PartPose.offset(0, 0.25F, -4.75F));
		backBarrel.addOrReplaceChild("backBarrelTrim", CubeListBuilder.create(), PartPose.offset(0, 0, -1.5F));
		
		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.1745F, 2.3562F, 0));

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
		animate(entity.dyingAnim, BabySplitPeaAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabySplitPeaAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks, i);
		if (split != null)
			animate(split.actionAnim1, SplitPeaAnimation.backShoot, ageInTicks, i);
	}
}