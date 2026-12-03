package nokunami.floral_warfare.client.model.plants.basic;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.RepeaterAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Repeater;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class RepeaterModel<T extends Repeater> extends AbstractPeashooterModel<T> {
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart backLeafTop;
	private final ModelPart leftTopLeaf;
	private final ModelPart rightTopLeaf;
	private final ModelPart backLeafBottom;

	public RepeaterModel(ModelPart root) {
        super(root);
		eyeBrows = head.getChild("eyeBrows");
		leftBrow = eyeBrows.getChild("leftBrow");
		rightBrow = eyeBrows.getChild("rightBrow");
		backLeafTop = backLeaf.getChild("backLeafTop");
		leftTopLeaf = backLeafTop.getChild("leftTopLeaf");
		rightTopLeaf = backLeafTop.getChild("rightTopLeaf");
		backLeafBottom = backLeaf.getChild("backLeafBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = getPart(partdefinition).head();
        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
        eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(0, 34).addBox(-1.75F, -1, -0.25F, 2, 1, 3), PartPose.offset(3, -3, -4));
        eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(10, 34).addBox(-0.25F, -1, -0.25F, 2, 1, 3), PartPose.offset(-3, -3, -4));

		PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition backLeafTop = backLeaf.addOrReplaceChild("backLeafTop", CubeListBuilder.create(), PartPose.offset(0, -4, 4));
		backLeafTop.addOrReplaceChild("leftTopLeaf", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4), PartPose.offsetAndRotation(1.5F, 0, 0, -0.5236F, 0.2618F, 0));
		backLeafTop.addOrReplaceChild("rightTopLeaf", CubeListBuilder.create().texOffs(28, 12).addBox(-1.5F, -2, 0, 3, 2, 4), PartPose.offsetAndRotation(-1.5F, 0, 0, -0.5236F, -0.2618F, 0));

		backLeaf.addOrReplaceChild("backLeafBottom", CubeListBuilder.create().texOffs(28, 18).addBox(-1.5F, -2, 0, 3, 2, 4), PartPose.offsetAndRotation(0, -2.25F, 4, -0.9599F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		super.keyFramedAnim(entity, ageInTicks);
		animate(entity.spawnAnim, RepeaterAnimation.spawnUnique, ageInTicks);
	}

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		eyeBrows.y += entity.isBlinking() ? 1 : 0;
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof RepeaterModel<?> peaModel) {
			eyeBrows.visible = peaModel.eyeBrows.visible;
			leftBrow.visible = peaModel.leftBrow.visible;
			rightBrow.visible = peaModel.rightBrow.visible;
			backLeafTop.visible = peaModel.backLeafTop.visible;
			leftTopLeaf.visible = peaModel.leftTopLeaf.visible;
			rightTopLeaf.visible = peaModel.rightTopLeaf.visible;
			backLeafBottom.visible = peaModel.backLeafBottom.visible;
		}
	}
}