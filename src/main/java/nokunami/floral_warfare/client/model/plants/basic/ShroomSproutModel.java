package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.ShroomSproutAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;

public class ShroomSproutModel<T extends AbstractSprout> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart dirt;
	private final ModelPart stem;
	private final ModelPart cap;

	public ShroomSproutModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		dirt = bone.getChild("dirt");
		stem = bone.getChild("stem");
		cap = stem.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        bone.addOrReplaceChild("dirt", CubeListBuilder.create().texOffs(4, 5).addBox(-2.25F, -0.75F, -1.5F, 2, 2, 2)
                .texOffs(20, 5).addBox(-1.75F, -1, 0, 2, 2, 2)
                .texOffs(12, 5).addBox(-0.5F, -0.5F, -1, 2, 2, 2), PartPose.offset(0.5F, 0, 0));

        PartDefinition stem = bone.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 5).addBox(-0.5F, -6, -0.5F, 1, 6, 1), PartPose.offset(0, 2, 0));
        stem.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -8, -1, 2, 3, 2), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.idleAnim, ShroomSproutAnimation.idle, ageInTicks, 0.25F);
		animate(entity.actionAnim, ShroomSproutAnimation.growthStage0, ageInTicks);
		animate(entity.growAnim, ShroomSproutAnimation.grow, ageInTicks);
	}
}