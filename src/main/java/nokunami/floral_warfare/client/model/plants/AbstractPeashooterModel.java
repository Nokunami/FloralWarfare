package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.ModelPartUtils.deformCube;
import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class AbstractPeashooterModel<T extends AbstractPeashooter> extends AbstractBaseLeafModel<T> implements HeadedModel {
    public final ModelPart stem;
    public final ModelPart stemPart;
    public final ModelPart neckBase;
    public final ModelPart head;
	public final ModelPart backLeaf;
	public final ModelPart barrel;
	public final ModelPart barrelTrim;

	public AbstractPeashooterModel(ModelPart root) {
        super(root);
		stem = stemBase.getChild("stem");
        stemPart = stem.getChild("stemPart");
        neckBase = stem.getChild("neckBase");
        head = neckBase.getChild("head");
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

        PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, deformCube(0.001)), PartPose.offset(0, -8, 0));

        PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create()
//                .texOffs(0, 14).addBox(-2, 0, -2, 4, 2, 4, noDeform)
                .texOffs(0, 0).addBox(-3, -5, -4, 6, 6, 8, noDeform), PartPose.offset(0, -9, 0));
        head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -0.75F, -3.5F));
        barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));

        return meshdefinition;
    }

    public static MeshDefinition createMesh(ModelType type) {
        MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(type);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stem = partdefinition.getChild("bone").getChild("stemBase").addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(0, -2, 0));

        if (type.equals(ModelType.JUST_FEATURES)) {
            stem.addOrReplaceChild("stemPart", CubeListBuilder.create(), PartPose.offset(0, 2, 0));

            PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, deformCube(0.001)), PartPose.offset(0, -8, 0));
            PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0, -1, 0));
            head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

            PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create(), PartPose.offset(0, -0.75F, -3.5F));
            barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create(), PartPose.offset(0.5F, 0.5F, -1.5F));
        } else {
            stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
                    .texOffs(56, 34).addBox(-1, -11, -1, 2, 10, 2, noDeform), PartPose.offset(0, 2, 0));

            PartDefinition neckBase = stem.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(0, 14).addBox(-2, -1, -2, 4, 2, 4, deformCube(0.001)), PartPose.offset(0, -8, 0));
            PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create()
                    .texOffs(0, 0).addBox(-3, -5, -4, 6, 6, 8, noDeform), PartPose.offset(0, -1, 0));
            head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.ZERO);

            PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create()
                    .texOffs(20, 0).addBox(-1.5F, -1.5F, -2, 3, 3, 2, noDeform), PartPose.offset(0, -0.75F, -3.5F));
            barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create()
                    .texOffs(30, 0).addBox(-2.5F, -2.5F, -2, 4, 4, 2, noDeform), PartPose.offset(0.5F, 0.5F, -1.5F));
        }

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
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks);
        animate(entity.leafAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
////        setPart(stem).pos(0, -2, 0);
////        setPart(stemPart).pos(0, 2, 0);
////        setPart(neckBase).pos(0, -8, 0);
////        setPart(head).pos(0, -1, 0);
////        setZero(backLeaf);
////        setPart(barrel).pos(0, -0.75, -3.5);
////        setPart(barrelTrim).pos(0.5, 0.5, -1.5);
//        setPart(stem).posRot();
//        setPart(stemPart).posRot();
//        setPart(neckBase).posRot();
//        setPart(head).posRot();
//        setZero(backLeaf);
//        setPart(barrel).posRot();
//        setPart(barrelTrim).posRot();
//    }

    @Override
    public @NotNull ModelPart getHead() { return head; }

    public static class PeaPart {
        PartDefinition definition1;

        public PeaPart(PartDefinition partDefinition) {
            definition1 = partDefinition;
        }

        public static PeaPart getPart(PartDefinition definition) {
            return new PeaPart(definition);
        }

        public PartDefinition bone() {
            return definition1.getChild("bone");
        }

        public PartDefinition stemBase() {
            return bone().getChild("stemBase");
        }

        public PartDefinition stem() {
            return stemBase().getChild("stem");
        }

        public PartDefinition stemPart() {
            return stem().getChild("stemPart");
        }

        public PartDefinition neckBase() {
            return stem().getChild("neckBase");
        }

        public PartDefinition head() {
            return neckBase().getChild("head");
        }
    }
}