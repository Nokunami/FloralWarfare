package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

import static net.minecraft.client.renderer.entity.LivingEntityRenderer.isEntityUpsideDown;

public class FWModelUtils {

    //    public static void setDefaults(ModelPart part, float pX, float pY, float pZ, float rX, float rY, float rZ) {
//        part.xScale = 1;
//        part.yScale = 1;
//        part.zScale = 1;
//        part.setPos(pX, pY, pZ);
//        part.setRotation(rX, rY, rZ);
//    }

//    public static void setDefaults(ModelPart part, double pX, double pY, double pZ, double rX, double rY, double rZ) {
//        setDefaults(part, (float) pX, (float) pY, (float) pZ, (float) rX, (float) rY, (float) rZ);
//    }

//    public static void defaultPos(ModelPart part, double pX, double pY, double pZ) { setDefaults(part, pX, pY, pZ, 0, 0, 0); }
//    public static void defaultRot(ModelPart part, double pX, double pY, double pZ) { setDefaults(part, 0, 0, 0, pX, pY, pZ); }

//    public static void setDefaults(ModelPart part) {
//        defaultPos(part, 0, 0, 0);
//    }
//    public static void defaultBone(ModelPart bone) {
//        defaultPos(bone, 0, 24, 0);
//    }

//    public static void setDefaults(ModelPart part, PartPose pose) {
//        part.xScale = 1;
//        part.yScale = 1;
//        part.zScale = 1;
//        part.setPos(pose.x, pose.y, pose.z);
//        part.setRotation(pose.xRot, pose.yRot, pose.zRot);
//    }

//    public <T extends BasePlant,M extends HierarchicalModel<T>> void leafGravityAnim1(BasePlant entity, HierarchicalModel<?> entityModel, float partialTicks) {
//        ModelPart stemBase = entityModel.root()/*.getChild("bone")*/.getChild("stemBase");
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
//
//        float f = Mth.lerp(partialTicks, entity.fallAnimO, entity.fallAnim);
//        float x = (float) (f * Math.toRadians(20));
//        float z = (float) (f * Math.toRadians(30));
//
//        leaf1.offsetRotation(new Vector3f(x, 0, -z));
//        leaf2.offsetRotation(new Vector3f(x, 0, z));
//        leaf3.offsetRotation(new Vector3f(-x, 0, -z));
//        leaf4.offsetRotation(new Vector3f(-x, 0, z));
//    }

//    public static void leafWalkingAnimation(ModelPart stemBase, float limbSwing, float limbSwingAmount, float limit) {
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
//
//        float rot1 = 0.1F;
//        float rot2 = 0.25F;
//        float swingM1 = 1F;
//        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
//        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
//        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//
//        leaf1.offsetRotation(new Vector3f(sinRot2, cosRot1, sinRot1));
//        leaf2.offsetRotation(new Vector3f(sinRot1, cosRot1, -sinRot2));
//        leaf3.offsetRotation(new Vector3f(sinRot2, cosRot2, -sinRot1));
//        leaf4.offsetRotation(new Vector3f(sinRot1, cosRot2, sinRot2));;
//    }

//    public static boolean isWalking(LivingEntity entity) {
//        return entity.walkAnimation.isMoving();
//    }

//    public static void setLeafDefaults(ModelPart stemBase, float rX, float rY, float rZ) {
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
//        setDefaults(leaf1, 0, 0, 0, -rX, rY, rZ);
//        setDefaults(leaf2, 0, 0, 0, -rX, rY, -rZ);
//        setDefaults(leaf3, 0, 0, 0, rX, rY, rZ);
//        setDefaults(leaf4, 0, 0, 0, rX, rY, -rZ);
//    }
//    float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
//    float sinRot12 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot12 / limit;
//    float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
//    float cosRot1 = (Math.max(0, Mth.cos(-limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//    float cosRot12 = (Math.max(0, Mth.cos(-limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot12 / limit;
//    float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;

    /**
     * @param limbSwing1 model's limbSwing
     * @param swingModifier1 limbSwing modifier
     * @param limbSwing2 model's limbSwing
     * @param swingModifier2 limbSwing modifier
     * @param mod (limbSwing * swingModifier) * mod
     * @param limbSwingAmount model's limbSwing
     * @param swingAmountModifier limbSwingAmount modifier
     * @param limit total divided
     * @return sinValues
     * <p>the order:</p>
     * <p>0 : value</p>
     * <p>1 : value + Mth.PI</p>
     */
    public static float[] sinValues(float limbSwing1, float swingModifier1, float limbSwing2, float swingModifier2, float mod, float limbSwingAmount, float swingAmountModifier, float limit) {
        return new float[] {
                (Math.max(0, Mth.sin(limbSwing1 * swingModifier1)) + Math.max(0, Mth.sin(limbSwing2 * swingModifier2))) * mod * limbSwingAmount * swingAmountModifier / limit,
                (Math.max(0, Mth.sin(limbSwing1 * swingModifier1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing2 * swingModifier2 + Mth.PI))) * mod * limbSwingAmount * swingAmountModifier / limit
        };
    }

    /**
     * @param limbSwing1 model's limbSwing
     * @param swingModifier1 limbSwing modifier
     * @param limbSwing2 model's limbSwing
     * @param swingModifier2 limbSwing modifier
     * @param mod (limbSwing * swingModifier) * mod
     * @param limbSwingAmount model's limbSwing
     * @param swingAmountModifier limbSwingAmount modifier
     * @param limit total divided
     * @return cosValues
     * <p>the order:</p>
     * <p>0 : value</p>
     * <p>1 : value + Mth.PI</p>
     */
    public static float[] cosValues(float limbSwing1, float swingModifier1, float limbSwing2, float swingModifier2, float mod, float limbSwingAmount, float swingAmountModifier, float limit) {
        return new float[] {
                (Math.max(0, Mth.cos(limbSwing1 * swingModifier1)) + Math.max(0, Mth.cos(limbSwing2 * swingModifier2))) * mod * limbSwingAmount * swingAmountModifier / limit,
                (Math.max(0, Mth.cos(limbSwing1 * swingModifier1 + Mth.PI)) + Math.max(0, Mth.cos(limbSwing2 * swingModifier2 + Mth.PI))) * mod * limbSwingAmount * swingAmountModifier / limit
        };
//        (Math.max(0, Mth.cos(-limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot12 / limit;
    }

    public static void baseLeafPhysicsAnim(ModelPart leaf, AbstractPlant entity, FWModelProperties properties) {
        baseLeafPhysicsAnim(leaf, entity, properties, 30);
    }
    public static void baseLeafPhysicsAnim(ModelPart leaf, AbstractPlant entity, FWModelProperties properties, double limit) {
        float fall = properties.fall();
        float fallX = (float) (fall * Math.toRadians(limit));
        leaf.xRot += fallX;
        leaf.getAllParts().forEach(c -> c.xRot += fallX);
    }

    public static void setupPartHead(LivingEntity entity, ModelPart head, PlantPartEntity partEntity, float partialTick, boolean shouldSit) {
        float bodyRotY = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
        float headRotY = Mth.rotLerp(partialTick, partEntity.yHeadRotO, partEntity.yHeadRot);
        float netHeadYaw = headRotY - bodyRotY;
        if (shouldSit && entity.getVehicle() instanceof LivingEntity livingentity) {
            bodyRotY = Mth.rotLerp(partialTick, livingentity.yBodyRotO, livingentity.yBodyRot);
            netHeadYaw = headRotY - bodyRotY;
            float f3 = Mth.wrapDegrees(netHeadYaw);
            if (f3 < -85) f3 = -85;

            if (f3 >= 85) f3 = 85;

            bodyRotY = headRotY - f3;
            if (f3 * f3 > 2500) bodyRotY += f3 * 0.2F;

            netHeadYaw = headRotY - bodyRotY;
        }
        float headPitch = Mth.lerp(partialTick, partEntity.xRotO, partEntity.getXRot());
        if (isEntityUpsideDown(entity)) {
            headPitch *= -1;
            netHeadYaw *= -1;
        }

        head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F);
    }

    public static float setValue(float oValue, float value, boolean invert) {
//        if (invert) oValue -= value;
//        else oValue
        return invert ? oValue - value : oValue + value;
    }
}