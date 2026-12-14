package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class TestProjectile extends Projectile {
    private double drag = 0.99;
    private double gravity = 0.05;

    public TestProjectile(EntityType<? extends TestProjectile> type, Level level) { super(type, level); }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putDouble("Drag", getDrag());
        tag.putDouble("Gravity", getGravity());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setDrag(tag.getDouble("Drag"));
//        setGravity(tag.getDouble("Gravity"));
    }

    public double getDrag() { return drag; }
    public void setDrag(double drag) { this.drag = drag; }

//    public double getGravity() { return gravity; }
//    public void setGravity(double gravity) { this.gravity = gravity; }

    @Override
    public void tick() {
        if (isRemoved())
            return;

        Vec3 vec3 = this.getDeltaMovement();
        double d5 = vec3.x;
        double d6 = vec3.y;
        double d1 = vec3.z;

        double d7 = this.getX() + d5;
        double d2 = this.getY() + d6;
        double d3 = this.getZ() + d1;
        double f = getDrag();

        setDeltaMovement(vec3.scale(f));
        if (!isNoGravity()) {
            Vec3 vec34 = getDeltaMovement();
            setDeltaMovement(vec34.x, vec34.y - getGravity(), vec34.z);
        }

        setPos(d7, d2, d3);
        ProjectileUtil.rotateTowardsMovement(this, 0.5F);
        super.tick();
    }

    @Override public boolean shouldRender(double pX, double pY, double pZ) { return true; }

//    public void launch(Player player, Vec3 pos) {
//        setPos(positionWithEyeOffset(player));
//        var spawnPos = positionWithEyeOffset(player);
//        var scaledVelocity = 1;
//
//        var dx = pos.x - spawnPos.x;
//        var dy = pos.y - spawnPos.y;
//        var dz = pos.z - spawnPos.z;
//
//        var hDist = sqrt(dx*dx + dz*dz);
//
//        var adjustedDy = adjustedDyClaude(dy, hDist, scaledVelocity);
//
//        var yaw = Math.atan2(-dx, dz);
//        var pitch = Math.atan2(adjustedDy, hDist);
//
//        double vx = -Math.sin(yaw) * Math.cos(pitch) * scaledVelocity;
//        double vy = Math.sin(pitch) * scaledVelocity;
//        double vz = Math.cos(yaw) * Math.cos(pitch) * scaledVelocity;
//
//        var vel = new Vec3(vx, vy, vz);
//        setDeltaMovement(vel);
//    }

//    public double adjustedDyClaude(double dy, double hDist, double scaledVelocity) {
//        double A = weight * hDist * hDist / (2 * scaledVelocity * scaledVelocity);
//        double B = -hDist;
//        double C = dy + A;
//        double D = B * B - 4 * A * C;
//
//        if (D < 0) {
//            return 0;
//        } else {
//            double sqrtD = Math.sqrt(D);
//            double low = (B + sqrtD) / (2 * A);
//            double high = (B - sqrtD) / (2 * A);
//            return Math.atan(low);
//        }
//    }
}