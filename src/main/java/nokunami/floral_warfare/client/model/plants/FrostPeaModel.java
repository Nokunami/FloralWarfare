package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.SnowPeaAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.winter.FrostPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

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
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(ModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = PeaPart.getPart(partdefinition).head();
        
		PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.ZERO);
		eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.75F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(3, -3, -4));
		eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create()
                .texOffs(10, 20).addBox(-0.25F, -1, -0.25F, 2, 1, 3, noDeform), PartPose.offset(-3, -3, -4));

		PartDefinition backLeaf = head.getChild("backLeaf");
		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		iceTop.addOrReplaceChild("iceShardLeft", CubeListBuilder.create().texOffs(16, 23).addBox(-1, -1, 0, 2, 2, 4, noDeform), PartPose.offsetAndRotation(1.75F, -0.25F, 5.75F, 0, 0.6109F, -0.2182F));

		PartDefinition IceShardMid = iceTop.addOrReplaceChild("IceShardMid", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.5F, 5.25F, 0.4363F, 0, 0));
		IceShardMid.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(17, 14).addBox(-1.5F, -1.5F, 0, 3, 3, 6, noDeform), PartPose.rotation(0, 0, 0.7854F));
		iceTop.addOrReplaceChild("iceShardRight", CubeListBuilder.create().texOffs(30, 23).addBox(-1, -1, 0, 2, 2, 4, noDeform), PartPose.offsetAndRotation(-1.75F, -0.25F, 5.75F, 0, -0.6109F, 0.2182F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 29).addBox(-1.5F, -1.5F, 0, 3, 3, 4, noDeform), PartPose.offsetAndRotation(1, 0.25F, -0.25F, -0.5672F, 0.48F, 0));
		iceBottom.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 29).addBox(-1.5F, -1.5F, 0, 3, 3, 4, noDeform), PartPose.offsetAndRotation(-1, 0.25F, -0.25F, -0.5672F, -0.48F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		animate(entity.spawnAnim, SnowPeaAnimation.spawnUnique, ageInTicks);
	}

//    @Override
//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//		setZero(eyeBrows);
//		setPart(leftBrow).pos(3, -3, -4);
//		setPart(rightBrow).pos(-3, -3, -4);
//		setPart(iceTop).pos(0, -2.5, -2);
//		setPart(iceBottom).pos(0, -2, 4);
//    }
}