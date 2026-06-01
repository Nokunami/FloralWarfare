package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.ScatterTailAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractBaseLeafModel;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class ScatterTailModel<T extends ScatterTail> extends AbstractBaseLeafModel<T> {
    private final ModelPart head;
    private final ModelPart hat;
    private final ModelPart eyeBrows;
    private final ModelPart leftBrow;
    private final ModelPart rightBrow;
    private final ModelPart tail;
    private final ModelPart tailSeg;
    private final ModelPart scatterGun;

	public ScatterTailModel(ModelPart root) {
        super(root);
        head = stemBase.getChild("head");
        hat = head.getChild("hat");
        eyeBrows = head.getChild("eyeBrows");
        leftBrow = eyeBrows.getChild("leftBrow");
        rightBrow = eyeBrows.getChild("rightBrow");
        tail = stemBase.getChild("tail");
        tailSeg = tail.getChild("tailSeg");
        scatterGun = tailSeg.getChild("scatterGun");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractBaseLeafModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");
        
        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -5, -3.5F, 8, 5, 7, noDeform)
                .texOffs(23, 0).addBox(-2, -3, -4.5F, 4, 3, 1, noDeform), PartPose.offset(0, -2, 0));

        head.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-4.5F, -5, -9, 9, 5, 9, noDeform)
                .texOffs(-13, 35).addBox(-6.5F, 0.01F, -11, 13, 0, 13, noDeform), PartPose.offsetAndRotation(0, -1.75F, 4.5F, -0.3054F, 0, 0));

        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, -5, -3.5F));
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(33, 0).mirror().addBox(-1.25F, -1, -0.25F, 3, 1, 1, noDeform).mirror(false), PartPose.offset(2.5F, 1, 0));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(33, 2).addBox(-1.75F, -1, -0.25F, 3, 1, 1, noDeform), PartPose.offset(-2.5F, 1, 0));
        
        PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 26).addBox(-0.5F, -8, -0.5F, 1, 8, 1, noDeform), PartPose.offsetAndRotation(0, -2, 3.5F, -0.7854F, 0, 0));
        PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(4, 26).addBox(-0.5F, -5.99F, -1, 1, 6, 1, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -8, 0.5F, 1.3963F, 0, 0));
        PartDefinition scatterGun = tailSeg.addOrReplaceChild("scatterGun", CubeListBuilder.create()
                .texOffs(8, 26).addBox(-2, -8, -0.75F, 4, 4, 2, noDeform)
                .texOffs(20, 26).addBox(-2.5F, -4, -1.5F, 5, 2, 3, noDeform), PartPose.ZERO);

        scatterGun.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 26).addBox(-1, 0, -1, 2, 3, 1, noDeform), PartPose.offsetAndRotation(0, -6.75F, 0, -0.0873F, 0, 0));
        
        stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(42, 0).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -0.7854F, 0));
        stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(42, 8).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 0.7854F, 0));
        stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(42, 24).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, -2.3562F, 0));
        stemBase.addOrReplaceChild("leaf4", CubeListBuilder.create().texOffs(42, 16).addBox(-2.5F, -1, -7, 5, 2, 6, noDeform), PartPose.rotation(-0.2182F, 2.3562F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        animate(entity.idleAnim, ScatterTailAnimation.leafIdle, ageInTicks);
        animate(entity.dyingAnim, ScatterTailAnimation.deadOrDown, ageInTicks);
        animate(entity.actionAnim1, ScatterTailAnimation.lobbing, ageInTicks);
        animate(entity.actionAnim2, ScatterTailAnimation.shoot, ageInTicks);
        if (entity.getMode()) {
            animate(entity.actionAnim3, ScatterTailAnimation.burstMode, ageInTicks);
        } else {
            animate(entity.idleAnim, ScatterTailAnimation.idle, ageInTicks);
        }
	}

//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setPart(head).pos(0, -2, 0);
//        setPart(hat).posRot(0, -1.75F, 4.5F, -0.3054F, 0, 0);
//        setPart(eyeBrows).pos(0, -5, -3.5);
//        setPart(leftBrow).pos(2.5, 1, 0);
//        setPart(rightBrow).pos(-2.5, 1, 0);
//        setPart(tail).posRot(0, -2, 3.5, -0.7854, 0, 0);
//        setPart(tailSeg).posRot(0, -8, 0.5, 1.3963, 0, 0);
//        setPart(scatterGun).zero();
//    }

    @Override public @NotNull ModelPart getHead() { return head; }
}