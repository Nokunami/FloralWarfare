package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.BabyMarigoldAnimation;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.MarigoldAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.MarigoldModel;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class BabyMarigoldModel<T extends Marigold> extends MarigoldModel<T> {

	public BabyMarigoldModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.MARIGOLD_BABY)); }

	public BabyMarigoldModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(52, 20).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.ZERO);

		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -2, 0, -0.0873F, 0, 0));
		stem.addOrReplaceChild("stemPart", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, -6, -0.5F, 1, 7, 1), PartPose.ZERO);

		PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(52, 25).addBox(-1, -2.25F, -1, 2, 2, 2, new CubeDeformation(0.25F)), PartPose.offset(0, -5.25F, 0));
		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.5F, -2, 7, 7, 2), PartPose.offset(0, -1.25F, -0.75F));
		head.addOrReplaceChild("headBlink", CubeListBuilder.create().texOffs(0, 25).addBox(-3.5F, -3.5F, -2, 7, 7, 2), PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(16, 1).addBox(-2, -1, 0, 2, 1, 0), PartPose.offset(-1.5F, 0, -0.25F));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(16, 0).addBox(0, -1, 0, 2, 1, 0), PartPose.offset(1.5F, 0, -0.25F));

		PartDefinition petals = head.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);
		petals.addOrReplaceChild("topPetals", CubeListBuilder.create().texOffs(0, 9).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(0, -3.5F, -1, 0.3054F, 0, 0));
		petals.addOrReplaceChild("leftPetals", CubeListBuilder.create().texOffs(0, 13).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(3.5F, 0, -1, 0.3054F, 0, 1.5708F));
		petals.addOrReplaceChild("rightPetals", CubeListBuilder.create().texOffs(0, 17).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(-3.5F, 0, -1, 0.3054F, 0, -1.5708F));
		petals.addOrReplaceChild("bottomPetals", CubeListBuilder.create().texOffs(0, 21).addBox(-4.5F, -3, 0, 9, 4, 0), PartPose.offsetAndRotation(0, 3.5F, -1, 0.3054F, 0, -3.1416F));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(48, 0).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(48, 5).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(48, 10).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(48, 15).addBox(-2, -0.75F, -5.25F, 4, 1, 4), PartPose.rotation(-0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		float speed = entity.getMood(IS_DEPRESSED) ? 0.6F : entity.getMood(IS_SAD) ? 0.8F : 1;
		float i = (float) (entity.getActionSpeed() * speed);
		animate(entity.spawnAnim, MarigoldAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, MarigoldAnimation.idle, ageInTicks, i);
		animate(entity.leafAnim, MarigoldAnimation.leafIdle, ageInTicks, i);
		animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
		animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
		animate(entity.dyingAnim, BabyMarigoldAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyMarigoldAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, BabyMarigoldAnimation.produceCoin, ageInTicks, i);
	}
}