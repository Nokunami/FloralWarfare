package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.FumeShroomAnimation;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import org.jetbrains.annotations.NotNull;

public class FumeShroomModel<T extends FumeShroom> extends AbstractShroomModel<T> {
    protected final ModelPart head;
    protected final ModelPart cap;
    protected final ModelPart barrel;
    protected final ModelPart barrelTrim;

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

        stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-6, -7, -6, 12, 7, 12), PartPose.ZERO);
        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-7, -9, -7, 14, 9, 14), PartPose.offset(0, -6.5F, 0));

        PartDefinition barrel = cap.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(42, 5).addBox(-1.5F, -1.5F, -2.5F, 3, 3, 3), PartPose.offset(0, -4, -7));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(42, 0).addBox(-2, -2, -1, 4, 4, 1), PartPose.offset(0, 0, -2));
        
        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.canPerformActions()) {
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            cap.xRot += headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
        animate(entity.spawnAnim, FumeShroomAnimation.spawn, ageInTicks);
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