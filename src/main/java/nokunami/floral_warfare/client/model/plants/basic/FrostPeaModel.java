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
import nokunami.floral_warfare.common.entity.plants.basic.winter.FrostPea;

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
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = PeaPart.getPart(partdefinition).head();
        
		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-1.75F, -1, -0.25F, 2, 1, 3), PartPose.offset(3, -3, -4));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create()
                .texOffs(10, 34).addBox(-0.25F, -1, -0.25F, 2, 1, 3), PartPose.offset(-3, -3, -4));

		PartDefinition backLeaf = head.getChild("backLeaf");

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		iceTop.addOrReplaceChild("iceShardLeft", CubeListBuilder.create().texOffs(0, 47).addBox(-1, -1, 0, 2, 2, 4), PartPose.offsetAndRotation(1.75F, -0.25F, 5.75F, 0, 0.6109F, -0.2182F));

		PartDefinition IceShardMid = iceTop.addOrReplaceChild("IceShardMid", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.5F, 5.25F, 0.4363F, 0, 0));
		IceShardMid.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -1.5F, 0, 3, 3, 6), PartPose.rotation(0, 0, 0.7854F));
		iceTop.addOrReplaceChild("iceShardRight", CubeListBuilder.create().texOffs(14, 47).addBox(-1, -1, 0, 2, 2, 4), PartPose.offsetAndRotation(-1.75F, -0.25F, 5.75F, 0, -0.6109F, 0.2182F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 53).addBox(-1.5F, -1.5F, 0, 3, 3, 4), PartPose.offsetAndRotation(1, 0.25F, -0.25F, -0.5672F, 0.48F, 0));
		iceBottom.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(14, 53).addBox(-1.5F, -1.5F, 0, 3, 3, 4), PartPose.offsetAndRotation(-1, 0.25F, -0.25F, -0.5672F, -0.48F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void keyFramedAnim(T entity, float ageInTicks) {
		super.keyFramedAnim(entity, ageInTicks);
		animate(entity.spawnAnim, SnowPeaAnimation.spawnUnique, ageInTicks);
	}

	@Override
	public void blink(T entity, float partialTick) {
		super.blink(entity, partialTick);
		eyeBrows.y += entity.isBlinking() ? 1 : 0;
	}

	@Override
	public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
		super.copyTo(model);
		if (model instanceof FrostPeaModel<?> peaModel) {
			eyeBrows.visible = peaModel.eyeBrows.visible;
			leftBrow.visible = peaModel.leftBrow.visible;
			rightBrow.visible = peaModel.rightBrow.visible;
			iceTop.visible = peaModel.iceTop.visible;
			iceBottom.visible = peaModel.iceBottom.visible;
		}
	}
}