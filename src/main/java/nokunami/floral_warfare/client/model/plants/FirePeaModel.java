package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.ModelPartUtils.deformCube;
import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class FirePeaModel<T extends FirePea> extends AbstractPeashooterModel<T> {
    private final ModelPart backLeaf1;
    private final ModelPart backFire;

	public FirePeaModel(ModelPart root) {
        super(root);
        backLeaf1 = backLeaf.getChild("backLeaf1");
        backFire = backLeaf.getChild("backFire");
	}

	public static LayerDefinition createBodyLayer() {
        return createBodyLayer(ModelType.DEFAULT);
	}

	public static LayerDefinition createBodyLayer(ModelType type) {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(type);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("neckBase").getChild("head").getChild("backLeaf");
        PartDefinition backLeaf1 = backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0, -4, 4));

        if (type.equals(ModelType.JUST_FEATURES)) {
            backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create(), PartPose.rotation(-0.7418F, 0, 0));
            backLeaf.addOrReplaceChild("backFire", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-3, -7, 0, 6, 8, 4, deformCube(0.25F)), PartPose.ZERO);
        } else {
            backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.rotation(-0.7418F, 0, 0));
            backLeaf.addOrReplaceChild("backFire", CubeListBuilder.create().texOffs(0, 20).addBox(-3, -7, 0, 6, 8, 4, deformCube(0.25F)), PartPose.ZERO);
        }

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

    public void setupInvertedAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        if (entity.isPlantAlive()) {
            head.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
            stem.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
        }
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(-(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f), 0, 0));
            head.offsetRotation(new Vector3f(-(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f), 0, 0));
        }
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }
}