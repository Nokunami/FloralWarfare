package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.SolarPeaAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;
import static nokunami.floral_warfare.client.model.plants.AbstractPeashooterModel.PeaPart.getPart;

public class SolarPeaModel<T extends SolarPea> extends AbstractPeashooterModel<T> {
	private final ModelPart backLeaf1;
	private final ModelPart halo;
	private final ModelPart haloBig;
	private final ModelPart haloSmall;

	public SolarPeaModel(ModelPart root) {
		super(root);
		backLeaf1 = backLeaf.getChild("backLeaf1");
		halo = backLeaf.getChild("halo");
		haloBig = halo.getChild("haloBig");
		haloSmall = halo.getChild("haloSmall");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(ModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();

//		PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("neckBase").getChild("head").getChild("backLeaf");
		PartDefinition backLeaf = getPart(partdefinition).head().getChild("backLeaf");
		backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.offsetAndRotation(0, -4, 4, 0.3491F, 0, 0));

		PartDefinition halo = backLeaf.addOrReplaceChild("halo", CubeListBuilder.create(), PartPose.offsetAndRotation(0, -5.5F, 5, 0.3927F, 0, 0));
		PartDefinition haloBig = halo.addOrReplaceChild("haloBig", CubeListBuilder.create().texOffs(0, 20).addBox(-5.5F, -5.5F, 0, 11, 11, 0, noDeform), PartPose.ZERO);
		haloBig.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 20).addBox(-5.5F, -5.5F, 0, 11, 11, 0, noDeform), PartPose.rotation(0, 3.1416F, 0));
		PartDefinition haloSmall = halo.addOrReplaceChild("haloSmall", CubeListBuilder.create().texOffs(0, 31).addBox(-4.5F, -4.5F, 0, 9, 9, 0, noDeform), PartPose.offsetAndRotation(0, 0, 2, 0, 0, -0.7854F));
		haloSmall.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 31).addBox(-4.5F, -5, 0, 9, 9, 0, noDeform), PartPose.offsetAndRotation(0, 0.5F, 0, 0, 3.1416F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		animate(entity.idleAnim, SolarPeaAnimation.idleHalo, ageInTicks);
	}

//	@Override
//	public void resetPosRot(float partialTicks, T entity) {
//		super.resetPosRot(partialTicks, entity);
//		setPart(backLeaf1).posRot(0, -4, 4, 0.3491F, 0, 0);
//		setPart(halo).posRot(0, -5.5F, 5, 0.3927F, 0, 0);
//		setPart(haloBig).zero();
//		setPart(haloSmall).posRot(0, 0, 2, 0, 0, -0.7854F);
//	}

//	@Override
//	public void extraAnim(T entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, float fall, float partialTicks, float ageInTicks) {
//		super.extraAnim(entity, limbSwing, limbSwingAmount, bodyRot, bodyRotAmount, fall, partialTicks, ageInTicks);
//	}
}