package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.ScaredyShroomAnimation;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.ail.ScaredyShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class ScaredyShroomModel<T extends ScaredyShroom> extends AbstractShroomModel<T> {
    private final ModelPart head;
    private final ModelPart barrel;
    private final ModelPart cap;
    private final ModelPart eyeBrows;
    private final ModelPart leftBrow;
    private final ModelPart rightBrow;
    private final ModelPart headScared;

	public ScaredyShroomModel(ModelPart root) {
        super(root);
        head = stemBase.getChild("head");
        barrel = head.getChild("barrel");
        cap = stemBase.getChild("cap");
        eyeBrows = cap.getChild("eyeBrows");
        leftBrow = eyeBrows.getChild("leftBrow");
        rightBrow = eyeBrows.getChild("rightBrow");
        headScared = stemBase.getChild("headScared");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractShroomModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16).addBox(-2, -14, -2, 4, 14, 4, noDeform), PartPose.ZERO);
        head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(16, 21).addBox(-1, -2.75F, -2, 3, 3, 1, noDeform), PartPose.offset(-0.5F, -6.5F, -1));
        PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-5, -6, -5, 10, 6, 10, noDeform), PartPose.offsetAndRotation(0, -11.5F, 0, -0.2182F, 0, 0));

        PartDefinition eyeBrows = cap.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0, 0, -5));
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 0).addBox(0, -2, 0, 3, 2, 0, noDeform), PartPose.offset(1, 0, -0.25F));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(0, 2).addBox(-3, -2, 0, 3, 2, 0, noDeform), PartPose.offset(-1, 0, -0.25F));

        stemBase.addOrReplaceChild("headScared", CubeListBuilder.create().texOffs(30, 0).addBox(-3, -3, -3, 6, 3, 6, noDeform), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.canPerformActions()) {
            bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
            bone.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            cap.xRot += -0.2182F + headPitch * ((float)Math.PI / 180F) * 0.15F;
        }
        animate(entity.idleAnim, ScaredyShroomAnimation.idle, ageInTicks);
        animate(entity.dyingAnim, ScaredyShroomAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, ScaredyShroomAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, ScaredyShroomAnimation.shoot, ageInTicks);
        animate(entity.actionAnim2, ScaredyShroomAnimation.hideStart, ageInTicks);
        animate(entity.actionAnim3, ScaredyShroomAnimation.hideStop, ageInTicks);
        animate(entity.sleepStartAnim, ScaredyShroomAnimation.sleepStart, ageInTicks);
        animate(entity.sleepStopAnim, ScaredyShroomAnimation.sleepStop, ageInTicks);
        animate(entity.sleepIdleAnim, ScaredyShroomAnimation.sleepIdle, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(head);
        FWModelUtils.defaultPos(barrel, -0.5, -6.5, -1);
        FWModelUtils.setDefaults(headScared);
        FWModelUtils.setDefaults(cap, 0, -11.5, 0, -0.2182, 0, 0);
        FWModelUtils.defaultPos(eyeBrows, 0, 0, -5);
        FWModelUtils.defaultPos(leftBrow, 1, 0, -0.25);
        FWModelUtils.defaultPos(rightBrow, -1, 0, -0.25);
    }
}