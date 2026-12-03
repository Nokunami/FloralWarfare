package nokunami.floral_warfare.common.entity.ai.control;

//public class SecondaryLookControl<T extends ThreepeaterPart> implements Control {
//    protected final T mob;
//    protected float yMaxRotSpeed;
//    protected float xMaxRotAngle;
//    protected int lookAtCooldown;
//    protected double wantedX;
//    protected double wantedY;
//    protected double wantedZ;
//
//    public SecondaryLookControl(T mob) {
//        this.mob = mob;
//    }
//
//    /**
//     * Sets the mob's look vector
//     */
//    public void setSecondLookAt(Vec3 pLookVector) {
//        this.setSecondLookAt(pLookVector.x, pLookVector.y, pLookVector.z);
//    }
//
//    /**
//     * Sets the controlling mob's look vector to the provided entity's location
//     */
//    public void setSecondLookAt(EntityInteractIds pEntity) {
//        this.setSecondLookAt(pEntity.getX(), getSecondWantedY(pEntity), pEntity.getZ());
//    }
//
//    /**
//     * Sets position to look at using entity
//     */
//    public void setSecondLookAt(EntityInteractIds pEntity, float pDeltaYaw, float pDeltaPitch) {
//        this.setSecondLookAt(pEntity.getX(), getSecondWantedY(pEntity), pEntity.getZ(), pDeltaYaw, pDeltaPitch);
//    }
//
//    public void setSecondLookAt(double pX, double pY, double pZ) {
//        this.setSecondLookAt(pX, pY, pZ, (float)this.mob.getHeadRotSpeed(), (float)this.mob.getMaxHeadXRot());
//    }
//
//    /**
//     * Sets position to look at
//     */
//    public void setSecondLookAt(double pX, double pY, double pZ, float pDeltaYaw, float pDeltaPitch) {
//        this.wantedX = pX;
//        this.wantedY = pY;
//        this.wantedZ = pZ;
//        this.yMaxRotSpeed = pDeltaYaw;
//        this.xMaxRotAngle = pDeltaPitch;
//        this.lookAtCooldown = 2;
//    }
//
//    /**
//     * Updates look
//     */
//    public void tick() {
//        if (this.resetSecondXRotOnTick()) {
//            this.mob.setXRot(0.0F);
//        }
//
//        if (this.lookAtCooldown > 0) {
//            --this.lookAtCooldown;
//            this.getSecondYRotD().ifPresent((p_287447_) -> this.mob.setYRot(this.rotateSecondTowards(this.mob.getYRot(), p_287447_, this.yMaxRotSpeed)));
//            this.getSecondXRotD().ifPresent((p_289400_) -> this.mob.setXRot(this.rotateSecondTowards(this.mob.getXRot(), p_289400_, this.xMaxRotAngle)));
//        } else {
//            this.mob.setYRot(this.rotateSecondTowards(this.mob.getYRot(), this.mob.getYRot(), 10.0F));
//        }
//
//        this.clampHeadRotationToBody();
//    }
//
//    protected void clampHeadRotationToBody() {
//        if (!this.mob.getParent().getNavigation().isDone()) {
//            this.mob.setYRot(Mth.rotateIfNecessary(this.mob.getYRot(), this.mob.getParent().yBodyRot, (float)this.mob.getMaxHeadYRot()));
//        }
//
//    }
//
//    protected boolean resetSecondXRotOnTick() {
//        return true;
//    }
//
//    public boolean isSecondLookingAtTarget() {
//        return this.lookAtCooldown > 0;
//    }
//
//    public double getSecondWantedX() {
//        return this.wantedX;
//    }
//
//    public double getSecondWantedY() {
//        return this.wantedY;
//    }
//
//    public double getSecondWantedZ() {
//        return this.wantedZ;
//    }
//
//    protected Optional<Float> getSecondXRotD() {
//        double d0 = this.wantedX - this.mob.getX();
//        double d1 = this.wantedY - this.mob.getEyeY();
//        double d2 = this.wantedZ - this.mob.getZ();
//        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
//        return !(Math.abs(d1) > (double)1.0E-5F) && !(Math.abs(d3) > (double)1.0E-5F) ? Optional.empty() : Optional.of((float)(-(Mth.atan2(d1, d3) * (double)(180F / (float)Math.PI))));
//    }
//
//    protected Optional<Float> getSecondYRotD() {
//        double d0 = this.wantedX - this.mob.getX();
//        double d1 = this.wantedZ - this.mob.getZ();
//        return !(Math.abs(d1) > (double)1.0E-5F) && !(Math.abs(d0) > (double)1.0E-5F) ? Optional.empty() : Optional.of((float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F);
//    }
//
//    /**
//     * Rotate as much as possible from {@code from} to {@code to} within the bounds of {@code maxDelta}
//     */
//    protected float rotateSecondTowards(float from, float to, float maxDelta) {
//        float f = Mth.degreesDifference(from, to);
//        float f1 = Mth.clamp(f, -maxDelta, maxDelta);
//        return from + f1;
//    }
//
//    private static double getSecondWantedY(EntityInteractIds pEntity) {
//        return pEntity instanceof LivingEntity ? pEntity.getEyeY() : (pEntity.getBoundingBox().minY + pEntity.getBoundingBox().maxY) / 2.0D;
//    }
//}
