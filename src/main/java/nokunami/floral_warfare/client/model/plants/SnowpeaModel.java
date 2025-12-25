package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.winter.Snowpea;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;

public class SnowpeaModel<T extends Snowpea> extends AbstractPeashooterModel<T> {
	private final ModelPart iceTop;
	private final ModelPart iceBottom;

	public SnowpeaModel(ModelPart root) {
        super(root);
		iceTop = backLeaf.getChild("iceTop");
		iceBottom = backLeaf.getChild("iceBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		iceTop.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(28, 14).addBox(-0.75F, -2, -0.5F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(-1.5F, 0, 6, 0.0873F, -0.4363F, -0.2618F));
		iceTop.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 3, 5, noDeform), PartPose.offsetAndRotation(0, 0, 6, 0.0873F, 0, 0));
		iceTop.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                .texOffs(28, 14).addBox(-1.25F, -2, -0.5F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(1.5F, 0, 6, 0.0873F, 0.4363F, 0.2618F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("cube_r4", CubeListBuilder.create()
                .texOffs(28, 14).addBox(0, 0, -0.25F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, 0.2182F, 0));
		iceBottom.addOrReplaceChild("cube_r5", CubeListBuilder.create()
                .texOffs(28, 14).addBox(-2, 0, -0.25F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, -0.2182F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    public void resetPosRot() {
        super.resetPosRot();
        FWModelUtils.defaultPos(iceTop, 0, -2.5, -2);
        FWModelUtils.defaultPos(iceBottom, 0, -2, 4);
    }
}