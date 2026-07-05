package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

public class GhostPepperModel<T extends GhostPepper> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart head;
	private final ModelPart headOutline;
	private final ModelPart stemBaseLeave;
	private final ModelPart stem;
	private final ModelPart stemLeaves;
	private final ModelPart stemLeaf1;
	private final ModelPart stemLeaf2;
	private final ModelPart stemLeaf3;
	private final ModelPart stemLeaf4;
	private final ModelPart cloth;
	private final ModelPart tail;
	private final ModelPart tailOutline;
	private final ModelPart tailSeg;
	private final ModelPart tailSegOutline;

	public GhostPepperModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		head = stemBase.getChild("head");
		headOutline = head.getChild("headOutline");
		stemBaseLeave = head.getChild("stemBaseLeave");
		stem = stemBaseLeave.getChild("stem");
		stemLeaves = stemBaseLeave.getChild("stemLeaves");
		stemLeaf1 = stemLeaves.getChild("stemLeaf1");
		stemLeaf2 = stemLeaves.getChild("stemLeaf2");
		stemLeaf3 = stemLeaves.getChild("stemLeaf3");
		stemLeaf4 = stemLeaves.getChild("stemLeaf4");
		cloth = head.getChild("cloth");
		tail = stemBase.getChild("tail");
		tailOutline = tail.getChild("tailOutline");
		tailSeg = tail.getChild("tailSeg");
		tailSegOutline = tailSeg.getChild("tailSegOutline");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);

		PartDefinition head = stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -10, -4, 8, 10, 8), PartPose.offset(0, -7, 0));

		head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(32, 0).addBox(-4, -10, -4, 8, 10, 8, new CubeDeformation(0.125F)), PartPose.ZERO);

		PartDefinition stemBaseLeave = head.addOrReplaceChild("stemBaseLeave", CubeListBuilder.create().texOffs(52, 43).addBox(-1.5F, -2, -1.5F, 3, 2, 3), PartPose.offset(0, -10, 0));
		stemBaseLeave.addOrReplaceChild("stem", CubeListBuilder.create()
				.texOffs(60, 48).addBox(-0.5F, -5, -0.5F, 1, 5, 1)
				.texOffs(54, 48).addBox(-2.5F, -5, -0.5F, 2, 1, 1), PartPose.ZERO);

		PartDefinition stemLeaves = stemBaseLeave.addOrReplaceChild("stemLeaves", CubeListBuilder.create(), PartPose.offset(0, 0.5F, 0));

		PartDefinition stemLeaf1 = stemLeaves.addOrReplaceChild("stemLeaf1", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, -0.7854F, 0));
		stemLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(52, 27).addBox(0.25F, 0, -3.25F, 3, 1, 3), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf2 = stemLeaves.addOrReplaceChild("stemLeaf2", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, 0.7854F, 0));
		stemLeaf2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(52, 31).addBox(0.25F, 0, -3.25F, 3, 1, 3), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf3 = stemLeaves.addOrReplaceChild("stemLeaf3", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, -2.3562F, 0));
		stemLeaf3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 35).addBox(0.25F, 0, -3.25F, 3, 1, 3), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		PartDefinition stemLeaf4 = stemLeaves.addOrReplaceChild("stemLeaf4", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -1, 0, -0.0873F, 2.3562F, 0));
		stemLeaf4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(52, 39).addBox(0.25F, 0, -3.25F, 3, 1, 3), PartPose.offsetAndRotation(0, -0.5F, 0, 0, 0.7854F, 0));
		
		head.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 27).addBox(-4, -11, -4, 8, 12, 8, new CubeDeformation(0.3F)), PartPose.offset(0, 1, 0));

		PartDefinition tail = stemBase.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 18).addBox(-2.5F, -1, -2.5F, 5, 4, 5), PartPose.offsetAndRotation(0, -7, 0, 0.2618F, 0, 0));
		tail.addOrReplaceChild("tailOutline", CubeListBuilder.create().texOffs(32, 18).addBox(-2.5F, -1, -2.5F, 5, 4, 5, new CubeDeformation(0.125F)), PartPose.ZERO);

		PartDefinition tailSeg = tail.addOrReplaceChild("tailSeg", CubeListBuilder.create().texOffs(20, 18).addBox(-1.5F, -1, -1.5F, 3, 5, 3), PartPose.offsetAndRotation(0, 3, 0, 0.5672F, 0, 0));
		tailSeg.addOrReplaceChild("tailSegOutline", CubeListBuilder.create().texOffs(52, 18).addBox(-1.5F, -1, -1.5F, 3, 5, 3, new CubeDeformation(0.125F)), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
//		setupInvertedAnim(false, entity, netHeadYaw, headPitch);
		tail.yRot += -netHeadYaw * Mth.DEG_TO_RAD;
		tailSeg.yRot += -netHeadYaw * Mth.DEG_TO_RAD;
	}

	@Override
	public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pBuffer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
		super.renderToBuffer(pPoseStack, pBuffer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
	}

	public void setupInvertedAnim(T entity, FWModelProperties properties, float netHeadYaw, float headPitch) {
		tail.yRot += netHeadYaw * Mth.DEG_TO_RAD;
		tailSeg.yRot += netHeadYaw * Mth.DEG_TO_RAD;
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		super.extraAnim(entity, properties);
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float f = entity.getIdleAgeTick(partialTick) * 0.125F;
		float v = 1 - entity.getIdleTick(partialTick);
		float limit = 0.25F;
		float limit2 = -limit;

		float c1 = Mth.cos(f) * v;
		float c11 = limit + Math.min(limit2, c1);
		float c1p = Mth.cos(f + (float) Math.PI) * v;
		float c11p = limit + Math.min(limit2, c1p);

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
		leafSwing *= 0.8F;

		float s1 = Mth.cos(leafSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float brsm = Math.min(0.5F, 3 * bodyRotAmount);

		float b1 = Mth.cos(bodyRot) * brsm;
		float b11 = Math.min(0, b1);
		float b1p = Mth.cos(bodyRot + Mth.PI) * brsm;
		float b11p = Math.min(0, b1p);

		stemBase.y += c1 * 0.75F;

		tail.xRot += c1 * 0.25F;
		tailSeg.xRot += c1 * 0.125F;
	}

	public void outlineOnly(boolean b) {
//		bone.visible = !b;
		stemBase.visible = !b;
		head.visible = !b;
		headOutline.visible = b;
		stemBaseLeave.visible = !b;
		stem.visible = !b;
		stemLeaves.visible = !b;
		stemLeaf1.visible = !b;
		stemLeaf2.visible = !b;
		stemLeaf3.visible = !b;
		stemLeaf4.visible = !b;
		cloth.visible = !b;
		tail.visible = !b;
		tailOutline.visible = b;
		tailSeg.visible = !b;
		tailSegOutline.visible = b;
	}

	public void setAlpha(double alpha) {

	}
}