package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.GatlingPeaAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.appease.GatlingPea;
import org.jetbrains.annotations.NotNull;

public class GatlingPeaModel<T extends GatlingPea> extends AbstractPeashooterModel<T> {
	private final ModelPart helmet;
	private final ModelPart eyeBrows;
	private final ModelPart leftBrow;
	private final ModelPart rightBrow;
	private final ModelPart gatlingBarrel;
	private final ModelPart gatlingBarrel1;
	private final ModelPart gatlingBarrel2;
	private final ModelPart gatlingBarrel3;
	private final ModelPart gatlingBarrel4;

	public GatlingPeaModel(ModelPart root) {
        super(root);
		this.helmet = this.head.getChild("helmet");
		this.eyeBrows = this.head.getChild("eyeBrows");
		this.leftBrow = this.eyeBrows.getChild("leftBrow");
		this.rightBrow = this.eyeBrows.getChild("rightBrow");
		this.gatlingBarrel = this.barrelTrim.getChild("gatlingBarrel");
		this.gatlingBarrel1 = this.gatlingBarrel.getChild("gatlingBarrel1");
		this.gatlingBarrel2 = this.gatlingBarrel.getChild("gatlingBarrel2");
		this.gatlingBarrel3 = this.gatlingBarrel.getChild("gatlingBarrel3");
		this.gatlingBarrel4 = this.gatlingBarrel.getChild("gatlingBarrel4");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head");

        PartDefinition helmet = head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(0, 32).addBox(-3.5F, -5.25F, -5.5F, 7.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(16, 47).addBox(-3.5F, -3.25F, -6.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 47).addBox(2.75F, -3.25F, -1.75F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(10, 47).addBox(-3.75F, -3.25F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 54).addBox(-3.5F, -3.25F, -2.5F, 7.0F, 6.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -0.2094F, 0.0F, 0.0F));

        PartDefinition eyeBrows = head.addOrReplaceChild("eyeBrows", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftBrow = eyeBrows.addOrReplaceChild("leftBrow", CubeListBuilder.create().texOffs(8, 20).addBox(-1.75F, -1.0F, -0.25F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -3.0F, -4.0F));
        PartDefinition rightBrow = eyeBrows.addOrReplaceChild("rightBrow", CubeListBuilder.create().texOffs(18, 20).addBox(-0.25F, -1.0F, -0.25F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -3.0F, -4.0F));

//        PartDefinition barrel = head.getChild("barrel");
        PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, -0.75F, -3.5F));
        PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(30, 0).addBox(-3.0F, -3.0F, -2.0F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.5F, -1.5F));

        PartDefinition gatlingBarrel = barrelTrim.addOrReplaceChild("gatlingBarrel", CubeListBuilder.create(), PartPose.offset(-0.5F, -0.5F, -2.0F));
        PartDefinition gatlingBarrel1 = gatlingBarrel.addOrReplaceChild("gatlingBarrel1", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));
        PartDefinition cube_r1 = gatlingBarrel1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 14).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.75F, 0.0F, 0.0F, -0.7854F));
        PartDefinition gatlingBarrel2 = gatlingBarrel.addOrReplaceChild("gatlingBarrel2", CubeListBuilder.create(), PartPose.offset(1.0F, 0.0F, 0.0F));
        PartDefinition cube_r2 = gatlingBarrel2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 14).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.75F, 0.0F, 0.0F, -0.7854F));
        PartDefinition gatlingBarrel3 = gatlingBarrel.addOrReplaceChild("gatlingBarrel3", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition cube_r3 = gatlingBarrel3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(24, 14).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.75F, 0.0F, 0.0F, -0.7854F));
        PartDefinition gatlingBarrel4 = gatlingBarrel.addOrReplaceChild("gatlingBarrel4", CubeListBuilder.create(), PartPose.offset(-1.0F, 0.0F, 0.0F));
        PartDefinition cube_r4 = gatlingBarrel4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(24, 14).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.75F, 0.0F, 0.0F, -0.7854F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        this.animate(entity.actionAnim1, GatlingPeaAnimation.shoot, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        ModelHelper.setDefaults(this.helmet, 0, -0.5, 0, -0.2094, 0, 0);
        ModelHelper.setDefaults(this.eyeBrows);
        ModelHelper.setDefaults(this.leftBrow, 3, -3, -4);
        ModelHelper.setDefaults(this.rightBrow, -3, -3, -4);
        ModelHelper.setDefaults(this.gatlingBarrel, -0.5, -0.5, -2);
        ModelHelper.setDefaults(this.gatlingBarrel1, 0, -1, 0);
        ModelHelper.setDefaults(this.gatlingBarrel2, 1, 0, 0);
        ModelHelper.setDefaults(this.gatlingBarrel3, 0, 1, 0);
        ModelHelper.setDefaults(this.gatlingBarrel4, -1, 0, 0);
    }
}