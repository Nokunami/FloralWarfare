package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.CabbagePultAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class CabbagePultModel<T extends CabbagePult> extends AbstractBaseLeafModel<T> {
    private final ModelPart stemBase;
	private final ModelPart headBase;
	private final ModelPart head;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart pultArm;
	private final ModelPart armSeg;
	private final ModelPart hand;
	private final ModelPart projectile;

	public CabbagePultModel(ModelPart root) {
        super(root);
		stemBase = bone.getChild("stemBase");
		headBase = stemBase.getChild("headBase");
		head = headBase.getChild("head");
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		pultArm = headBase.getChild("pultArm");
		armSeg = pultArm.getChild("armSeg");
		hand = armSeg.getChild("hand");
		projectile = hand.getChild("projectile");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

		PartDefinition headBase = stemBase.addOrReplaceChild("headBase", CubeListBuilder.create(), PartPose.offset(0, -2, 0));
		PartDefinition head = headBase.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8, noDeform)
                .texOffs(0, 16).addBox(-4, -8, -4, 8, 8, 8, new CubeDeformation(-0.5F)),
                PartPose.ZERO);

		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -4));
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create()
                .texOffs(24, 0).mirror().addBox(-0.25F, -1, -0.25F, 2, 1, 1, noDeform).mirror(false),
                PartPose.offset(1, 1, 0));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create()
                .texOffs(24, 2).addBox(-1.75F, -1, -0.25F, 2, 1, 1, noDeform),
                PartPose.offset(-1, 1, 0));

		PartDefinition pultArm = headBase.addOrReplaceChild("pultArm", CubeListBuilder
                .create().texOffs(0, 32).addBox(-0.5F, -6.383F, -0.5F, 1, 8, 1, noDeform),
                PartPose.offsetAndRotation(0, -7.5F, 0, -0.8727F, 0, 0));
		PartDefinition armSeg = pultArm.addOrReplaceChild("armSeg", CubeListBuilder.create()
                .texOffs(4, 32).addBox(-0.5F, -6, -0.01F, 1, 6, 1, new CubeDeformation(-0.01F)),
                PartPose.offsetAndRotation(0, -6.375F, -0.49F, -1.1781F, 0, 0));
		PartDefinition hand = armSeg.addOrReplaceChild("hand", CubeListBuilder.create()
                .texOffs(8, 32).addBox(-3.5F, -7, -0.75F, 7, 7, 3, noDeform),
                PartPose.offsetAndRotation(0, -4.125F, 0.49F, 0.5672F, 0, 0));
		hand.addOrReplaceChild("projectile", CubeListBuilder.create()
                .texOffs(0, 42).addBox(-3, -4.5F, -3, 6, 6, 6, noDeform)
                .texOffs(24, 42).addBox(-3, -4.5F, -3, 6, 6, 6, new CubeDeformation(-0.5F)),
                PartPose.offsetAndRotation(0, -3.5F, -0.75F, 1.3963F, 0, 0));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2618F, -0.7854F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2618F, 0.7854F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2618F, -2.3562F, 0));
		stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2618F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
//        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        boolean flag = entity.getFallFlyingTicks() > 4;
        float f = 1.5F;
        if (flag) {
            f = (float)entity.getDeltaMovement().lengthSqr();
            f /= 0.25F;
            f *= f * f;
        }
        if (entity.isPlantAlive()) {
            head.yRot = netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            head.xRot = headPitch * ((float)Math.PI / 180F) * 0.25F;
        }
        animate(entity.idleAnim, CabbagePultAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, CabbagePultAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, CabbagePultAnimation.pult, ageInTicks);
        if (entity.walkAnimation.speed() > 0.01) {
            head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
        }
//        FWModelUtils.setLeafDefaults(stemBase, 0.1745F, 0, 0.1745F);
//        animate(entity.idleAnim, BaseLeafAnimation.leafIdle, ageInTicks);
	}

    @Override
    public void resetPosRot(float partialTicks, T entity) {
        super.resetPosRot(partialTicks, entity);
		setPart(headBase).pos(0, -2, 0);
		setZero(head);
		setPart(eyeBrows).pos(0, -5, -4);
		setPart(leftBrow).pos(1, 1, 0);
		setPart(rightBrow).pos(-1, 1, 0);
		setPart(pultArm).posRot(0, -7.5, 0, -0.8727, 0, 0);
		setPart(armSeg).posRot(0, -6.375, -0.49, -1.1781, 0, 0);
		setPart(hand).posRot(0, -4.125, 0.49, 0.5672, 0, 0);
		setPart(projectile).posRot(0, -3.5, -0.75, 1.3963, 0, 0);
    }

	@Override public @NotNull ModelPart getHead() { return head; }
}