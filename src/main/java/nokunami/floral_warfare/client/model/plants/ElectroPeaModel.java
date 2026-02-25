package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import nokunami.floral_warfare.client.animations.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.ElectroPeaAnimation;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.ModelPartUtils.noDeform;

public class ElectroPeaModel<T extends ElectroPea> extends AbstractPeashooterModel<T> {
    private final ModelPart stemPartOutline;
    private final ModelPart neckBaseOutline;
    private final ModelPart headOutline;
    private final ModelPart backBolt;
    private final ModelPart backBoltOutline;
    private final ModelPart barrelOutline;
    private final ModelPart barrelTrimOutline;

	public ElectroPeaModel(ModelPart root) {
        super(root);
        stemPartOutline = stemPart.getChild("stemPartOutline");
        neckBaseOutline = neckBase.getChild("neckBaseOutline");
        headOutline = head.getChild("headOutline");
        backBolt = backLeaf.getChild("backBolt");
        backBoltOutline = backLeaf.getChild("backBoltOutline");
        barrelOutline = barrel.getChild("barrelOutline");
        barrelTrimOutline = barrelTrim.getChild("barrelTrimOutline");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(ModelType.DEFAULT);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stem = partdefinition.getChild("bone").getChild("stemBase").getChild("stem");
        PartDefinition stemPart = stem.getChild("stemPart");
        PartDefinition neckBase = stem.getChild("neckBase");
        PartDefinition head = neckBase.getChild("head");
        PartDefinition backLeaf = head.getChild("backLeaf");
        PartDefinition barrel = head.getChild("barrel");
        PartDefinition barrelTrim = barrel.getChild("barrelTrim");

        stemPart.addOrReplaceChild("stemPartOutline", CubeListBuilder.create()
                .texOffs(56, 46).addBox(-1, -9, -1, 2, 10, 2, new CubeDeformation(0.25F)), 
                PartPose.offset(0, -2, 0));
        neckBase.addOrReplaceChild("neckBaseOutline", CubeListBuilder.create().texOffs(0, 34).addBox(-2, -1, -2, 4, 2, 4, new CubeDeformation(0.25F)), PartPose.ZERO);
        head.addOrReplaceChild("headOutline", CubeListBuilder.create()
//                .texOffs(0, 34).addBox(-2, 0, -2, 4, 2, 4, new CubeDeformation(0.25F))
                .texOffs(0, 20).addBox(-3, -5, -4, 6, 6, 8, new CubeDeformation(0.5F)),
                PartPose.ZERO);

//        backLeaf.addOrReplaceChild("backBolt", CubeListBuilder.create().texOffs(28, 9).addBox(-0.5F, -3, 0, 1, 3, 1, noDeform)
//                .texOffs(28, 5).addBox(0, -5, 1, 0, 3, 1, noDeform),
//                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));

        PartDefinition backBolt = backLeaf.addOrReplaceChild("backBolt", CubeListBuilder.create()
                .texOffs(28, 9).addBox(-0.5F, -3, 0, 1, 3, 1, noDeform)
                .texOffs(28, 5).addBox(-0.0005F, -5, 1, 0, 3, 1, noDeform),
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        backBolt.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 5).addBox(-0.0005F, -3, -0.5F, 0, 3, 1, noDeform), PartPose.offsetAndRotation(0, -2, 1.5F, 0, 3.1416F, 0));
        backLeaf.addOrReplaceChild("backBoltOutline", CubeListBuilder.create().texOffs(28, 30).addBox(-0.5F, -3, 0, 1, 3, 1, new CubeDeformation(0.25F))
                .texOffs(28, 26).addBox(-0.5F, -5, 1, 1, 3, 1, new CubeDeformation(0.225F)), 
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        
        barrel.addOrReplaceChild("barrelOutline", CubeListBuilder.create().texOffs(20, 20)
                .addBox(-1.5F, -1.5F, -2, 3, 3, 2, new CubeDeformation(0.25F)), 
                PartPose.ZERO);
        barrelTrim.addOrReplaceChild("barrelTrimOutline", CubeListBuilder.create()
                .texOffs(30, 20).addBox(-2.5F, -2.5F, -2, 4, 4, 2, new CubeDeformation(0.25F)), 
                PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createBodyLayer(ModelType type) {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(type);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stem = partdefinition.getChild("bone").getChild("stemBase").getChild("stem");
        PartDefinition stemPart = stem.getChild("stemPart");
        PartDefinition neckBase = stem.getChild("neckBase");
        PartDefinition head = neckBase.getChild("head");
        PartDefinition backLeaf = head.getChild("backLeaf");
        PartDefinition barrel = head.getChild("barrel");
        PartDefinition barrelTrim = barrel.getChild("barrelTrim");

        if (type.equals(ModelType.JUST_FEATURES)) {
        } else {

        }
        stemPart.addOrReplaceChild("stemPartOutline", CubeListBuilder.create()
                .texOffs(56, 46).addBox(-1, -9, -1, 2, 10, 2, new CubeDeformation(0.25F)),
                PartPose.offset(0, -2, 0));
        neckBase.addOrReplaceChild("neckBaseOutline", CubeListBuilder.create().texOffs(0, 34).addBox(-2, -1, -2, 4, 2, 4, new CubeDeformation(0.25F)), PartPose.ZERO);
        head.addOrReplaceChild("headOutline", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-3, -5, -4, 6, 6, 8, new CubeDeformation(0.5F)),
                PartPose.ZERO);

        PartDefinition backBolt = backLeaf.addOrReplaceChild("backBolt", CubeListBuilder.create()
                .texOffs(28, 9).addBox(-0.5F, -3, 0, 1, 3, 1, noDeform)
                .texOffs(28, 5).addBox(-0.0005F, -5, 1, 0, 3, 1, noDeform),
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        backBolt.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 5).addBox(-0.0005F, -3, -0.5F, 0, 3, 1, noDeform), PartPose.offsetAndRotation(0, -2, 1.5F, 0, 3.1416F, 0));
        backLeaf.addOrReplaceChild("backBoltOutline", CubeListBuilder.create().texOffs(28, 30).addBox(-0.5F, -3, 0, 1, 3, 1, new CubeDeformation(0.25F))
                .texOffs(28, 26).addBox(-0.5F, -5, 1, 1, 3, 1, new CubeDeformation(0.225F)),
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));

        barrel.addOrReplaceChild("barrelOutline", CubeListBuilder.create().texOffs(20, 20)
                .addBox(-1.5F, -1.5F, -2, 3, 3, 2, new CubeDeformation(0.25F)),
                PartPose.ZERO);
        barrelTrim.addOrReplaceChild("barrelTrimOutline", CubeListBuilder.create()
                .texOffs(30, 20).addBox(-2.5F, -2.5F, -2, 4, 4, 2, new CubeDeformation(0.25F)),
                PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition createOutline() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(ModelType.LEAFLESS);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stem = partdefinition.getChild("bone").getChild("stemBase").getChild("stem");
        PartDefinition stemPart = stem.getChild("stemPart");
        PartDefinition neckBase = stem.getChild("neckBase");
        PartDefinition head = neckBase.getChild("head");
        PartDefinition backLeaf = head.getChild("backLeaf");
        PartDefinition barrel = head.getChild("barrel");
        PartDefinition barrelTrim = barrel.getChild("barrelTrim");

        stemPart.addOrReplaceChild("stemPartOutline", CubeListBuilder.create()
                .texOffs(56, 46).addBox(-1, -9, -1, 2, 10, 2, new CubeDeformation(0.25F)), PartPose.offset(0, -2, 0));
        neckBase.addOrReplaceChild("neckBaseOutline", CubeListBuilder.create().texOffs(0, 34).addBox(-2, -1, -2, 4, 2, 4, new CubeDeformation(0.25F)), PartPose.ZERO);
        head.addOrReplaceChild("headOutline", CubeListBuilder.create()
//                .texOffs(0, 34).addBox(-2, 0, -2, 4, 2, 4, new CubeDeformation(0.25F))
                .texOffs(0, 20).addBox(-3, -5, -4, 6, 6, 8, new CubeDeformation(0.5F)),
                PartPose.ZERO);

        backLeaf.addOrReplaceChild("backBolt", CubeListBuilder.create().texOffs(28, 9).addBox(-0.5F, -3, 0, 1, 3, 1, noDeform)
                .texOffs(28, 5).addBox(0, -5, 1, 0, 3, 1, noDeform),
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        backLeaf.addOrReplaceChild("backBoltOutline", CubeListBuilder.create().texOffs(28, 30).addBox(-0.5F, -3, 0, 1, 3, 1, new CubeDeformation(0.25F))
                .texOffs(28, 26).addBox(-0.5F, -5, 1, 1, 3, 1, new CubeDeformation(0.225F)),
                PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));

        barrel.addOrReplaceChild("barrelOutline", CubeListBuilder.create().texOffs(20, 20)
                .addBox(-1.5F, -1.5F, -2, 3, 3, 2, new CubeDeformation(0.25F)),
                PartPose.ZERO);
        barrelTrim.addOrReplaceChild("barrelTrimOutline", CubeListBuilder.create()
                .texOffs(30, 20).addBox(-2.5F, -2.5F, -2, 4, 4, 2, new CubeDeformation(0.25F)),
                PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isPlantAlive()) {
            head.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
            stem.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
        }
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ElectroPeaAnimation.idle, ageInTicks);
        animate(entity.idleAnim, ElectroPeaAnimation.idleElectro, ageInTicks);
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, ElectroPeaAnimation.shoot, ageInTicks);
	}

//    @Override
//    public void resetPosRot(float partialTicks, T entity) {
//        super.resetPosRot(partialTicks, entity);
//        setPart(stemPartOutline).pos(0, -2, 0);
//        setPart(neckBaseOutline).zero();
//        setPart(headOutline).zero();
//        setPart(backBolt).posRot(0, -4, 4, -0.7418, 0, 0);
//        setPart(backBoltOutline).posRot(0, -4, 4, -0.7418, 0, 0);
//        setPart(barrelOutline).zero();
//        setPart(barrelTrimOutline).zero();
//    }

    public void setupInvertedAnim(@NotNull T entity, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isPlantAlive()) {
            head.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
            stem.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
        }
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ElectroPeaAnimation.idle, ageInTicks);
        animate(entity.idleAnim, ElectroPeaAnimation.idleElectro, ageInTicks);
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, ElectroPeaAnimation.shoot, ageInTicks);
    }
}