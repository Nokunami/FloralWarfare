package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public interface IFloralWarfareModel<T extends Entity> {

    ModelPart modelRoot();

    void resetPosRot();

    void extraAnim(T entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, float fall, float partialTicks, float ageInTicks);

//    default <P extends AbstractPlant> void extraAnim(P entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, boolean shouldAnimate, float fall, float partialTicks, float ageInTicks) {
//        float fallX = (float) (fall * Math.toRadians(20));
//        float fallZ = (float) (fall * Math.toRadians(30));
//        ModelPart stemBase = modelRoot().getChild("stemBase");
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
////        float sitX = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0,
////                sitZ = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0;
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F + sitX, 0, 0.1745F + sitZ);
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F, 0, 0.1745F);
//        boolean flag = entity.getFallFlyingTicks() > 4;
//        float limit = 1.5F;
//        if (flag) {
//            limit = (float)entity.getDeltaMovement().lengthSqr();
//            limit /= 0.25F;
//            limit *= limit * limit;
//        }
//        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
//            modelRoot().y -= limbSwingAmount * 2;
////            bone.y -= limbSwingAmount * 2;
//        }
//
//        float rot1 = 0.25F;
//        float rot2 = 0.25F;
//        float swingM1 = 1F;
//        float[] sinRot = sinValues(limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float[] cosRot = cosValues(limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
//        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
//        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//
////        if (shouldAnimate || entity.isAlive() && !entity.isInSittingPose()) {
////        }
////        leaf1.xRot += 1;
////        leaf1.offsetRotation(new Vector3f(sinRot2 + fallX, cosRot1, sinRot1 - fallZ));
//        leaf1.offsetRotation(new Vector3f(sinRot2 + fallX, 0, 0));
////        leaf2.offsetRotation(new Vector3f(sinRot1 + fallX, cosRot1, -sinRot2 + fallZ));
////        leaf3.offsetRotation(new Vector3f(sinRot2 - fallX, cosRot2, -sinRot1 - fallZ));
////        leaf4.offsetRotation(new Vector3f(sinRot1 - fallX, cosRot2, sinRot2 + fallZ));
////        leaf1.offsetRotation(new Vector3f(sinRot[1] + fallX, cosRot1, sinRot[0] - fallZ));
////        leaf2.offsetRotation(new Vector3f(sinRot[0] + fallX, cosRot1, -sinRot[1] + fallZ));
////        leaf3.offsetRotation(new Vector3f(sinRot[1] - fallX, cosRot2, -sinRot[0] - fallZ));
////        leaf4.offsetRotation(new Vector3f(sinRot[0] - fallX, cosRot2, sinRot[1] + fallZ));
//    }
//
//    default <P extends AbstractPlant> void extraAnim(P entity, float limbSwing, float limbSwingAmount, boolean shouldAnimate, float fall) {
//        float fallX = (float) (fall * Math.toRadians(20));
//        float fallZ = (float) (fall * Math.toRadians(30));
//        ModelPart stemBase = modelRoot().getChild("stemBase");
//        ModelPart leaf1 = stemBase.getChild("leaf1");
//        ModelPart leaf2 = stemBase.getChild("leaf2");
//        ModelPart leaf3 = stemBase.getChild("leaf3");
//        ModelPart leaf4 = stemBase.getChild("leaf4");
////        float sitX = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0,
////                sitZ = entity.isInSittingPose() ? (float) Math.toRadians(5) : 0;
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F + sitX, 0, 0.1745F + sitZ);
////        FWModelUtils.setLeafDefaults(stemBase, 0.1745F, 0, 0.1745F);
//        boolean flag = entity.getFallFlyingTicks() > 4;
//        float limit = 1.5F;
//        if (flag) {
//            limit = (float)entity.getDeltaMovement().lengthSqr();
//            limit /= 0.25F;
//            limit *= limit * limit;
//        }
//        if (entity.walkAnimation.speed() > 0.01 && !entity.isRooted()) {
//            modelRoot().y -= limbSwingAmount * 2;
////            bone.y -= limbSwingAmount * 2;
//        }
//
//        float rot1 = 0.25F;
//        float rot2 = 0.25F;
//        float swingM1 = 1F;
//        float[] sinRot = sinValues(limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float[] cosRot = cosValues(limbSwing, 1, 2, limbSwingAmount, 0.25F, limit);
//        float sinRot1 = (Math.max(0, Mth.sin(limbSwing * swingM1)) + Math.max(0, Mth.sin(limbSwing * swingM1))) * 2 * limbSwingAmount * rot1 / limit;
//        float sinRot2 = (Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI)) + Math.max(0, Mth.sin(limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot1 / limit;
//        float cosRot1 = (Math.max(0, Mth.cos(limbSwing * swingM1)) + Math.min(0, Mth.cos(-limbSwing * swingM1))) * 2 * limbSwingAmount * rot2 / limit;
//        float cosRot2 = (Math.max(0, Mth.cos(limbSwing * swingM1 + Mth.PI)) + Math.min(0, Mth.cos(-limbSwing * swingM1 + Mth.PI))) * 2 * limbSwingAmount * rot2 / limit;
//
////        if (shouldAnimate || entity.isAlive() && !entity.isInSittingPose()) {
////        }
////        leaf1.xRot += 1;
////        leaf1.offsetRotation(new Vector3f(sinRot2 + fallX, cosRot1, sinRot1 - fallZ));
//        leaf1.offsetRotation(new Vector3f(sinRot2 + fallX, 0, 0));
//        leaf2.offsetRotation(new Vector3f(sinRot1 + fallX, cosRot1, -sinRot2 + fallZ));
//        leaf3.offsetRotation(new Vector3f(sinRot2 - fallX, cosRot2, -sinRot1 - fallZ));
//        leaf4.offsetRotation(new Vector3f(sinRot1 - fallX, cosRot2, sinRot2 + fallZ));
////        leaf1.offsetRotation(new Vector3f(sinRot[1] + fallX, cosRot1, sinRot[0] - fallZ));
////        leaf2.offsetRotation(new Vector3f(sinRot[0] + fallX, cosRot1, -sinRot[1] + fallZ));
////        leaf3.offsetRotation(new Vector3f(sinRot[1] - fallX, cosRot2, -sinRot[0] - fallZ));
////        leaf4.offsetRotation(new Vector3f(sinRot[0] - fallX, cosRot2, sinRot[1] + fallZ));
//    }
}
