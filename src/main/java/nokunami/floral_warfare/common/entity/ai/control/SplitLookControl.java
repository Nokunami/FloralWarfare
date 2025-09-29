package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public class SplitLookControl extends LookControl {
    protected final Mob mobSplit;
    protected float yMaxSplitRotSpeed;
    protected float xMaxSplitRotAngle;
    protected int splitLookAtCooldown;
    protected double splitWantedX;
    protected double splitWantedY;
    protected double splitWantedZ;

    public SplitLookControl(Mob mobSplit, Mob mob) {
        super(mob);
        this.mobSplit = mobSplit;
    }

    /**
     * Sets the mob's look vector
     */
    public void setSplitLookAt(Vec3 pLookVector) {
        this.setLookAt(pLookVector.x, pLookVector.y, pLookVector.z);
    }

    /**
     * Sets the controlling mob's look vector to the provided entity's location
     */
    public void setSplitLookAt(Entity pEntity) {
        this.setLookAt(pEntity.getX(), getSplitWantedY(pEntity), pEntity.getZ());
    }

    /**
     * Sets position to look at using entity
     */
    public void setSplitLookAt(Entity pEntity, float pDeltaYaw, float pDeltaPitch) {
        this.setLookAt(pEntity.getX(), getSplitWantedY(pEntity), pEntity.getZ(), pDeltaYaw, pDeltaPitch);
    }

    public void setLookAt(double pX, double pY, double pZ) {
        this.setLookAt(pX, pY, pZ, (float)this.mobSplit.getHeadRotSpeed(), (float)this.mobSplit.getMaxHeadXRot());
    }

    public void setLookAt(double pX, double pY, double pZ, float pDeltaYaw, float pDeltaPitch) {
        this.splitWantedX = pX;
        this.splitWantedY = pY;
        this.splitWantedZ = pZ;
        this.yMaxSplitRotSpeed = pDeltaYaw;
        this.xMaxSplitRotAngle = pDeltaPitch;
        this.splitLookAtCooldown = 2;
    }

    /**
     * Updates look
     */
    public void tick() {
        if (this.resetSplitXRotOnTick()) {
            this.mobSplit.setXRot(0.0F);
        }

        if (this.splitLookAtCooldown > 0) {
            --this.splitLookAtCooldown;
            this.getSplitYRotD().ifPresent((p_287447_) -> this.mobSplit.yHeadRot = this.rotateSplitTowards(this.mobSplit.yHeadRot, p_287447_, this.yMaxSplitRotSpeed));
            this.getSplitXRotD().ifPresent((p_289400_) -> this.mobSplit.setXRot(this.rotateSplitTowards(this.mobSplit.getXRot(), p_289400_, this.xMaxSplitRotAngle)));
        } else {
            this.mobSplit.yHeadRot = this.rotateSplitTowards(this.mobSplit.yHeadRot, this.mobSplit.yBodyRot, 10.0F);
        }

        this.clampSplitHeadRotationToBody();
        super.tick();
    }

    protected void clampSplitHeadRotationToBody() {
        if (!this.mobSplit.getNavigation().isDone()) {
            this.mobSplit.yHeadRot = Mth.rotateIfNecessary(this.mobSplit.yHeadRot, this.mobSplit.yBodyRot, (float)this.mobSplit.getMaxHeadYRot());
        }

    }

    protected boolean resetSplitXRotOnTick() {
        return true;
    }

    public boolean isSplitLookingAtTarget() {
        return this.splitLookAtCooldown > 0;
    }

    public double getSplitWantedX() {
        return this.splitWantedX;
    }

    public double getSplitWantedY() {
        return this.splitWantedY;
    }

    public double getSplitWantedZ() {
        return this.splitWantedZ;
    }

    protected Optional<Float> getSplitXRotD() {
        double d0 = this.splitWantedX - this.mobSplit.getX();
        double d1 = this.splitWantedY - this.mobSplit.getEyeY();
        double d2 = this.splitWantedZ - this.mobSplit.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        return !(Math.abs(d1) > (double)1.0E-5F) && !(Math.abs(d3) > (double)1.0E-5F) ? Optional.empty() : Optional.of((float)(-(Mth.atan2(d1, d3) * (double)(180F / (float)Math.PI))));
    }

    protected Optional<Float> getSplitYRotD() {
        double d0 = this.splitWantedX - this.mobSplit.getX();
        double d1 = this.splitWantedZ - this.mobSplit.getZ();
        return !(Math.abs(d1) > (double)1.0E-5F) && !(Math.abs(d0) > (double)1.0E-5F) ? Optional.empty() : Optional.of((float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F);
    }

    /**
     * Rotate as much as possible from {@code from} to {@code to} within the bounds of {@code maxDelta}
     */
    protected float rotateSplitTowards(float pFrom, float pTo, float pMaxDelta) {
        float f = Mth.degreesDifference(pFrom, pTo);
        float f1 = Mth.clamp(f, -pMaxDelta, pMaxDelta);
        return pFrom + f1;
    }

    private static double getSplitWantedY(Entity pEntity) {
        return pEntity instanceof LivingEntity ? pEntity.getEyeY() : (pEntity.getBoundingBox().minY + pEntity.getBoundingBox().maxY) / 2.0D;
    }
}
