package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.FumeShroomAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.ail.FumeShroom;

public class FumeShroomModel<T extends FumeShroom> extends HierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart head;
	private final ModelPart cap;
	private final ModelPart barrel;
	private final ModelPart barrelTrim;

	public FumeShroomModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.head = this.bone.getChild("head");
		this.cap = this.head.getChild("cap");
		this.barrel = this.cap.getChild("barrel");
		this.barrelTrim = this.barrel.getChild("barrelTrim");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-5.0F, -6.0F, -5.0F, 10.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cap = head.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -7.0F, -6.0F, 12.0F, 7.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.5F, 0.0F));

		PartDefinition barrel = cap.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(36, 5).addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.25F, -5.75F));

		PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(36, 0).addBox(-2.5F, -2.5F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        ModelHelper.setDefaults(bone, 0, 24, 0);
        ModelHelper.setDefaults(head);
        ModelHelper.setDefaults(cap, 0, -5.5, 0);
        ModelHelper.setDefaults(barrel, 0, -3.25, -5.75);
        ModelHelper.setDefaults(barrelTrim, 0.5, 0.5, -1);

        if (entity.isPlantAlive()) {
            if (!entity.isPlantSleeping()) {
                this.bone.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
                this.bone.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
                this.cap.xRot = headPitch * ((float)Math.PI / 180F) * 0.15F;
                this.animate(entity.idleAnim, FumeShroomAnimation.idle, ageInTicks);
            }
            this.animate(entity.sleepingStop, FumeShroomAnimation.stopSleep, ageInTicks);
            this.animate(entity.sleepingStart, FumeShroomAnimation.startSleep, ageInTicks);
            this.animate(entity.sleeping, FumeShroomAnimation.sleeping, ageInTicks);
            this.animate(entity.actionAnim1, FumeShroomAnimation.shoot, ageInTicks);
        }
        this.animate(entity.dyingAnim, FumeShroomAnimation.deadOrDown, ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return bone;
    }
}