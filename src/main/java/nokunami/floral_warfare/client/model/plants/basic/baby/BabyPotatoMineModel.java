package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.BabyPotatoMineAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;

public class BabyPotatoMineModel<T extends PotatoMine> extends PotatoMineModel<T> {

	public BabyPotatoMineModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.POTATO_MINE_BABY));
	}

	public BabyPotatoMineModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition dirtPatch = bone.addOrReplaceChild("dirtPatch", CubeListBuilder.create(), PartPose.ZERO);
		dirtPatch.addOrReplaceChild("frontLeftPatch", CubeListBuilder.create().texOffs(0, 32).addBox(0, -0.5F, -4, 2, 1, 1)
		.texOffs(0, 34).addBox(1.5F, -0.75F, -4.25F, 3, 2, 3)
		.texOffs(0, 39).addBox(2, -1, -1.5F, 2, 1, 2), PartPose.ZERO);
		dirtPatch.addOrReplaceChild("frontRightPatch", CubeListBuilder.create().texOffs(16, 32).addBox(3.5F, -0.75F, -4.25F, 4, 2, 4), PartPose.offset(-7.25F, 0, 0));
		dirtPatch.addOrReplaceChild("backLeftPatch", CubeListBuilder.create().texOffs(0, 48).addBox(0.5F, -1.25F, 0.25F, 4, 2, 4), PartPose.ZERO);
		dirtPatch.addOrReplaceChild("backRightPatch", CubeListBuilder.create().texOffs(16, 48).addBox(-2.25F, -1, 2.5F, 3, 1, 1)
		.texOffs(16, 50).addBox(-4.25F, -1.5F, 2.25F, 2, 2, 2)
		.texOffs(16, 54).addBox(-4.75F, -1.75F, -0.75F, 2, 2, 3), PartPose.ZERO);

		PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.5F, 0, -0.0436F, 0, 0));
		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -3, 6, 4, 6), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 10).addBox(-3, -3, -3, 6, 4, 6), PartPose.ZERO);
		PartDefinition detectorStem = body.addOrReplaceChild("detectorStem", CubeListBuilder.create().texOffs(24, 4).addBox(-0.5F, -4, -0.5F, 1, 4, 1), PartPose.offset(0, -2, 0));
		detectorStem.addOrReplaceChild("detectorBulb", CubeListBuilder.create().texOffs(24, 0).addBox(-1, -2, -1, 2, 2, 2), PartPose.offset(0, -3, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(PotatoMine entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animate(entity.idleAnim, BabyPotatoMineAnimation.idle, ageInTicks);
		if (entity.isPrimed()) animate(entity.actionAnim1, BabyPotatoMineAnimation.primed, ageInTicks);
		else applyStatic(BabyPotatoMineAnimation.priming);
		animate(entity.spawnAnim, BabyPotatoMineAnimation.spawnAlt, ageInTicks);
	}
}