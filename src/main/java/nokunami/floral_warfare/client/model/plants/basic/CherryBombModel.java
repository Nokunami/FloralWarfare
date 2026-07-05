package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.CherryBombAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import org.jetbrains.annotations.NotNull;

public class CherryBombModel<T extends CherryBomb> extends FWHierarchicalModel<T> implements HeadedModel {
	private final ModelPart bone;
	private final ModelPart stem;
	private final ModelPart leaf;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;
	private final ModelPart bigCherryStem;
	private final ModelPart bigCherry;
	private final ModelPart smallCherryStem;
	private final ModelPart smallCherry;

	public CherryBombModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stem = bone.getChild("stem");
		leaf = stem.getChild("leaf");
		leaf1 = leaf.getChild("leaf1");
		leaf2 = leaf.getChild("leaf2");
		leaf3 = leaf.getChild("leaf3");
		bigCherryStem = stem.getChild("bigCherryStem");
		bigCherry = bigCherryStem.getChild("bigCherry");
		smallCherryStem = stem.getChild("smallCherryStem");
		smallCherry = smallCherryStem.getChild("smallCherry");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(56, 21).addBox(-1, -1, -1, 2, 2, 2), PartPose.offset(0, -15, 0));

		PartDefinition leaf = stem.addOrReplaceChild("leaf", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
		leaf.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(46, 0).addBox(-2, -1, -5, 4, 2, 5), PartPose.offsetAndRotation(0.75F, 0.5F, -0.75F, 0.3927F, -0.8727F, 0));
		leaf.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(46, 7).addBox(-2, -1, -5, 4, 2, 5), PartPose.offsetAndRotation(-0.75F, 0.5F, -0.75F, 0.4363F, 1.1781F, 0));
		leaf.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(46, 14).addBox(-2, -1, -5, 4, 2, 5), PartPose.offsetAndRotation(0, 0.5F, 1, 0.7854F, 3.1416F, 0));

		PartDefinition bigCherryStem = stem.addOrReplaceChild("bigCherryStem", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5F, 0, -0.5F, 1, 8, 1), PartPose.rotation(0, 0, 0.6981F));
		bigCherryStem.addOrReplaceChild("bigCherry", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, 0, -4.5F, 9, 9, 9), PartPose.offsetAndRotation(0, 7, 0, 0, 0.1745F, -0.48F));

		PartDefinition smallCherryStem = stem.addOrReplaceChild("smallCherryStem", CubeListBuilder.create().texOffs(56, 25).mirror().addBox(-0.5F, 0, -0.5F, 1, 10, 1).mirror(false), PartPose.rotation(0, 0, -0.7418F));
		smallCherryStem.addOrReplaceChild("smallCherry", CubeListBuilder.create().texOffs(0, 0).addBox(-4, 0, -4, 8, 8, 8), PartPose.offsetAndRotation(0, 9, 0, 0, -0.1309F, 0.6981F));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float i = (float) entity.getActionSpeed();
		animate(entity.spawnAnim, CherryBombAnimation.spawn, ageInTicks, i);
		animate(entity.idleAnim, CherryBombAnimation.idle, ageInTicks, i);
		animate(entity.actionAnim1, CherryBombAnimation.explode, ageInTicks, i);
	}

    @Override public @NotNull ModelPart getHead() { return stem; }
}