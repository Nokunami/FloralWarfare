package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.SnapdragonAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public class SnapdragonModel<T extends Snapdragon> extends FWHierarchicalModel<T> {
	private final ModelPart bone;
	private final ModelPart stemBase;
	private final ModelPart stem;
	private final ModelPart stem2;
	private final ModelPart neckBase;
	private final ModelPart leaves;
	private final ModelPart neckLeaf1;
	private final ModelPart neckLeaf2;
	private final ModelPart neckLeaf3;
	private final ModelPart neckLeaf4;
	private final ModelPart head;
	private final ModelPart jawWebs;
	private final ModelPart leftJawWebs;
	private final ModelPart rightJawWebs;
	private final ModelPart browRidge;
	private final ModelPart snout;
	private final ModelPart jaw;
	private final ModelPart jawSeg;
	private final ModelPart leaf1;
	private final ModelPart leaf2;
	private final ModelPart leaf3;

	public SnapdragonModel(ModelPart root) {
		super(root);
		bone = root.getChild("bone");
		stemBase = bone.getChild("stemBase");
		stem = stemBase.getChild("stem");
		stem2 = stem.getChild("stem2");
		neckBase = stem2.getChild("neckBase");
		leaves = neckBase.getChild("leaves");
		neckLeaf1 = leaves.getChild("neckLeaf1");
		neckLeaf2 = leaves.getChild("neckLeaf2");
		neckLeaf3 = leaves.getChild("neckLeaf3");
		neckLeaf4 = leaves.getChild("neckLeaf4");
		head = neckBase.getChild("head");
		jawWebs = head.getChild("jawWebs");
		leftJawWebs = jawWebs.getChild("leftJawWebs");
		rightJawWebs = jawWebs.getChild("rightJawWebs");
		browRidge = head.getChild("browRidge");
		snout = head.getChild("snout");
		jaw = head.getChild("jaw");
		jawSeg = jaw.getChild("jawSeg");
		leaf1 = stemBase.getChild("leaf1");
		leaf2 = stemBase.getChild("leaf2");
		leaf3 = stemBase.getChild("leaf3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create().texOffs(112, 24).addBox(-2, -2, -2, 4, 2, 4), PartPose.ZERO);
		PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(112, 30).addBox(-1, -10.75F, -1, 2, 12, 2), PartPose.offsetAndRotation(0, -2, 0, -0.6981F, 0, 0));
		PartDefinition stem2 = stem.addOrReplaceChild("stem2", CubeListBuilder.create().texOffs(120, 30).addBox(-1, -6.99F, -2, 2, 7, 2, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0, -10.75F, 1, 1.2217F, 0, 0));

		PartDefinition neckBase = stem2.addOrReplaceChild("neckBase", CubeListBuilder.create().texOffs(104, 44).addBox(-3, -8, -3, 6, 10, 6), PartPose.offset(0, -5, -1));
		neckBase.addOrReplaceChild("backHorn_r1", CubeListBuilder.create().texOffs(61, 0).addBox(-1, 0, 0, 2, 2, 4), PartPose.offsetAndRotation(0, -6, 3, -0.3927F, 0, 0));

		PartDefinition leaves = neckBase.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.ZERO);
		leaves.addOrReplaceChild("neckLeaf1", CubeListBuilder.create().texOffs(104, 60).addBox(-3, -1, -3, 3, 6, 3), PartPose.offsetAndRotation(3, 2, 3, 0.1309F, 0, -0.2182F));
		leaves.addOrReplaceChild("neckLeaf2", CubeListBuilder.create().texOffs(116, 60).addBox(0, -1, -3, 3, 6, 3), PartPose.offsetAndRotation(-3, 2, 3, 0.1309F, 0, 0.2182F));
		leaves.addOrReplaceChild("neckLeaf3", CubeListBuilder.create().texOffs(104, 69).addBox(-2, -1, -1, 3, 6, 3), PartPose.offsetAndRotation(2, 2, -2, -0.1745F, 0, -0.3491F));
		leaves.addOrReplaceChild("neckLeaf4", CubeListBuilder.create().texOffs(116, 69).addBox(-1, -1, -1, 3, 6, 3), PartPose.offsetAndRotation(-2, 2, -2, -0.1745F, 0, 0.3491F));

		PartDefinition head = neckBase.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5, -8, -11, 10, 10, 11)
				.texOffs(-11, 24).addBox(-5, 0, -11, 10, 0, 11), PartPose.offsetAndRotation(0, -2, 0, -0.48F, 0, 0));
		head.addOrReplaceChild("rightHorn_r1", CubeListBuilder.create()
				.texOffs(31, 0).addBox(-0.975F, -4, 0, 2, 4, 2)
				.texOffs(39, 0).addBox(6.975F, -4, 0, 2, 4, 2), PartPose.offsetAndRotation(-4, -8, -2.25F, -0.48F, 0, 0));

		PartDefinition jawWebs = head.addOrReplaceChild("jawWebs", CubeListBuilder.create(), PartPose.offset(0, 0, 1));
		jawWebs.addOrReplaceChild("leftJawWebs", CubeListBuilder.create().texOffs(88, 36).addBox(0, -7, 0, 0, 11, 8), PartPose.offsetAndRotation(5, 0, -2, 0, 0.3491F, 0));
		jawWebs.addOrReplaceChild("rightJawWebs", CubeListBuilder.create().texOffs(88, 47).addBox(0, -7, 0, 0, 11, 8), PartPose.offsetAndRotation(-5, 0, -2, 0, -0.3491F, 0));

		head.addOrReplaceChild("browRidge", CubeListBuilder.create().texOffs(0, 21).addBox(-5, -6, -12, 10, 2, 1), PartPose.ZERO);
		head.addOrReplaceChild("snout", CubeListBuilder.create()
				.texOffs(47, 0).addBox(-2, -3, -3, 4, 4, 3)
				.texOffs(44, 7).addBox(-2, 0, -3, 4, 0, 3)
				.texOffs(42, 16).addBox(-2, -4, -6, 4, 5, 3)
				.texOffs(42, 11).addBox(-1, -7, -5, 2, 3, 2), PartPose.offset(0, 0, -11));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 35).addBox(-5, -2.01F, -9.01F, 10, 6, 11, new CubeDeformation(0.01F))
				.texOffs(-11, 52).addBox(-5, 0.99F, -9.01F, 10, 0, 11), PartPose.offset(0, 0, -2));
		jaw.addOrReplaceChild("jawSeg", CubeListBuilder.create()
				.texOffs(31, 35).addBox(-3, -1, -5, 6, 3, 5)
				.texOffs(42, 43).addBox(-2, -3, -5, 4, 2, 5, new CubeDeformation(0.01F)), PartPose.offset(0, 1, -9));

		stemBase.addOrReplaceChild("leaf1", CubeListBuilder.create().texOffs(106, 0).addBox(-2.5F, -1, -7, 5, 2, 6), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, -1.0472F, 0));
		stemBase.addOrReplaceChild("leaf2", CubeListBuilder.create().texOffs(106, 8).addBox(-2.5F, -1, -7, 5, 2, 6), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 1.0472F, 0));
		stemBase.addOrReplaceChild("leaf3", CubeListBuilder.create().texOffs(106, 16).addBox(-2.5F, -1, -7, 5, 2, 6), PartPose.offsetAndRotation(0, 0, 0, -0.2182F, 3.1416F, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		boolean flag = entity.getFallFlyingTicks() > 4;
		if (entity.blink) browRidge.y += 1;
		float f = 1.5F;
		if (flag) {
			f = (float)entity.getDeltaMovement().lengthSqr();
			f /= 0.25F;
			f *= f * f;
		}
		if (entity.isPlantAlive()) {
			head.yRot += netHeadYaw * ((float)Math.PI / 180F) / 2;
			head.xRot += headPitch * ((float)Math.PI / 180F);
			neckBase.yRot += netHeadYaw * ((float)Math.PI / 180F) / 2;
		}
//		if (entity.walkAnimation.speed() > 0.01) {
//			head.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F + Mth.PI) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//			neckBase.offsetRotation(new Vector3f(Mth.cos(limbSwing * 2F) * 2 * limbSwingAmount * 0.04F / f, 0, 0));
//		}
//		animate(entity.spawnAnim, SnapdragonAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, SnapdragonAnimation.idle, ageInTicks);
//		animate(entity.leafAnim, SnapdragonAnimation.leafIdle, ageInTicks);
//		animate(entity.sitAnim, SnapdragonAnimation.sit, ageInTicks);
//		animate(entity.unSitAnim, SnapdragonAnimation.unsit, ageInTicks);
//		animate(entity.dyingAnim, SnapdragonAnimation.deadOrDown, ageInTicks);
//		animate(entity.reviveAnim, SnapdragonAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, SnapdragonAnimation.breath3, ageInTicks);
	}

	@Override
	public void extraAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		walkAnim(entity, properties);
	}

	void walkAnim(T entity, FWModelProperties properties) {
		float partialTick = properties.partialTick();
		float ageInTicks = properties.ageInTicks();
		float limbSwing = properties.limbSwing();
		float limbSwingAmount = properties.limbSwingAmount();
		float leafSwing = properties.leafSwing();
		float leafSwingAmount = properties.leafSwingAmount();
		float bodyRot = properties.bodyRotation();
		float bodyRotAmount = properties.bodyRotationAmount();
		float fall = properties.fall();

		float fallX = (float) (fall * Math.toRadians(30));

		float lfsm = Math.min(0.5F, 3 * leafSwingAmount);
		leafSwing /= 2;

		float s1 = Mth.cos(leafSwing) * lfsm;
		float s11 = Math.min(0, s1);
		float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
		float s11p = Math.min(0, s1p);

		float s2 = Mth.sin(leafSwing) * lfsm;
		float s21 = Math.min(0, s2);
		float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
		float s21p = Math.min(0, s2p);

		float l1 = (s11 * 2) + (s11p * -0.5F);
		float r1 = (s11p * 2) + (s11 * -0.5F);
		stemBase.y += -lfsm * 2;

//		leaf1.offsetRotation(new Vector3f(-l1 + fallX, s11 / 2, s11 * 2));
//		leaf2.offsetRotation(new Vector3f(-r1 + fallX, -s11p / 2, -s11p * 2));
//		leaf3.offsetRotation(new Vector3f(-l1 + fallX, -s11p / 2, s11 * 2));
//		leaf4.offsetRotation(new Vector3f(-r1 + fallX, s11p / 2, -s11p * 2));
        leaf1.offsetRotation(new Vector3f(s1, s2p, s1p));
        leaf2.offsetRotation(new Vector3f(s1p, s2p, s1p));
		leaf3.offsetRotation(new Vector3f(Mth.sin(leafSwing * 2) * lfsm * 0.75F, -s21 + s21p, 0));

		float brsm = Math.min(0.5F, 3 * bodyRotAmount);

		float b1 = Mth.cos(bodyRot) * brsm;
		float b11 = Math.min(0, b1);
		float b1p = Mth.cos(bodyRot + Mth.PI) * brsm;
		float b11p = Math.min(0, b1p);

		float b2 = Mth.sin(bodyRot) * brsm;
		float b21 = Math.min(0, b2);
		float b2p = Mth.sin(bodyRot + Mth.PI) * brsm;
		float b21p = Math.min(0, b2p);
//        leaf1.offsetRotation(new Vector3f(b1, b2p / 2, b1p));
//        leaf2.offsetRotation(new Vector3f(b1p, b2p / 2, b1p));
//        leaf3.offsetRotation(new Vector3f(b1, b2p / 2, b1p));
//        leaf4.offsetRotation(new Vector3f(b1p, b2p / 2, b1p));
	}
}