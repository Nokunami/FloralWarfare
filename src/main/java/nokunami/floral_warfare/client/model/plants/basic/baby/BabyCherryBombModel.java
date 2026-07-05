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
import nokunami.floral_warfare.client.animations.BabyCherryBombAnimation;
import nokunami.floral_warfare.client.animations.CherryBombAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.CherryBombModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;

public class BabyCherryBombModel<T extends CherryBomb> extends CherryBombModel<T> {
	
	public BabyCherryBombModel(EntityRendererProvider.Context context) {
		this(context.bakeLayer(FWModelLayers.CHERRY_BOMB_BABY));
	}

	public BabyCherryBombModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(56, 15).addBox(-1, -2, -1, 2, 2, 2), PartPose.offset(0, -12, 0));

		PartDefinition leaf = stem.addOrReplaceChild("leaf", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
		leaf.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(50, 0).addBox(-1.5F, -1, -4, 3, 1, 4), PartPose.offsetAndRotation(0.75F, 0.5F, -0.75F, 0.3927F, -0.8727F, 0));
		leaf.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(50, 5).addBox(-1.5F, -1, -4, 3, 1, 4), PartPose.offsetAndRotation(-0.75F, 0.5F, -0.75F, 0.4363F, 1.1781F, 0));
		leaf.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(50, 10).addBox(-1.5F, -1, -4, 3, 1, 4), PartPose.offsetAndRotation(0, 0.5F, 1, 0.7854F, 3.1416F, 0));

		PartDefinition bigCherryStem = stem.addOrReplaceChild("bigCherryStem", CubeListBuilder.create().texOffs(60, 19).addBox(-0.5F, 0, -0.5F, 1, 8, 1), PartPose.offsetAndRotation(0, -1, 0, 0, 0, 0.5236F));
		bigCherryStem.addOrReplaceChild("bigCherry", CubeListBuilder.create().texOffs(0, 12).addBox(-3.5F, 0, -3.5F, 7, 7, 7), PartPose.offsetAndRotation(0, 6.5F, 0, 0, 0.1745F, -0.3927F));

		PartDefinition smallCherryStem = stem.addOrReplaceChild("smallCherryStem", CubeListBuilder.create().texOffs(56, 19).mirror().addBox(-0.5F, 0, -0.5F, 1, 10, 1).mirror(false), PartPose.offsetAndRotation(0, -1, 0, 0, 0, -0.5672F));
		smallCherryStem.addOrReplaceChild("smallCherry", CubeListBuilder.create().texOffs(0, 0).addBox(-3, 0, -3, 6, 6, 6), PartPose.offsetAndRotation(0, 8, 0, 0, -0.1309F, 0.4363F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(CherryBomb entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, BabyCherryBombAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, CherryBombAnimation.idle, ageInTicks, i);
		animate(entity.actionAnim1, CherryBombAnimation.explode, ageInTicks, i);
	}
}