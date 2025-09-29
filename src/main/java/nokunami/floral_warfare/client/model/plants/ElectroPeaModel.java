package nokunami.floral_warfare.client.model.plants;// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.ElectroPeaAnimation;
import nokunami.floral_warfare.client.model.ModelHelper;
import nokunami.floral_warfare.common.entity.living.plants.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

public class ElectroPeaModel<T extends ElectroPea> extends AbstractPeashooterModel<T> {
	private final ModelPart backBolt;

	public ElectroPeaModel(ModelPart root) {
        super(root);
		this.backBolt = this.backLeaf.getChild("backBolt");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stemBase = partdefinition.getChild("bone").getChild("stemBase");

        PartDefinition stem = stemBase.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 14).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 46).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.25F))
		.texOffs(0, 26).addBox(-2.0F, -9.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition head = stem.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -7.0F, -4.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 32).addBox(-3.0F, -7.0F, -4.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -9.0F, 0.0F));

        PartDefinition backLeaf = head.getChild("backLeaf");

		PartDefinition backBolt = backLeaf.addOrReplaceChild("backBolt", CubeListBuilder.create().texOffs(28, 9).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 10).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.25F))
		.texOffs(28, 5).addBox(0.0F, -5.0F, 1.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 6).addBox(-0.5F, -5.0F, 1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.225F)), PartPose.offsetAndRotation(0.0F, -4.0F, 4.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition barrel = head.addOrReplaceChild("barrel", CubeListBuilder.create().texOffs(20, 0).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(20, 32).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -0.75F, -3.5F));

		PartDefinition barrelTrim = barrel.addOrReplaceChild("barrelTrim", CubeListBuilder.create().texOffs(30, 0).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(30, 32).addBox(-2.5F, -2.5F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(0.5F, 0.5F, -1.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        this.animate(entity.idleAnim, ElectroPeaAnimation.idleElectro, ageInTicks);
        this.animate(entity.actionAnim1, ElectroPeaAnimation.shoot, ageInTicks);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        ModelHelper.setDefaults(stem, 0, -2, 0);
        ModelHelper.setDefaults(head, 0, -7, 0);
        ModelHelper.setDefaults(backLeaf);
        ModelHelper.setDefaults(backBolt, 0, -4, 4, -0.7418, 0, 0);
        ModelHelper.setDefaults(barrel, 0, -2.75, -3.5);
        ModelHelper.setDefaults(barrelTrim, 0.5, 0.5, -1.5);
    }
}