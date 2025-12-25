package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.DoomShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.bombard.DoomShroom;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class DoomShroomModel<T extends DoomShroom> extends AbstractShroomModel<T> {
	private final ModelPart head;
	private final ModelPart cap;

	public DoomShroomModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-5, -10, -5, 10, 10, 10, noDeform), PartPose.ZERO);
        stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-8, -7, -8, 16, 7, 16, noDeform), PartPose.offset(0, -9.5F, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.idleAnim, DoomShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, DoomShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, DoomShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, DoomShroomAnimation.explode, ageInTicks);
        animate(entity.actionAnim2, DoomShroomAnimation.attack, ageInTicks);
        animate(entity.sleepingStartAnim, DoomShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepingStopAnim, DoomShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepingIdleAnim, DoomShroomAnimation.sleepIdle, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(cap, 0, -9.5, 0);
    }
}