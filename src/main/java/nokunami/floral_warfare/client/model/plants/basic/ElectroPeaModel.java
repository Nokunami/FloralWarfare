package nokunami.floral_warfare.client.model.plants.basic;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.entity.AbstractPeashooterAnimation;
import nokunami.floral_warfare.client.animations.entity.BaseLeafAnimation;
import nokunami.floral_warfare.client.animations.entity.ElectroPeaAnimation;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.function.Supplier;

import static nokunami.floral_warfare.client.model.FWModelUtils.setValue;
import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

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

	public static Supplier<LayerDefinition> createBodyLayer(FWModelType type) {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(type);
        PartDefinition partdefinition = meshdefinition.getRoot();
        boolean justFeatures = type.equals(FWModelType.JUST_FEATURES);
        CubeDeformation deform = new CubeDeformation(0.25F);

        PartDefinition stemPart = getPart(partdefinition).stemPart();
        PartDefinition neckBase = getPart(partdefinition).neckBase();
        PartDefinition head = getPart(partdefinition).head();
        PartDefinition backLeaf = head.getChild("backLeaf");
        PartDefinition barrel = head.getChild("barrel");
        PartDefinition barrelTrim = barrel.getChild("barrelTrim");

        stemPart.addOrReplaceChild("stemPartOutline", CubeListBuilder.create().texOffs(56, 46).addBox(-1, -9, -1, 2, 10, 2, deform), PartPose.offset(0, -2, 0));

        neckBase.addOrReplaceChild("neckBaseOutline", CubeListBuilder.create().texOffs(0, 48).addBox(-2, -1, -2, 4, 2, 4, deform), PartPose.ZERO);
        head.addOrReplaceChild("headOutline", CubeListBuilder.create().texOffs(0, 34).addBox(-3, -5, -4, 6, 6, 8, new CubeDeformation(0.5F)), PartPose.ZERO);

        PartDefinition backBolt = backLeaf.addOrReplaceChild("backBolt", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create()
                .texOffs(28, 9).addBox(-0.5F, -3, 0, 1, 3, 1)
                .texOffs(28, 5).addBox(-0.0005F, -5, 1, 0, 3, 1), PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        backBolt.addOrReplaceChild("cube_r1", justFeatures ? CubeListBuilder.create() : CubeListBuilder.create()
                .texOffs(28, 5).addBox(-0.0005F, -3, -0.5F, 0, 3, 1), PartPose.offsetAndRotation(0, -2, 1.5F, 0, 3.1416F, 0));

        backLeaf.addOrReplaceChild("backBoltOutline", CubeListBuilder.create()
                .texOffs(28, 44).addBox(-0.5F, -3, 0, 1, 3, 1, deform)
                .texOffs(28, 40).addBox(-0.5F, -5, 1, 1, 3, 1, new CubeDeformation(0.225F)), PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));
        
        barrel.addOrReplaceChild("barrelOutline", CubeListBuilder.create().texOffs(20, 34).addBox(-1.5F, -1.5F, -2, 3, 3, 2, deform), PartPose.ZERO);
        barrelTrim.addOrReplaceChild("barrelTrimOutline", CubeListBuilder.create().texOffs(30, 34).addBox(-2.5F, -2.5F, -2, 4, 4, 2, deform), PartPose.ZERO);

        return () -> LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
        if (entity.isPlantAlive()) {
//            head.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
//            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
//            stem.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
//            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
            head.yRot = setValue(head.yRot, netHeadYaw * Mth.DEG_TO_RAD * 0.75F, invert);
            head.xRot += headPitch * Mth.DEG_TO_RAD * 0.75F;
            stem.yRot = setValue(stem.yRot, netHeadYaw * Mth.DEG_TO_RAD * 0.25F, invert);
            stem.xRot += headPitch * Mth.DEG_TO_RAD * 0.25F;
        }
    }

    @Override
    public void keyFramedAnim(T entity, float ageInTicks) {
        float i = (float) entity.getActionSpeed();
        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
        animate(entity.idleAnim, ElectroPeaAnimation.idle, ageInTicks, i);
        animate(entity.idleAnim, ElectroPeaAnimation.idleElectro, ageInTicks, i);
        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
        animate(entity.actionAnim1, ElectroPeaAnimation.shoot, ageInTicks, i);
    }

    public void setupInvertedAnim(@NotNull T entity, FWModelProperties properties, float netHeadYaw, float headPitch) {
        root().getAllParts().forEach(ModelPart::resetPose);
        float ageInTicks = properties.ageInTicks();
        float leafSwing = properties.leafSwing();
        float leafSwingAmount = properties.leafSwingAmount();
//        float bodyRot = properties.bodyRotation();
//        float bodyRotAmount = properties.bodyRotationAmount();
//        float fall = properties.fall();

        //------[ ELECTRO PEA SETUP ANIM ]

//        if (entity.isPlantAlive()) {
//            head.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.75F;
//            head.xRot += headPitch * ((float)Math.PI / 180F) * 0.75F;
//            stem.yRot -= netHeadYaw * ((float)Math.PI / 180F) * 0.25F;
//            stem.xRot += headPitch * ((float)Math.PI / 180F) * 0.25F;
//        }
//        animate(entity.spawnAnim, AbstractPeashooterAnimation.spawn, ageInTicks);
//        animate(entity.idleAnim, ElectroPeaAnimation.idle, ageInTicks);
//        animate(entity.idleAnim, ElectroPeaAnimation.idleElectro, ageInTicks);
//        animate(entity.sitAnim, BaseLeafAnimation.plantSit, ageInTicks);
//        animate(entity.unSitAnim, BaseLeafAnimation.plantUnsit, ageInTicks);
//        animate(entity.dyingAnim, AbstractPeashooterAnimation.deadOrDown, ageInTicks);
//        animate(entity.reviveAnim, AbstractPeashooterAnimation.revive, ageInTicks);
//        animate(entity.actionAnim1, ElectroPeaAnimation.shoot, ageInTicks);

        //------[ ABSTRACT BASE LEAF WALK ANIM ]

//        float lfsm = Math.min(0.5F, 3 * leafSwingAmount);

//        float s1 = Mth.cos(leafSwing) * lfsm;
//        float s11 = Math.min(0, s1);
//        float s1p = Mth.cos(leafSwing + Mth.PI) * lfsm;
//        float s11p = Math.min(0, s1p);

//        float s2 = Mth.sin(leafSwing) * lfsm;
//        float s21 = Math.min(0, s2);
//        float s2p = Mth.sin(leafSwing + Mth.PI) * lfsm;
//        float s21p = Math.min(0, s2p);

//        stemBase.y += -lfsm * 2;
//        stemBase.zRot -= s2 * 0.15F;
//        leaf1.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
//        leaf2.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));
//        leaf3.offsetRotation(new Vector3f(s1, s2p / 2, s1p));
//        leaf4.offsetRotation(new Vector3f(s1p, s2p / 2, s1p));

        //------[ ABSTRACT PEASHOOTER WALK ANIM ]

//        stem.zRot -= s2 * -0.1F;
    }
}