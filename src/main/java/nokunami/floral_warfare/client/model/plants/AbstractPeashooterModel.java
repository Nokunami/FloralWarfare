package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

public class AbstractPeashooterModel<T extends AbstractPeashooter> extends HierarchicalModel<T> implements HeadedModel {
	public final ModelPart bone;
	public final ModelPart stemBase;
	public final ModelPart stem;
	public final ModelPart head;
	public final ModelPart backLeaf;
	public final ModelPart barrel;
	public final ModelPart barrelTrim;
	public final ModelPart leaf1;
	public final ModelPart leaf2;
	public final ModelPart leaf3;
	public final ModelPart leaf4;

	public AbstractPeashooterModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.stemBase = this.bone.getChild("stemBase");
		this.stem = this.stemBase.getChild("stem");
		this.head = this.stem.getChild("head");
		this.backLeaf = this.head.getChild("backLeaf");
		this.barrel = this.head.getChild("barrel");
		this.barrelTrim = this.barrel.getChild("barrelTrim");
		this.leaf1 = this.stemBase.getChild("leaf1");
		this.leaf2 = this.stemBase.getChild("leaf2");
		this.leaf3 = this.stemBase.getChild("leaf3");
		this.leaf4 = this.stemBase.getChild("leaf4");
	}

    public static MeshDefinition createMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(8, 14).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -5.0F, -4.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -9.0F, 0.0F));
        PartDefinition backLeaf = head.addOrReplaceChild("backLeaf", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.75F, -3.5F));
        PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(30, 0).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));
        PartDefinition leaf1 = stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r2 = leaf1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
        PartDefinition leaf2 = stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r3 = leaf2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(44, 7).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
        PartDefinition leaf3 = stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.1745F));
        PartDefinition cube_r4 = leaf3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(44, 14).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));
        PartDefinition leaf4 = stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, -0.1745F));
        PartDefinition cube_r5 = leaf4.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(44, 21).addBox(-2.5F, -1.0F, -6.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

        return meshdefinition;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        resetPosRot();
        if (entity.isPlantAlive()) {
            this.head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            this.head.xRot = headPitch * ((float)Math.PI / 180F) * 0.75F;
            this.stem.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            this.stem.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
        }

        this.animate(entity.idleAnim, AbstractPeashooterAnimation.idle, ageInTicks);
        this.animate(entity.idleAnim, AbstractPeashooterAnimation.leafIdle, ageInTicks);
        this.animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        this.animate(entity.actionAnim1, AbstractPeashooterAnimation.shoot, ageInTicks);
    }

    public void resetPosRot() {
        ModelHelper.setDefaults(this.bone, 0, 24, 0);
        ModelHelper.setDefaults(this.stemBase);
        ModelHelper.setDefaults(this.stem, 0, -2, 0);
        ModelHelper.setDefaults(this.head, 0, -9, 0);
        ModelHelper.setDefaults(this.backLeaf);
        ModelHelper.setDefaults(this.barrel, 0, -0.75, -3.5);
        ModelHelper.setDefaults(this.barrelTrim, 0.5, 0.5, -1.5);
        ModelHelper.setDefaults(this.leaf1, 0, 0, 0, -0.1745, 0, 0.1745);
        ModelHelper.setDefaults(this.leaf2, 0, 0, 0, -0.1745, 0, -0.1745);
        ModelHelper.setDefaults(this.leaf3, 0, 0, 0, 0.1745, 0, 0.1745);
        ModelHelper.setDefaults(this.leaf4, 0, 0, 0, 0.1745, 0, -0.1745);
    }

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return this.bone;
    }

    @Override
    public @NotNull ModelPart getHead() {
        return this.head;
    }
}