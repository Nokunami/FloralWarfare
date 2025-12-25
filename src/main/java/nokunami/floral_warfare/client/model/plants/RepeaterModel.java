package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.appease.Repeater;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class RepeaterModel<T extends Repeater> extends AbstractPeashooterModel<T> {
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart backLeafTop;
	private final ModelPart backLeafBottom;

	public RepeaterModel(ModelPart root) {
        super(root);
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		backLeafTop = backLeaf.getChild("backLeafTop");
		backLeafBottom = backLeaf.getChild("backLeafBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head");
        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.75F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(3, -3, -4));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create()
                .texOffs(10, 20).addBox(-0.25F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(-3, -3, -4));

        PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition backLeafTop = backLeaf.addOrReplaceChild("backLeafTop", CubeListBuilder.create(), PartPose.offset(0, -4, 4));
		backLeafTop.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.offsetAndRotation(1.5F, 0, 0, -0.5236F, 0.2618F, 0));
		backLeafTop.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                .texOffs(28, 12).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.offsetAndRotation(-1.5F, 0, 0, -0.5236F, -0.2618F, 0));
		backLeaf.addOrReplaceChild("backLeafBottom", CubeListBuilder.create()
                .texOffs(28, 18).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.offsetAndRotation(0, -2.25F, 4, -0.9599F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.setDefaults(eyeBrows);
        FWModelUtils.defaultPos(leftBrow, 3, -3, -4);
        FWModelUtils.defaultPos(rightBrow, -3, -3, -4);
        FWModelUtils.defaultPos(backLeafTop, 0, -4, 4);
        FWModelUtils.setDefaults(backLeafBottom, 0, -2.25, 4, -0.9599, 0, 0);
    }
}