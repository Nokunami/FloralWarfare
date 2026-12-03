package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class LeLobb {
    private double drag = 0.99;
    private double gravity = 0.05;
    private double directShot = 3;
    private final Level level;

    private AbstractPlantProjectile cachedProjectile;

    public LeLobb(Level level) { this.level = level; }

    public void setCachedProjectile(AbstractPlantProjectile projectile) { cachedProjectile = projectile; }
    public void setDrag(double newDrag) { drag = newDrag; }
    public void setGravity(double newGravity) { gravity = newGravity; }
    public void setDirectShot(double newDirectShot) { directShot = newDirectShot; }


    // ------ [ CLAUD START ]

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

    /**
     * Casts HEADROOM_SAMPLES short rays straight up at evenly-spaced points
     * along the shooter-to-target line and returns the minimum clearance found.
     */
    private double measureHeadroom(Level level, Vec3 from, Vec3 to) {
        int headroomSamples = 6;
        int headroomCastMax = 25;
        double minHeadroom = headroomCastMax;
        for (int i = 0; i <= headroomSamples; i++) {
            double t = (double) i / headroomSamples;
            Vec3 base = new Vec3(
                    Mth.lerp(t, from.x, to.x),
                    Mth.lerp(t, from.y, to.y),
                    Mth.lerp(t, from.z, to.z)
            );
            HitResult hit = level.clip(new ClipContext(base, base.add(0, headroomCastMax, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, cachedProjectile));
            double clearance = (hit.getType() == HitResult.Type.BLOCK)
                    ? hit.getLocation().y - base.y
                    : headroomCastMax;
            if (clearance < minHeadroom) minHeadroom = clearance;
        }
        return minHeadroom;
    }

    // Arc solver — peak-height driven

    /**
     * Computes the desired arc peak height for a give horizontal distance, target height, and available headroom.
     * <p>
     * Peak scales linearly from {@value ARC_PEAK_CLOSE} blocks at close range up to {@value ARC_PEAK_FAR} blocks distance.<br>
     * <p>
     * Distance-based value is then raised, if necessary, so the elevated but not especially far away could otherwise end up taller than horizontal-distance ramp alone would produce, which is physically nonsensical (the arc can't land on something it never climbs above).<br>
     * <p>
     * The result is clamped to {@code  headroom - ARC} so the arc never hits the ceiling. If that clamp pushes the peak back below the target's height, the shot is impossible given the available headroom.<br>
     * <p>
     * Always at least {@value ARC_PEAK_MIN} blocks above origin.<br>
     * <p>
     * @param oY Y of the projectile spawn pos.
     * @param hDist Horizontal distance to target.
     * @param headroom Vertical clearance above the path from {@link LeLobb#measureHeadroom(Level, Vec3, Vec3)}
     * @param tY Y of Target pos.
     * @return desired Y of the arc apex
     */
    private double computeDesiredPeak(double oY, double hDist, double headroom, double tY) {
        double arcPeakClose = 1.5, arcPeakFar = 8, arcPeakFarDist = 30, arcCeilingMargin = 0.5, arcPeakMin = 0.1, minClearance = 0.5;
        double distT = Mth.clamp((hDist - directShot) / (arcPeakFarDist - directShot), 0, 1);
        double distPeak = arcPeakClose + distT * (arcPeakFar - arcPeakClose);

        double minPeakAboveOrigin = (tY - oY) + minClearance, desiredPeak = Math.max(distPeak, minPeakAboveOrigin);
        double maxAllowed = Math.max(arcPeakMin, headroom - arcCeilingMargin), finalPeak = Math.min(desiredPeak, maxAllowed);

        return oY + finalPeak;
    }

    /**
     * Whether the projectile counts as having reached {@code targetY} at
     * this instant.
     *
     * <p>For a target <em>above</em> the origin, reaching that height while
     * still climbing is a perfectly valid hit — there's no reason to force
     * every elevated shot to first climb past the target and fall back
     * down onto it, which was costing roughly 9 extra ticks of flight time
     * regardless of how tall the arc was (the near-zero-vy region around
     * any apex takes about the same number of ticks to cross, independent
     * of the apex's actual height). That extra time was pure waste, and it
     * directly hurt moving-target accuracy — a longer flight gives a
     * moving target's real trajectory more room to diverge from the
     * straight-line lead it was extrapolated from.
     *
     * <p>For a target at or below the origin — the common case — this must
     * still require descending onto it ({@code vy < 0}): the origin
     * already starts at or above that height, so an ascending-only check
     * would trigger instantly, on the very first tick.
     */
    private boolean hasLanded(double py, double vy, double targetY, double originY, double clampedPeak) {
        boolean targetNearPeak = (clampedPeak - targetY) <= 1.0;
        if (targetY > originY && targetNearPeak) return py >= targetY;
        return py <= targetY && vy < 0;
    }

//    /**
//     * Whether the projectile counts as having reached {@code targetY} at
//     * this instant.
//     *
//     * <p>For a target <em>above</em> the origin, reaching that height while
//     * still climbing is a perfectly valid hit — there's no reason to force
//     * every elevated shot to first climb past the target and fall back
//     * down onto it, which was costing roughly 9 extra ticks of flight time
//     * regardless of how tall the arc was (the near-zero-vy region around
//     * any apex takes about the same number of ticks to cross, independent
//     * of the apex's actual height). That extra time was pure waste, and it
//     * directly hurt moving-target accuracy — a longer flight gives a
//     * moving target's real trajectory more room to diverge from the
//     * straight-line lead it was extrapolated from.
//     *
//     * <p>For a target at or below the origin — the common case — this must
//     * still require descending onto it ({@code vy < 0}): the origin
//     * already starts at or above that height, so an ascending-only check
//     * would trigger instantly, on the very first tick.
//     */
//    private boolean hasLanded(double py, double vy, double targetY, double originY) {
//        if (targetY > originY) return py >= targetY;
//        return py <= targetY && vy < 0;
//    }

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
                vy = vy * drag - gravity;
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
     * <p>How it works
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
    private Vec3 calculateLobVelocity(Vec3 origin, Vec3 target, int maxTicks, double desiredPeakY) {
        double dx    = target.x - origin.x;
        double dz    = target.z - origin.z;
        double hDist = Math.sqrt(dx * dx + dz * dz);
        if (hDist < 1e-9) return null;

        double yaw = Math.atan2(-dx, dz);

        // 1. Clamp peak so it's always above origin
        double clampedPeak = Math.max(desiredPeakY, origin.y + ARC_PEAK_MIN);

        // If headroom clamped the peak back down below the target's own
        // height, there's no valid lob arc here — the shot is genuinely
        // impossible given the available clearance (e.g. a low ceiling
        // between the shooter and an elevated target). Signal that with
        // null rather than silently firing an arc that can only ever land
        // short, at wherever this too-low peak happens to be.
        if (clampedPeak <= target.y) return null;

        // 2. Solve vy0 that reaches clampedPeak
        double vy0 = solveVy0ForPeak(origin.y, clampedPeak);

        // 3. Simulate vy0 forward to find landing tick T
        double vy = vy0, py = origin.y;
        int T = maxTicks;
        for (int t = 1; t <= maxTicks; t++) {
            vy = vy * drag - gravity;
            py += vy;
            if (hasLanded(py, vy, target.y, origin.y, clampedPeak)) { T = t; break; }
        }

        // 4. Horizontal speed to cover hDist in T ticks under drag
        //    hFactor = drag * (1 - drag^T) / (1 - drag)
//        double hFactor = DRAG * (1.0 - Math.pow(DRAG, T)) / (1.0 - DRAG);
        double hFactor = drag * (1.0 - Math.pow(drag, T)) / (1.0 - drag);
        if (hFactor < 1e-9) return null;
        double vh = hDist / hFactor;

        return new Vec3(-Math.sin(yaw) * vh, vy0, Math.cos(yaw) * vh);
    }

    // Flight-time estimation
    /**
     * Simulates the trajectory tick-by-tick and returns the tick on which it
     * descends through {@code targetY}.
     */
    private int estimateFlightTime(Vec3 origin, Vec3 vel, double targetY, int maxTicks, double clampedPeak) {
        double px = origin.x, py = origin.y, pz = origin.z;
        double vx = vel.x,    vy = vel.y,    vz = vel.z;
        for (int t = 1; t <= maxTicks; t++) {
            vx *= drag; vy *= drag; vz *= drag;
            vy -= gravity;
            px += vx; py += vy; pz += vz;
            if (hasLanded(py, vy, targetY, origin.y, clampedPeak)) return t;
        }
        return maxTicks;
    }

    // Moving-target prediction
    /**
     * Predicts where {@code enemy} will be when the arc arrives, using a
     * three-pass XZ-only iterative lead.
     * <p>
     * Why XZ-only?<p>
     * {@code getDeltaMovement().y} of a grounded entity is typically −0.08
     * (Minecraft's resting gravity step).  Using that value directly predicted
     * the target 2–3 blocks <em>underground</em> at long range, causing every
     * shot to land just behind the target's feet.  Ignoring the Y component
     * entirely — and always aiming at body-centre Y — completely eliminates
     * that error for grounded targets while still leading properly for jumping
     * or airborne ones (because we aim at the body-centre Y at the time of
     * the shot, which is correct for on-ground targets and a good approximation
     * for airborne ones).
     * <p>
     * Stationary guard<p>
     * If the enemy's XZ speed is below 0.001 blocks²/tick² (≈ 0.032 blocks/tick)
     * the method returns the current body centre directly, skipping all passes
     * and avoiding any drift from scaling a near-zero vector.
     */
    private Vec3 predictTargetPosition(Vec3 spawnPos, LivingEntity enemy, double headroom, int maxTicks) {
        if (enemy == null) return Vec3.ZERO;

        Vec3   enemyVel  = enemy.getDeltaMovement();
        Vec3   enemyFeet = enemy.position();
        double bodyOffY  = enemy.getBbHeight() / 2.0;
        Vec3   currentAim = enemyFeet.add(0, bodyOffY, 0);
        if (enemy instanceof Mob mob && mob.isNoAi()) enemyVel = Vec3.ZERO;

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
            double peakY = computeDesiredPeak(spawnPos.y, hDist, headroom, aim.y);
            Vec3 vel = calculateLobVelocity(spawnPos, aim, maxTicks, peakY);
            if (vel == null) break;

            double clampedPeak = Math.max(peakY, spawnPos.y + ARC_PEAK_MIN);
            int T = estimateFlightTime(spawnPos, vel, aim.y, maxTicks, clampedPeak);

            // Advance enemy horizontally only — keep Y at body-centre height
            Vec3 nextFeet = enemyFeet.add(enemyVel.x * T, 0, enemyVel.z * T);
            aim = nextFeet.add(0, bodyOffY, 0);
        }
        return aim;
    }

    public void lobProjectile(AbstractPlantProjectile projectile, Mob shooter, double velocity, double damage) {
        lobProjectile(projectile, shooter, velocity, shooter.getTarget());
    }

    // lobProjectile — main entry point
    /**
     * Launches this projectile at the shooter's current mob target.
     *
     * <p><b>Close range (≤ {@link #directShot} blocks):</b> fires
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
    public void lobProjectile(AbstractPlantProjectile projectile, Entity shooter, double velocity, LivingEntity enemy) {
        setCachedProjectile(projectile);
        var distToShooter = shooter != null && enemy != null ? shooter.distanceTo(enemy) : 0;

        if (!(shooter instanceof Mob mob) || mob.getTarget() == null) return;

        // 1. Scale velocity
        float scaledVelocity = (float) velocity;
//        double spawnOffsetScale = 0;

//        if (shooter instanceof BasePlant plant && enemy != null) {
//            double followRange = plant.getFollowRange();
//            double rangeRatio = Mth.clamp(distToShooter / (followRange / 2), 0.1, 3);
//            scaledVelocity = (float) Mth.clamp(velocity * rangeRatio, 1, 10);
//
//            if (plant.distanceToSqr(enemy) < Mth.square(2)) {
//                spawnOffsetScale = -1;
//                projectile.setBlockCollision(false);
//            }
//        }

        // 2. Spawn position
//        Vec3 eye      = shooter.getEyePosition();
//        Vec3 lookDir  = Vec3.directionFromRotation(shooter.getXRot(), shooter.getYRot());
//        Vec3 spawnPos = eye.add(lookDir.multiply(spawnOffsetScale, 0, spawnOffsetScale)).add(0, 0.5, 0);
//        projectile.setPos(spawnPos.x, spawnPos.y, spawnPos.z);
        Vec3 spawnPos = shooter.getEyePosition();

        Vec3 enemyCentre = enemy != null ? enemy.position().add(0, enemy.getBbHeight() / 2.0, 0) : Vec3.ZERO;

        // 3. Direct shot for close targets
        if (distToShooter <= directShot) {
            Vec3 dir = enemyCentre.subtract(spawnPos).normalize();
            projectile.setDeltaMovement(dir.scale(scaledVelocity));
//            setTargetPos(enemyCentre);
            projectile.setYRot((float)  Math.toDegrees(Math.atan2(-dir.x, dir.z)));
            projectile.setXRot((float) -Math.toDegrees(Math.atan2(dir.y, Math.sqrt(dir.x * dir.x + dir.z * dir.z))));
            return;
        }

        // 4. Headroom scan
        double headroom = measureHeadroom(level, spawnPos, enemyCentre);
        // 5. Predict target position at impact
        Vec3 predictedTarget = predictTargetPosition(spawnPos, enemy, headroom, 200);
        // 6. Compute peak Y for the final aim point
        double hDist = Math.sqrt(
                (predictedTarget.x - spawnPos.x) * (predictedTarget.x - spawnPos.x) +
                        (predictedTarget.z - spawnPos.z) * (predictedTarget.z - spawnPos.z));
//        double peakY = computeDesiredPeakY(spawnPos.y, hDist, headroom);
        double peakY = computeDesiredPeak(spawnPos.y, hDist, headroom, predictedTarget.y);

        // 7. Solve and fire the arc
        Vec3 vel = calculateLobVelocity(spawnPos, predictedTarget, 200, peakY);

        if (vel != null) {
            projectile.setDeltaMovement(vel);
            projectile.setYRot((float)  Math.toDegrees(Math.atan2(-vel.x, vel.z)));
            projectile.setXRot((float) -Math.toDegrees(Math.atan2(vel.y, Math.sqrt(vel.x * vel.x + vel.z * vel.z))));
        } else {
            // Fallback: direct shot (hDist was somehow zero after prediction)
            Vec3 dir = predictedTarget.subtract(spawnPos).normalize();
            projectile.setDeltaMovement(dir.scale(scaledVelocity));
        }
    }

    // ------ [ CLAUDE END ]
}