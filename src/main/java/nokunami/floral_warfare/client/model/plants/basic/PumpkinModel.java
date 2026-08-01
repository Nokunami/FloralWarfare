package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.PumpkinAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Pumpkin;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.ModelPartUtils.deformCube;

public class PumpkinModel<T extends Pumpkin> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart head;

	public PumpkinModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		head = bone.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        bone.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 30).addBox(-9, -12, -9, 18, 12, 18, deformCube(-0.25F))
				.texOffs(0, 60).addBox(-9, -12, -9, 18, 12, 18, deformCube(-0.5F))
				, PartPose.ZERO);
		

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	public static LayerDefinition createOutlineLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		bone.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-9, -12, -9, 18, 12, 18)
				, PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		animate(entity.idleAnim, PumpkinAnimation.idle, ageInTicks);
	}
}