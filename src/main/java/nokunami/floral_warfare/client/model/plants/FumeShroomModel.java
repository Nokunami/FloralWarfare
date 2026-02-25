package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.FumeShroomAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class FumeShroomModel<T extends FumeShroom> extends AbstractShroomModel<T> {
    private final ModelPart head;
    private final ModelPart cap;
    private final ModelPart barrel;
    private final ModelPart barrelTrim;

	public FumeShroomModel(ModelPart root) {
        super(root);
		head = stemBase.getChild("head");
		cap = stemBase.getChild("cap");
		barrel = cap.getChild("barrel");
		barrelTrim = barrel.getChild("barrelTrim");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
        
        stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-5, -6, -5, 10, 6, 10, noDeform), PartPose.ZERO);
        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -7, -6, 12, 7, 12, noDeform), PartPose.offset(0, -5.5F, 0));

        PartDefinition barrel = cap.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(36, 5).addBox(-1.5F, -1.5F, -1, 3, 3, 1, noDeform), PartPose.offset(0, -3.25F, -5.75F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(36, 0).addBox(-2.5F, -2.5F, -1, 4, 4, 1, noDeform), PartPose.offset(0.5F, 0.5F, -1));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.canPerformActions()) {
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
        animate(entity.idleAnim, FumeShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, FumeShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, FumeShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, FumeShroomAnimation.shoot, ageInTicks);
        animate(entity.sleepStartAnim, FumeShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, FumeShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, FumeShroomAnimation.sleepIdle, ageInTicks);
    }

//    @Override
//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setPart(head).zero();
//        setPart(cap).pos(0, -5.5, 0);
//        setPart(barrel).pos(0, -3.25, -5.75);
//        setPart(barrelTrim).pos(0.5, 0.5, -1);
//    }
}