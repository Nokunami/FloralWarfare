package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;

public class AbstractLobbingProjectile2 extends AbstractPlantProjectile {

    private static final EntityDataAccessor<Float> TARGET_POS_X = SynchedEntityData.defineId(AbstractLobbingProjectile2.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TARGET_POS_Y = SynchedEntityData.defineId(AbstractLobbingProjectile2.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TARGET_POS_Z = SynchedEntityData.defineId(AbstractLobbingProjectile2.class, EntityDataSerializers.FLOAT);

    private boolean isSplash    = false;
    private double splashDamage = 1;
    private double splashRadius = 1;
    private double friction     = 0.99;
    private double weight       = 0.05;

    // -----------------------------------------------------------------------
    // Physics constants — must exactly match tick() update order:
    //   1. vel  *= DRAG
    //   2. vel.y -= GRAVITY   (always 0.05; see tick() note)
    //   3. pos  += vel
    // -----------------------------------------------------------------------
    private static final double DRAG    = 0.99;
    private static final double GRAVITY = 0.05;

    // -----------------------------------------------------------------------
    // Arc tuning — peak height above the shooter's eye, in blocks
    // -----------------------------------------------------------------------
    /** Peak height for a target at or below getDirectShotRange(). */
    private static final double ARC_PEAK_CLOSE  = 1.5;
    /** Peak height for a target at ARC_PEAK_FAR_DIST or beyond. */
    private static final double ARC_PEAK_FAR    = 8.0;
    /** Distance (blocks) at which peak height reaches ARC_PEAK_FAR. */
    private static final double ARC_PEAK_FAR_DIST = 30.0;
    /** Safety margin (blocks) kept below the ceiling when enclosed. */
    private static final double ARC_CEILING_MARGIN = 0.5;
    /** Minimum arc height (blocks) even in tight spaces. */
    private static final double ARC_PEAK_MIN    = 0.3;

    // -----------------------------------------------------------------------
    // Headroom detection
    // -----------------------------------------------------------------------
    private static final int    HEADROOM_SAMPLES  = 6;
    private static final double HEADROOM_CAST_MAX = 25.0;

    // -----------------------------------------------------------------------
    // Constructors
    // -----------------------------------------------------------------------

    public AbstractLobbingProjectile2(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected AbstractLobbingProjectile2(EntityType<? extends Projectile> type,
                                        double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public AbstractLobbingProjectile2(EntityType<? extends Projectile> type,
                                     LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - 0.1F, shooter.getZ(), level);
        this.setOwner(shooter);
    }

    // -----------------------------------------------------------------------
    // Synched data
    // -----------------------------------------------------------------------

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TARGET_POS_X, 0F);
        entityData.define(TARGET_POS_Y, 0F);
        entityData.define(TARGET_POS_Z, 0F);
    }

    // -----------------------------------------------------------------------
    // NBT
    // -----------------------------------------------------------------------

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("TargetPosX", (float) getTargetPos().x());
        tag.putFloat("TargetPosY", (float) getTargetPos().y());
        tag.putFloat("TargetPosZ", (float) getTargetPos().z());
        tag.putBoolean("SplashProjectile", isSplash());
        tag.putDouble("SplashDamage", getSplashDamage());
        tag.putDouble("SplashRadius", getSplashRadius());
        tag.putDouble("Friction", getFriction());
        tag.putDouble("Weight", getWeight());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setTargetPos(new Vec3(
                tag.getFloat("TargetPosX"),
                tag.getFloat("TargetPosY"),
                tag.getFloat("TargetPosZ")
        ));
        shouldSplash(tag.getBoolean("SplashProjectile"));
        setSplashDamage(tag.getDouble("SplashDamage"));
        setSplashRadius(tag.getDouble("SplashRadius"));
        setFriction(tag.getDouble("Friction"));
        setWeight(tag.getDouble("Weight"));
    }

    @Override
    protected float getEyeHeight(@NotNull Pose pPose, @NotNull EntityDimensions pSize) {
        return 0.13F;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Tuning overrides — subclasses can adjust these per plant type
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Distance threshold (blocks) inside which a direct shot is fired
     * instead of a lob arc. Override per subclass to taste.
     */
    protected double getDirectShotRange() { return 5.0; }

    // ═══════════════════════════════════════════════════════════════════════
    // Headroom detection
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Casts HEADROOM_SAMPLES short rays straight up at evenly-spaced points
     * along the shooter-to-target line and returns the minimum clearance found.
     */
    protected double measureHeadroom(Level level, Vec3 from, Vec3 to) {
        double minHeadroom = HEADROOM_CAST_MAX;
        for (int i = 0; i <= HEADROOM_SAMPLES; i++) {
            double t = (double) i / HEADROOM_SAMPLES;
            Vec3 base = new Vec3(
                    Mth.lerp(t, from.x, to.x),
                    Mth.lerp(t, from.y, to.y),
                    Mth.lerp(t, from.z, to.z)
            );
            HitResult hit = level.clip(new ClipContext(
                    base, base.add(0, HEADROOM_CAST_MAX, 0),
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this
            ));
            double clearance = (hit.getType() == HitResult.Type.BLOCK)
                    ? hit.getLocation().y - base.y
                    : HEADROOM_CAST_MAX;
            if (clearance < minHeadroom) minHeadroom = clearance;
        }
        return minHeadroom;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Arc solver — peak-height driven
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Computes the desired arc peak height (in world Y) for a given horizontal
     * distance and available headroom.
     *
     * <ul>
     *   <li>Peak scales linearly from {@value #ARC_PEAK_CLOSE} blocks at close
     *       range up to {@value #ARC_PEAK_FAR} blocks at
     *       {@value #ARC_PEAK_FAR_DIST} blocks distance.</li>
     *   <li>The result is then clamped to {@code headroom - ARC_CEILING_MARGIN}
     *       so the arc never hits the ceiling.</li>
     *   <li>Always at least {@value #ARC_PEAK_MIN} blocks above origin.</li>
     * </ul>
     *
     * @param originY  Y of the projectile spawn point
     * @param hDist    horizontal distance to target
     * @param headroom vertical clearance above the path from measureHeadroom()
     * @return         desired world-Y of the arc apex
     */
    protected double computeDesiredPeakY(double originY, double hDist, double headroom) {
        double directRange = getDirectShotRange();
        double distT = Mth.clamp(
                (hDist - directRange) / (ARC_PEAK_FAR_DIST - directRange), 0.0, 1.0);
        double distPeak = ARC_PEAK_CLOSE + distT * (ARC_PEAK_FAR - ARC_PEAK_CLOSE);

        // Cap by headroom, keep at least ARC_PEAK_MIN
        double maxAllowed = Math.max(ARC_PEAK_MIN, headroom - ARC_CEILING_MARGIN);
        double finalPeak  = Math.min(distPeak, maxAllowed);

        return originY + finalPeak;
    }

    /**
     * Finds the initial vertical speed {@code vy0} (blocks/tick) needed so
     * the projectile's apex reaches {@code targetPeakY} under drag and gravity.
     *
     * <p>Uses binary search over {@code vy0 ∈ [0.001, 5.0]}.
     *
     * @param originY     Y of the spawn point
     * @param targetPeakY desired world-Y of the apex
     * @return            vy0 in blocks/tick
     */
    private double solveVy0ForPeak(double originY, double targetPeakY) {
        double low = 0.001, high = 5.0;
        for (int i = 0; i < 60; i++) {
            double mid = (low + high) / 2.0;
            double vy = mid, py = originY, peak = originY;
            for (int t = 0; t < 300; t++) {
//                vy = vy * DRAG - GRAVITY;
                vy = vy * getFriction() - getWeight();
                py += vy;
                if (py > peak) peak = py;
                if (vy < 0) break;
            }
            if (peak < targetPeakY) low = mid;
            else                    high = mid;
        }
        return (low + high) / 2.0;
    }

    /**
     * Solves a complete lob arc from {@code origin} to {@code target} whose
     * apex reaches {@code desiredPeakY}.
     *
     * <h3>How it works</h3>
     * <ol>
     *   <li>Binary-search for the initial vertical speed {@code vy0} that
     *       produces the desired apex height.</li>
     *   <li>Simulate that {@code vy0} forward to find the tick {@code T} at
     *       which the projectile descends through {@code target.y}.</li>
     *   <li>Compute the horizontal speed {@code vh = hDist / hFactor(T)} that
     *       covers the horizontal distance in exactly {@code T} ticks.</li>
     * </ol>
     *
     * <p>Because {@code vy0} and {@code vh} are solved independently, the
     * resulting speed can be anything. Unlike the old pitch-range solver this
     * approach directly controls the <em>shape</em> of the arc (peak height)
     * rather than the angle, which is what actually governs how the arc looks.
     *
     * @param origin       projectile spawn position
     * @param target       aim point (enemy body centre, already predicted)
     * @param maxTicks     flight-time search horizon
     * @param desiredPeakY desired world-Y of the arc apex
     * @return             launch velocity, or {@code null} if hDist is zero
     */
    @Nullable
    public Vec3 calculateLobVelocity(Vec3 origin, Vec3 target,
                                     int maxTicks, double desiredPeakY) {
        double dx    = target.x - origin.x;
        double dz    = target.z - origin.z;
        double hDist = Math.sqrt(dx * dx + dz * dz);
        if (hDist < 1e-9) return null;

        double yaw = Math.atan2(-dx, dz);

        // 1. Clamp peak so it's always above origin
        double clampedPeak = Math.max(desiredPeakY, origin.y + ARC_PEAK_MIN);

        // 2. Solve vy0 that reaches clampedPeak
        double vy0 = solveVy0ForPeak(origin.y, clampedPeak);

        // 3. Simulate vy0 forward to find landing tick T
        double vy = vy0, py = origin.y;
        int T = maxTicks;
        for (int t = 1; t <= maxTicks; t++) {
//            vy = vy * DRAG - GRAVITY;
            vy = vy * getFriction() - getWeight();
            py += vy;
            if (py <= target.y && vy < 0) { T = t; break; }
        }

        // 4. Horizontal speed to cover hDist in T ticks under drag
        //    hFactor = drag * (1 - drag^T) / (1 - drag)
//        double hFactor = DRAG * (1.0 - Math.pow(DRAG, T)) / (1.0 - DRAG);
        double hFactor = getFriction() * (1.0 - Math.pow(getFriction(), T)) / (1.0 - getFriction());
        if (hFactor < 1e-9) return null;
        double vh = hDist / hFactor;

        return new Vec3(-Math.sin(yaw) * vh, vy0, Math.cos(yaw) * vh);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Flight-time estimation
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Simulates the trajectory tick-by-tick and returns the tick on which it
     * descends through {@code targetY}.
     */
    private int estimateFlightTime(Vec3 origin, Vec3 vel, double targetY, int maxTicks) {
        double px = origin.x, py = origin.y, pz = origin.z;
        double vx = vel.x,    vy = vel.y,    vz = vel.z;
        for (int t = 1; t <= maxTicks; t++) {
//            vx *= DRAG; vy *= DRAG; vz *= DRAG;
//            vy -= GRAVITY;
            vx *= getFriction(); vy *= getFriction(); vz *= getFriction();
            vy -= getWeight();
            px += vx; py += vy; pz += vz;
            if (py <= targetY && vy < 0) return t;
        }
        return maxTicks;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Moving-target prediction
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Predicts where {@code enemy} will be when the arc arrives, using a
     * three-pass XZ-only iterative lead.
     *
     * <h3>Why XZ-only?</h3>
     * {@code getDeltaMovement().y} of a grounded entity is typically −0.08
     * (Minecraft's resting gravity step).  Using that value directly predicted
     * the target 2–3 blocks <em>underground</em> at long range, causing every
     * shot to land just behind the target's feet.  Ignoring the Y component
     * entirely — and always aiming at body-centre Y — completely eliminates
     * that error for grounded targets while still leading properly for jumping
     * or airborne ones (because we aim at the body-centre Y at the time of
     * the shot, which is correct for on-ground targets and a good approximation
     * for airborne ones).
     *
     * <h3>Stationary guard</h3>
     * If the enemy's XZ speed is below 0.001 blocks²/tick² (≈ 0.032 blocks/tick)
     * the method returns the current body centre directly, skipping all passes
     * and avoiding any drift from scaling a near-zero vector.
     */
    protected Vec3 predictTargetPosition(Vec3 spawnPos, LivingEntity enemy,
                                         double headroom, int maxTicks) {
        Vec3   enemyVel  = enemy.getDeltaMovement();
        Vec3   enemyFeet = enemy.position();
        double bodyOffY  = enemy.getBbHeight() / 2.0;
        Vec3   currentAim = enemyFeet.add(0, bodyOffY, 0);

        // Only lead if the enemy has meaningful horizontal movement.
        // Ignoring Y avoids the grounded-gravity-step contamination bug.
        double xzSpeedSq = enemyVel.x * enemyVel.x + enemyVel.z * enemyVel.z;
        if (xzSpeedSq < 0.001) return currentAim;

        // Helper: solve arc + get flight time for a given aim point
        // (uses current hDist to compute peak, so peak scales with the
        //  actual launch distance after each prediction step)
        Vec3 aim = currentAim;
        for (int pass = 0; pass < 3; pass++) {
            double hDist = Math.sqrt(
                    (aim.x - spawnPos.x) * (aim.x - spawnPos.x) +
                            (aim.z - spawnPos.z) * (aim.z - spawnPos.z));
            double peakY = computeDesiredPeakY(spawnPos.y, hDist, headroom);
            Vec3 vel     = calculateLobVelocity(spawnPos, aim, maxTicks, peakY);
            if (vel == null) break;

            int T = estimateFlightTime(spawnPos, vel, aim.y, maxTicks);

            // Advance enemy horizontally only — keep Y at body-centre height
            Vec3 nextFeet = enemyFeet.add(enemyVel.x * T, 0, enemyVel.z * T);
            aim = nextFeet.add(0, bodyOffY, 0);
        }
        return aim;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // lobProjectile — main entry point
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Launches this projectile at the shooter's current mob target.
     *
     * <p><b>Close range (≤ {@link #getDirectShotRange()} blocks):</b> fires
     * straight at the target's body centre — no arc, no prediction.
     *
     * <p><b>Far range:</b>
     * <ol>
     *   <li>Measure headroom along the shooter→target line.</li>
     *   <li>Compute desired arc peak from distance + headroom.</li>
     *   <li>Predict where the target will be when the arc arrives
     *       (three-pass XZ lead; skipped for stationary targets).</li>
     *   <li>Solve and fire the arc.</li>
     * </ol>
     */
    public void lobProjectile(Entity shooter, float velocity,
                              double damage, double distToShooter) {
        setBaseDamage(damage);

        if (!(shooter instanceof Mob mob) || mob.getTarget() == null) return;

        LivingEntity enemy = mob.getTarget();

        // ── 1. Scale velocity (BasePlant-aware) ──────────────────────────
        float  scaledVelocity   = velocity;
        double spawnOffsetScale = 0.0;

        if (shooter instanceof BasePlant plant) {
            double followRange = plant.getFollowRange();
            double rangeRatio  = Mth.clamp(distToShooter / (followRange / 2.0), 0.1, 3.0);
            scaledVelocity = (float) Mth.clamp(velocity * rangeRatio, 1.0, 10.0);

            if (plant.distanceToSqr(enemy) < Mth.square(2)) {
                spawnOffsetScale = -1.0;
                setBlockCollision(false);
            }
        }

        // ── 2. Spawn position ────────────────────────────────────────────
        Vec3 eye      = shooter.getEyePosition();
        Vec3 lookDir  = Vec3.directionFromRotation(shooter.getXRot(), shooter.getYRot());
        Vec3 spawnPos = eye
                .add(lookDir.multiply(spawnOffsetScale, 0, spawnOffsetScale))
                .add(0, 0.1, 0);
        setPos(spawnPos.x, spawnPos.y, spawnPos.z);

        Vec3 enemyCentre = enemy.position().add(0, enemy.getBbHeight() / 2.0, 0);

        // ── 3. Direct shot for close targets ─────────────────────────────
        if (distToShooter <= getDirectShotRange()) {
            Vec3 dir = enemyCentre.subtract(spawnPos).normalize();
            setDeltaMovement(dir.scale(scaledVelocity));
            setTargetPos(enemyCentre);
            setYRot((float)  Math.toDegrees(Math.atan2(-dir.x, dir.z)));
            setXRot((float) -Math.toDegrees(Math.atan2(dir.y,
                    Math.sqrt(dir.x * dir.x + dir.z * dir.z))));
            return;
        }

        // ── 4. Headroom scan ─────────────────────────────────────────────
        double headroom = measureHeadroom(level(), spawnPos, enemyCentre);

        // ── 5. Predict target position at impact ─────────────────────────
        Vec3 predictedTarget = predictTargetPosition(spawnPos, enemy, headroom, 200);
        setTargetPos(predictedTarget);

        // ── 6. Compute peak Y for the final aim point ─────────────────────
        double hDist = Math.sqrt(
                (predictedTarget.x - spawnPos.x) * (predictedTarget.x - spawnPos.x) +
                        (predictedTarget.z - spawnPos.z) * (predictedTarget.z - spawnPos.z));
        double peakY = computeDesiredPeakY(spawnPos.y, hDist, headroom);

        // ── 7. Solve and fire the arc ─────────────────────────────────────
        Vec3 vel = calculateLobVelocity(spawnPos, predictedTarget, 200, peakY);

        if (vel != null) {
            setDeltaMovement(vel);
            setYRot((float)  Math.toDegrees(Math.atan2(-vel.x, vel.z)));
            setXRot((float) -Math.toDegrees(Math.atan2(vel.y,
                    Math.sqrt(vel.x * vel.x + vel.z * vel.z))));
        } else {
            // Fallback: direct shot (hDist was somehow zero after prediction)
            Vec3 dir = predictedTarget.subtract(spawnPos).normalize();
            setDeltaMovement(dir.scale(scaledVelocity));
        }
    }

    public void setup(int i) { }

    // -----------------------------------------------------------------------
    // Tick — unchanged from original
    //
    // NOTE: new Vec3(0,-weight,0).normalize().scale(0.05) always equals
    // (0,-0.05,0) regardless of `weight` because normalize() on a pure-Y
    // vector is always (0,±1,0).  GRAVITY = 0.05 matches this exactly.
    // If you ever change this expression, update GRAVITY to match.
    // -----------------------------------------------------------------------

    @Override
    public void tick() {
        BlockPos   blockpos   = blockPosition();
        BlockState blockstate = level().getBlockState(blockpos);

        if (!blockstate.isAir()) {
            VoxelShape voxelshape = blockstate.getCollisionShape(level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = position();
                for (AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(vec31)) {
                        inGround = true;
                        break;
                    }
                }
            }
        }

        if (isInWaterOrRain()
                || blockstate.is(Blocks.POWDER_SNOW)
                || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType))) {
            clearFire();
        }

        if (inGround) {
            if (lastState != blockstate && shouldFall()) {
                startFalling();
            } else if (!level().isClientSide) {
                tickDespawn();
            }
            ++inGroundTime;
        } else {
            inGroundTime = 0;
            if (isRemoved()) return;

            Vec3 vec3 = getDeltaMovement();
            double d5 = vec3.x, d6 = vec3.y, d1 = vec3.z;
            double d7 = getX() + d5, d2 = getY() + d6, d3 = getZ() + d1;

            float f = 0.99F;
            if (isInWater()) {
                for (int j = 0; j < 4; ++j) {
                    float f2 = 0.25F;
                    level().addParticle(ParticleTypes.BUBBLE,
                            d7 - d5 * f2, d2 - d6 * f2, d3 - d1 * f2, d5, d6, d1);
                }
                f = getWaterInertia();
            }

            setDeltaMovement(vec3.scale(f));

            if (!isNoGravity() && !isNoPhysics()) {
                Vec3 vec4 = new Vec3(0, -getWeight(), 0);
                setDeltaMovement(getDeltaMovement().add(vec4.normalize().scale(0.05)));
            }

            setPos(position().add(getDeltaMovement()));
            checkInsideBlocks();
        }

        super.tick();
    }

    protected float getWaterInertia() { return 0.85F; }

    // -----------------------------------------------------------------------
    // Hit detection — unchanged from original
    // -----------------------------------------------------------------------

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(
                level(), this,
                startVec.add(getBoundingBox().deflate(0.25).getCenter()),
                endVec,
                getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()).inflate(1),
                this::canHitEntity);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
            Entity entity = result.getEntity();
            if (isSplash()) {
                List<Mob> list = level().getEntitiesOfClass(Mob.class,
                        new AABB(blockPosition()).inflate(getSplashRadius()),
                        c -> MobUtil.canHitTarget(this, c));
                for (Mob mob : list)
                    if (mob != entity)
                        MobUtil.customHurt(mob, getDamageSource(), (float) getSplashDamage());
            }
            super.onHitEntity(result);
        }
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        if (!getHitTrigger()) {
            super.onHitBlock(result);
            if (isSplash()) {
                List<Mob> list = level().getEntitiesOfClass(Mob.class,
                        new AABB(blockPosition()).inflate(getSplashRadius()),
                        c -> MobUtil.canHitTarget(this, c));
                for (Mob mob : list)
                    MobUtil.customHurt(mob, getDamageSource(), (float) getSplashDamage());
            }
        }
    }

    // -----------------------------------------------------------------------
    // Getters / Setters
    // -----------------------------------------------------------------------

    public Vec3 getTargetPos() {
        return new Vec3(entityData.get(TARGET_POS_X),
                entityData.get(TARGET_POS_Y),
                entityData.get(TARGET_POS_Z));
    }
    public void setTargetPos(Vec3 pos) {
        entityData.set(TARGET_POS_X, (float) pos.x);
        entityData.set(TARGET_POS_Y, (float) pos.y);
        entityData.set(TARGET_POS_Z, (float) pos.z);
    }

    public boolean isSplash()                   { return isSplash; }
    public void shouldSplash(boolean splash)    { isSplash = splash; }

    public double getSplashDamage()             { return splashDamage; }
    public void setSplashDamage(double damage)  { splashDamage = damage; }

    public double getSplashRadius()             { return splashRadius; }
    public void setSplashRadius(double radius)  { this.splashRadius = radius; }

    public double getFriction()                 { return friction; }
    public void setFriction(double friction)    { this.friction = friction; }

    public double getWeight()                   { return weight; }
    public void setWeight(double weight)        { this.weight = weight; }
}