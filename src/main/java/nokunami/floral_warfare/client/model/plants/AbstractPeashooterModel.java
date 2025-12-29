package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class AbstractPeashooterModel<T extends AbstractPeashooter> extends AbstractBaseLeafModel<T> implements HeadedModel {
    public final ModelPart stem;
    public final ModelPart stemPart;
    public final ModelPart head;
	public final ModelPart backLeaf;
	public final ModelPart barrel;
	public final ModelPart barrelTrim;

	public AbstractPeashooterModel(ModelPart root) {
        super(root);
		stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        head = stem.getChild("head");
		backLeaf = head.getChild("backLeaf");
		barrel = head.getChild("barrel");
		barrelTrim = barrel.getChild("barrelTrim");
	}

    public static MeshDefinition createMesh() {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create()
                .texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.ZERO);

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2, noDeform), PartPose.offset(0, 2, 0));

        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2, 0, -2, 4, 2, 4, noDeform)
                .texOffs(0, 0).addBox(-3, -5, -4, 6, 6, 8, noDeform), PartPose.offset(0, -9, 0));
        head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -0.75F, -3.5F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        return meshdefinition;
    }

    public static MeshDefinition createNoCubeMesh() {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createNoCubeMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create()
                .texOffs(48, 28).addBox(-2, -2, -2, 4, 2, 4, noDeform), PartPose.ZERO);

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
        stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2, noDeform), PartPose.offset(0, 2, 0));

        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2, 0, -2, 4, 2, 4, noDeform)
                .texOffs(0, 0).addBox(-3, -5, -4, 6, 6, 8, noDeform), PartPose.offset(0, -9, 0));
        head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -0.75F, -3.5F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        return meshdefinition;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        if (entity.isPlantAlive()) {
            head.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
            stem.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
        }
        if (entity.walkAnimation.speed() > 0.01) {
            stem.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
        animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(stemBase);
        FWModelUtils.defaultPos(stem, 0, -2, 0);
        FWModelUtils.defaultPos(stemPart, 0, 2, 0);
        FWModelUtils.defaultPos(head, 0, -9, 0);
        FWModelUtils.setDefaults(backLeaf);
        FWModelUtils.defaultPos(barrel, 0, -0.75, -3.5);
        FWModelUtils.defaultPos(barrelTrim, 0.5, 0.5, -1.5);
    }

    @Override
    public @NotNull ModelPart getHead() { return head; }
}