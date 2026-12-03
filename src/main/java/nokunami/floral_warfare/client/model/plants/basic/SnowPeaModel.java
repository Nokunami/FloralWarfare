package nokunami.floral_warfare.client.model.plants.basic;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.SnowPeaAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;

public class SnowPeaModel<T extends SnowPea> extends AbstractPeashooterModel<T> {
	private final ModelPart iceTop;
	private final ModelPart iceShardLeft;
	private final ModelPart iceShardMid;
	private final ModelPart iceShardRight;
	private final ModelPart iceBottom;
	private final ModelPart iceShardBottomLeft;
	private final ModelPart iceShardBottomRight;

	public SnowPeaModel(ModelPart root) {
        super(root);
		iceTop = backLeaf.getChild("iceTop");
		iceShardLeft = iceTop.getChild("iceShardLeft");
		iceShardMid = iceTop.getChild("iceShardMid");
		iceShardRight = iceTop.getChild("iceShardRight");
		iceBottom = backLeaf.getChild("iceBottom");
		iceShardBottomLeft = iceBottom.getChild("iceShardBottomLeft");
		iceShardBottomRight = iceBottom.getChild("iceShardBottomRight");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = PeaPart.getPart(partdefinition).backLeaf();

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		iceTop.addOrReplaceChild("iceShardLeft", CubeListBuilder.create().texOffs(28, 14).addBox(-1, -1, -0.25F, 2, 2, 4), PartPose.offsetAndRotation(1.75F, 0, 5.75F, 0, 0.48F, -0.3927F));
		iceTop.addOrReplaceChild("iceShardMid", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -1.5F, 0, 3, 3, 5), PartPose.offsetAndRotation(0, -0.25F, 5.25F, 0.2194F, -0.2143F, 0.7617F));
		iceTop.addOrReplaceChild("iceShardRight", CubeListBuilder.create().texOffs(28, 20).addBox(-1, -1, -0.25F, 2, 2, 4), PartPose.offsetAndRotation(-1.75F, 0, 5.75F, 0, -0.48F, 0.3927F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("iceShardBottomLeft", CubeListBuilder.create().texOffs(28, 26).addBox(0, 0, 0.75F, 2, 2, 4), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, 0.48F, 0));
		iceBottom.addOrReplaceChild("iceShardBottomRight", CubeListBuilder.create().texOffs(28, 32).addBox(-2, 0, 0.75F, 2, 2, 4), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, -0.48F, 0));


		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		super.keyFramedAnim(entity, ageInTicks);
		animate(entity.spawnAnim, SnowPeaAnimation.spawnUnique, ageInTicks);
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof SnowPeaModel<?> peaModel) {
			iceTop.visible = peaModel.iceTop.visible;
			iceShardLeft.visible = peaModel.iceShardLeft.visible;
			iceShardMid.visible = peaModel.iceShardMid.visible;
			iceShardRight.visible = peaModel.iceShardRight.visible;
			iceBottom.visible = peaModel.iceBottom.visible;
			iceShardBottomLeft.visible = peaModel.iceShardBottomLeft.visible;
			iceShardBottomRight.visible = peaModel.iceShardBottomRight.visible;
		}
	}
}