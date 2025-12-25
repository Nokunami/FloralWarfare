package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.winter.FrostPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.client.model.FWModelUtils.setDefaults;

public class FrostPeaModel<T extends FrostPea> extends AbstractPeashooterModel<T> {
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart iceTop;
	private final ModelPart iceBottom;

	public FrostPeaModel(ModelPart root) {
        super(root);
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		iceTop = backLeaf.getChild("iceTop");
		iceBottom = backLeaf.getChild("iceBottom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition stem = partdefinition.getChild("bone").getChild("stemBase").getChild("stem");
//		stem.addOrReplaceChild("stemPart", CubeListBuilder.create()
//                .texOffs(0, 14).addBox(-1, -11, -1, 2, 10, 2, noDeform), PartPose.ZERO);
        
        PartDefinition head = stem.getChild("head");
        
		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.75F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(3, -3, -4));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create()
                .texOffs(10, 20).addBox(-0.25F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(-3, -3, -4));

		PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
        iceTop.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(32, 34).addBox(-0.75F, -2, -0.5F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(-1.5F, 0, 6, 0.0873F, -0.4363F, -0.2618F));
        iceTop.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 3, 5, noDeform), PartPose.offsetAndRotation(0, 0, 6, 0.0873F, 0, 0));
        iceTop.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                .texOffs(32, 28).addBox(-1.25F, -2, -0.5F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(1.5F, 0, 6, 0.0873F, 0.4363F, 0.2618F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("cube_r4", CubeListBuilder.create()
                .texOffs(30, 21).addBox(-1.5F, -2, 0, 3, 3, 4, noDeform), PartPose.offsetAndRotation(-1, 0.5F, -1, -0.5236F, -0.3491F, 0));
		iceBottom.addOrReplaceChild("cube_r5", CubeListBuilder.create()
                .texOffs(30, 14).addBox(-1.5F, -2, 0, 3, 3, 4, noDeform), PartPose.offsetAndRotation(1, 0.5F, -1, -0.5236F, 0.3491F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        setDefaults(eyeBrows);
        FWModelUtils.defaultPos(leftBrow, 3, -3, -4);
        FWModelUtils.defaultPos(rightBrow, -3, -3, -4);
        FWModelUtils.defaultPos(iceTop, 0, -2.5, -2);
        FWModelUtils.defaultPos(iceBottom, 0, -2, 4);
    }
}