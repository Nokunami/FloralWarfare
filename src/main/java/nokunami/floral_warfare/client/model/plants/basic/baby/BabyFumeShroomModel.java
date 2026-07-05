package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.0
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.client.animations.BabyFumeShroomAnimation;
import nokunami.floral_warfare.client.animations.FumeShroomAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.client.model.plants.basic.FumeShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;

public class BabyFumeShroomModel<T extends FumeShroom> extends FumeShroomModel<T> {
	
	public BabyFumeShroomModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.FUME_SHROOM_BABY));
	}

	public BabyFumeShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 17).addBox(-4, -5, -4, 8, 5, 8), PartPose.ZERO);
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 30).addBox(-4, -5, -4, 8, 5, 8), PartPose.ZERO);
		PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -7, -5, 10, 7, 10), PartPose.offset(0, -4.5F, 0));

		PartDefinition barrel = cap.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(30, 4).addBox(-1, -1, -1.5F, 2, 2, 2), PartPose.offset(0, -4, -5));
		barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(30, 0).addBox(-1.5F, -1.5F, -1, 3, 3, 1), PartPose.offset(0, 0, -1));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions()) {
			bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
			bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
			cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
		}
		animate(entity.idleAnim, FumeShroomAnimation.idle, ageInTicks);
		animate(entity.dyingAnim, BabyFumeShroomAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyFumeShroomAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, FumeShroomAnimation.shoot, ageInTicks);
		animate(entity.sleepStartAnim, FumeShroomAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, FumeShroomAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, FumeShroomAnimation.sleepIdle, ageInTicks);
	}
}