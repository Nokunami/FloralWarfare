package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.PumpkinAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Pumpkin;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class PumpkinModel<T extends Pumpkin> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart head;

	public PumpkinModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.head = this.bone.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        bone.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-9, -12, -9, 18, 12, 18, noDeform)
                        .texOffs(0, 30).addBox(-9, -12, -9, 18, 12, 18, deformCube(-0.5)),
                PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Pumpkin entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.idleAnim, PumpkinAnimation.idle, ageInTicks);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return bone;
    }

	@Override
	public void resetPosRot(float partialTicks, T entity) {
		setBone(bone);
		setZero(head);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();


	}
}