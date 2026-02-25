package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.SnowPeaAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class SnowPeaModel<T extends SnowPea> extends AbstractPeashooterModel<T> {
	private final ModelPart iceTop;
	private final ModelPart iceShardLeft;
	private final ModelPart IceShardMid;
	private final ModelPart iceShardRight;
	private final ModelPart iceBottom;

	public SnowPeaModel(ModelPart root) {
        super(root);
		iceTop = backLeaf.getChild("iceTop");
		iceShardLeft = iceTop.getChild("iceShardLeft");
		IceShardMid = iceTop.getChild("IceShardMid");
		iceShardRight = iceTop.getChild("iceShardRight");
		iceBottom = backLeaf.getChild("iceBottom");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(ModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = PeaPart.getPart(partdefinition).head().getChild("backLeaf");

		PartDefinition iceTop = backLeaf.addOrReplaceChild("iceTop", CubeListBuilder.create(), PartPose.offset(0, -2.5F, -2));
		iceTop.addOrReplaceChild("iceShardLeft", CubeListBuilder.create().texOffs(28, 14).addBox(-1, -1, 0, 2, 2, 4, noDeform), PartPose.offsetAndRotation(1.75F, 0, 5.75F, 0, 0.48F, -0.3927F));
		PartDefinition IceShardMid = iceTop.addOrReplaceChild("IceShardMid", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -0.5F, 5.25F, 0.2182F, 0, 0));
		IceShardMid.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -1.5F, 0, 3, 3, 5, noDeform), PartPose.rotation(0, 0, 0.7854F));
		iceTop.addOrReplaceChild("iceShardRight", CubeListBuilder.create().texOffs(28, 20).addBox(-1, -1, 0, 2, 2, 4, noDeform), PartPose.offsetAndRotation(-1.75F, 0, 5.75F, 0, -0.48F, 0.3927F));

		PartDefinition iceBottom = backLeaf.addOrReplaceChild("iceBottom", CubeListBuilder.create(), PartPose.offset(0, -2, 4));
		iceBottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 26).addBox(0, 0, 0.75F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, 0.48F, 0));
		iceBottom.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(28, 32).addBox(-2, 0, 0.75F, 2, 2, 4, noDeform), PartPose.offsetAndRotation(0, -1, 0, -0.5672F, -0.48F, 0));


		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		animate(entity.spawnAnim, SnowPeaAnimation.spawnUnique, ageInTicks);
	}
}