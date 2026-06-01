package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.LightningReedAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class LightningReedModel<T extends LightningReed> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart head;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart baseLeaves1;

	public LightningReedModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		stem = stemBase.getChild("stem");
		head = stem.getChild("head");
		leaf1 = stemBase.getChild("leaf1");
		leaf2 = stemBase.getChild("leaf2");
		baseLeaves1 = stemBase.getChild("baseLeaves1");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(56, 12).addBox(-1, -1, -1, 2, 1, 2, noDeform), PartPose.ZERO);
		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(52, 19).addBox(0, -8, -3, 0, 8, 6, noDeform), PartPose.ZERO);

		stem.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -14, -1.5F, 3, 6, 3, noDeform)
				.texOffs(12, 0).addBox(-2, -14.5F, -2, 4, 7, 4, noDeform)
				.texOffs(0, 9).addBox(-0.5F, -16, -0.5F, 1, 2, 1, noDeform)
				.texOffs(0, 12).addBox(-1, -15, 0, 2, 1, 0, noDeform)
				.texOffs(0, 11).addBox(0, -15, -1, 0, 1, 2, noDeform), PartPose.ZERO);

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(50, 0).addBox(-1.5F, 0, -4, 3, 2, 4, noDeform), PartPose.offsetAndRotation(1, 0, 0, -1.2654F, -1.5708F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(50, 6).addBox(-1.5F, 0, -4, 3, 2, 4, noDeform), PartPose.offsetAndRotation(-1, 0, 0, -1.2654F, 1.5708F, 0));

		PartDefinition baseLeaves1 = stemBase.addOrReplaceChild("baseLeaves1", CubeListBuilder.create(), PartPose.ZERO);
		baseLeaves1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 15).addBox(-4.5F, -5, 0, 9, 5, 0, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, 0.9163F, 0));
		baseLeaves1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 20).addBox(-4.5F, -5, 0, 9, 5, 0, noDeform), PartPose.offsetAndRotation(0, 0, 0, 0, -0.9163F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createOutlineLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(56, 12).addBox(-1, -1, -1, 2, 1, 2, noDeform), PartPose.ZERO);
		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(52, 19).addBox(0, -8, -3, 0, 8, 6, noDeform), PartPose.ZERO);

		stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(12, 0).addBox(-2, -14.5F, -2, 4, 7, 4, noDeform), PartPose.ZERO);

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(1, 0, 0, -1.2654F, -1.5708F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1, 0, 0, -1.2654F, 1.5708F, 0));

		PartDefinition baseLeaves1 = stemBase.addOrReplaceChild("baseLeaves1", CubeListBuilder.create(), PartPose.ZERO);
//		baseLeaves1.addOrReplaceChild("cube_r1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, 0, 0.9163F, 0));
//		baseLeaves1.addOrReplaceChild("cube_r2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, 0, 0, 0, -0.9163F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animate(entity.idleAnim, LightningReedAnimation.idle, ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

//	@Override
//	public @NotNull ModelPart root() { return bone; }

//	@Override
//	public void resetPosRot(float partialTicks, T entity) {
//		setBone(bone);
//		setZero(stemBase);
//		setZero(stem);
//		setZero(head);
//		setPart(leaf1).posRot(1, 0, 0, -1.2654, -1.5708, 0);
//		setPart(leaf2).posRot(-1, 0, 0, -1.2654, 1.5708, 0);
//		setZero(baseLeaves1);
//	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

	}
}