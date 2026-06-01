package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * TrajectoryUtil — projectile trajectory helpers for Minecraft Forge 1.20.1
 *
 * Minecraft projectile physics recap:
 *   - Each tick: velocity *= drag, then velocity.y -= gravity
 *   - Default arrow:  drag = 0.99, gravity = 0.05  (per tick)
 *   - Default snowball/egg: drag = 0.99, gravity = 0.03
 *   - Fireball:       drag = 0.95, gravity = 0.0
 *   - ThrownPotion:   drag = 0.99, gravity = 0.05
 *
 * All positions are in blocks (doubles). Time is measured in ticks.
 */
public final class TrajectoryUtil {

    // -----------------------------------------------------------------------
    // Common physics constants (vanilla values)
    // -----------------------------------------------------------------------

    public static final double GRAVITY_ARROW       = 0.05;
    public static final double GRAVITY_THROWABLE   = 0.03;   // snowball, egg, potion
    public static final double GRAVITY_NONE        = 0.0;    // fireball

    public static final double DRAG_NORMAL         = 0.99;   // most projectiles
    public static final double DRAG_FIREBALL       = 0.95;

    // -----------------------------------------------------------------------
    // Core simulation
    // -----------------------------------------------------------------------

    /**
     * Simulates a projectile step-by-step and returns the position at each tick.
     *
     * @param origin      starting position (block coords)
     * @param velocity    initial velocity vector (blocks/tick)
     * @param drag        velocity multiplier applied each tick (e.g. 0.99)
     * @param gravity     downward acceleration applied each tick (e.g. 0.05)
     * @param maxTicks    maximum number of ticks to simulate
     * @return            array of positions, index 0 = origin (tick 0)
     */
    public static Vec3[] simulatePath(Vec3 origin, Vec3 velocity,
                                      double drag, double gravity,
                                      int maxTicks) {
        Vec3[] path = new Vec3[maxTicks + 1];
        Vec3 pos = origin;
        Vec3 vel = velocity;

        path[0] = pos;

        for (int t = 1; t <= maxTicks; t++) {
            // Minecraft applies drag first, then gravity
            vel = new Vec3(vel.x * drag,
                    vel.y * drag - gravity,
                    vel.z * drag);
            pos = pos.add(vel);
            path[t] = pos;
        }

        return path;
    }

    /**
     * Returns only the final landing position (Y ≤ targetY) or the
     * position after maxTicks if the projectile never reaches that height.
     *
     * @param origin    launch position
     * @param velocity  initial velocity
     * @param drag      per-tick drag coefficient
     * @param gravity   per-tick downward acceleration
     * @param targetY   Y level considered "ground" (stop condition)
     * @param maxTicks  safety cap
     * @return          estimated impact position
     */
    public static Vec3 getImpactPosition(Vec3 origin, Vec3 velocity,
                                         double drag, double gravity,
                                         double targetY, int maxTicks) {
        Vec3 pos = origin;
        Vec3 vel = velocity;
        Vec3 prev = pos;

        for (int t = 1; t <= maxTicks; t++) {
            vel = new Vec3(vel.x * drag,
                    vel.y * drag - gravity,
                    vel.z * drag);
            prev = pos;
            pos = pos.add(vel);

            if (pos.y <= targetY) {
                // Interpolate to find the exact crossing point
                double fraction = (prev.y - targetY) / (prev.y - pos.y);
                return prev.lerp(pos, fraction);
            }
        }

        return pos; // never hit targetY within maxTicks
    }

    // -----------------------------------------------------------------------
    // Aim calculation — "what velocity do I need to hit a target?"
    // -----------------------------------------------------------------------

    /**
     * Calculates the launch velocity needed to hit a target position,
     * given a fixed projectile speed (magnitude) and physics constants.
     *
     * Uses a binary-search approach on the pitch angle to find a solution.
     * Returns null if no valid arc exists within the given constraints.
     *
     * @param shooterEye  position of the shooter's eye (launch point)
     * @param target      position to hit
     * @param speed       scalar speed of the projectile (blocks/tick)
     * @param drag        per-tick drag coefficient
     * @param gravity     per-tick gravity
     * @param maxTicks    maximum flight time to consider
     * @return            velocity vector to launch the projectile, or null
     */
    public static Vec3 calculateAimVelocity(Vec3 shooterEye, Vec3 target,
                                            double speed, double drag,
                                            double gravity, int maxTicks) {
        Vec3 delta = target.subtract(shooterEye);
        double horizontalDist = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
        double yaw = Math.atan2(-delta.x, delta.z); // Minecraft yaw

        // Binary search on pitch angle
        double low  = -Math.PI / 2;
        double high =  Math.PI / 2;
        Vec3 bestVelocity = null;
        double bestError  = Double.MAX_VALUE;

        for (int iter = 0; iter < 120; iter++) {
            double mid = (low + high) / 2.0;

            double vx = -Math.sin(yaw) * Math.cos(mid) * speed;
            double vy =  Math.sin(mid) * speed;
            double vz =  Math.cos(yaw) * Math.cos(mid) * speed;

            Vec3 vel = new Vec3(vx, vy, vz);
            Vec3 impactRaw = getImpactPosition(
                    shooterEye, vel, drag, gravity, target.y, maxTicks);

            double hError = horizontalDist
                    - Math.sqrt(Math.pow(impactRaw.x - shooterEye.x, 2)
                    + Math.pow(impactRaw.z - shooterEye.z, 2));

            if (Math.abs(hError) < Math.abs(bestError)) {
                bestError    = hError;
                bestVelocity = vel;
            }

            if (hError > 0) high = mid;
            else            low  = mid;

            if (Math.abs(hError) < 0.01) break; // good enough
        }

        return bestVelocity;
    }

    // -----------------------------------------------------------------------
    // Convenience wrappers for vanilla projectile types
    // -----------------------------------------------------------------------

    /** Simulate an arrow (drag=0.99, gravity=0.05). */
    public static Vec3[] simulateArrow(Vec3 origin, Vec3 velocity, int maxTicks) {
        return simulatePath(origin, velocity, DRAG_NORMAL, GRAVITY_ARROW, maxTicks);
    }

    /** Simulate a thrown snowball / egg / potion (drag=0.99, gravity=0.03). */
    public static Vec3[] simulateThrowable(Vec3 origin, Vec3 velocity, int maxTicks) {
        return simulatePath(origin, velocity, DRAG_NORMAL, GRAVITY_THROWABLE, maxTicks);
    }

    /** Aim an arrow at a target given a power multiplier (0.0–1.0 → 0–3 blocks/tick). */
    public static Vec3 aimArrow(Vec3 shooterEye, Vec3 target, double power) {
        double speed = power * 3.0; // vanilla bow: full draw = 3 blocks/tick
        return calculateAimVelocity(
                shooterEye, target, speed, DRAG_NORMAL, GRAVITY_ARROW, 200);
    }

    // -----------------------------------------------------------------------
    // Entity helpers
    // -----------------------------------------------------------------------

    /**
     * Returns the eye-level position of an entity as a Vec3,
     * convenient as the launch origin for projectiles.
     */
    public static Vec3 getEyePosition(Entity entity) {
        return entity.getEyePosition();
    }

    /**
     * Builds a velocity vector from yaw/pitch angles and a speed scalar.
     * Angles should be in radians.
     *
     * @param yawRad   horizontal angle (0 = south / +Z)
     * @param pitchRad vertical angle (negative = upward in standard math,
     *                 but Minecraft stores pitch inverted; pass raw look angle)
     * @param speed    magnitude in blocks/tick
     */
    public static Vec3 velocityFromAngles(double yawRad, double pitchRad, double speed) {
        double cosPitch = Math.cos(pitchRad);
        return new Vec3(
                -Math.sin(yawRad) * cosPitch * speed,
                -Math.sin(pitchRad) * speed,
                Math.cos(yawRad) * cosPitch * speed
        );
    }

    // -----------------------------------------------------------------------
    // Private constructor — utility class, not instantiable
    // -----------------------------------------------------------------------
    private TrajectoryUtil() {}
}