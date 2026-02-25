package nokunami.floral_warfare.common.entity.projectile;

public class MinecraftPhysics {

    public static void main(String[] args) {
        // Inputs
        double targetHorizontalDist = 50.0;
        double targetVerticalDist = 10.0;   // Target is 10 blocks above you
        double v0 = 3.0;                    // Arrow at full charge

        // Accurate Minecraft Constants
        double gravity = 0.05;
        double drag = 0.01;                 // 1.0 - 0.99 = 0.01

        solve(targetHorizontalDist, targetVerticalDist, v0, gravity, drag);
    }

    public static void solve(double targetX, double targetY, double v0, double g, double drag) {
        double bestPitch = Double.NaN;
        double minError = Double.MAX_VALUE;

        // Loop through pitches: -90 (up) to 90 (down) per Minecraft F3 standards
        for (double pitch = -90.0; pitch <= 90.0; pitch += 0.05) {
            // Convert Minecraft pitch to standard math radians
            // Note: In MC, negative pitch is looking UP.
            double rad = Math.toRadians(-pitch);

            double vx = v0 * Math.cos(rad);
            double vy = v0 * Math.sin(rad);

            double posX = 0;
            double posY = 0;
            boolean hitFound = false;

            // Simulate up to 100 ticks (5 seconds)
            for (int tick = 0; tick < 100; tick++) {
                double prevX = posX;
                double prevY = posY;

                // 1. Update position
                posX += vx;
                posY += vy;

                // 2. Apply drag and gravity (Internal MC Order)
                vx *= (1 - drag);
                vy *= (1 - drag);
                vy -= g;

                // 3. Check for target intersection
                // We check if we passed the 'TargetX' distance this tick
                if (prevX <= targetX && posX >= targetX) {
                    // Find exactly where Y was when X was at targetX
                    double t = (targetX - prevX) / (posX - prevX);
                    double yAtTargetX = prevY + t * (posY - prevY);

                    double error = Math.abs(yAtTargetX - targetY);
                    if (error < minError) {
                        minError = error;
                        bestPitch = pitch;
                    }
                    hitFound = true;
                    break;
                }

                // Stop if we fall way below the target
                if (posY < targetY - 20 && vy < 0) break;
            }
        }

        if (!Double.isNaN(bestPitch)) {
            System.out.printf("--- Solution Found ---%n");
            System.out.printf("Minecraft Pitch: %.2f%n", bestPitch);
            System.out.printf("Vertical Error: %.4f blocks%n", minError);
            if (minError > 0.5) {
                System.out.println("Warning: Target might be out of range for this velocity.");
            }
        } else {
            System.out.println("No possible angle found for this target.");
        }
    }

    public static double findAngle(double targetX, double targetY, double v0, double g, double drag) {
        double bestPitch = Double.NaN;
        double minError = Double.MAX_VALUE;

        // Loop through pitches: -90 (up) to 90 (down) per Minecraft F3 standards
        for (double pitch = -90.0; pitch <= 90.0; pitch += 0.05) {
            // Convert Minecraft pitch to standard math radians
            // Note: In MC, negative pitch is looking UP.
            double rad = Math.toRadians(-pitch);

            double vx = v0 * Math.cos(rad);
            double vy = v0 * Math.sin(rad);

            double posX = 0;
            double posY = 0;
            boolean hitFound = false;

            // Simulate up to 100 ticks (5 seconds)
            for (int tick = 0; tick < 100; tick++) {
                double prevX = posX;
                double prevY = posY;

                // 1. Update position
                posX += vx;
                posY += vy;

                // 2. Apply drag and gravity (Internal MC Order)
                vx *= (1 - drag);
                vy *= (1 - drag);
                vy -= g;

                // 3. Check for target intersection
                // We check if we passed the 'TargetX' distance this tick
                if (prevX <= targetX && posX >= targetX) {
                    // Find exactly where Y was when X was at targetX
                    double t = (targetX - prevX) / (posX - prevX);
                    double yAtTargetX = prevY + t * (posY - prevY);

                    double error = Math.abs(yAtTargetX - targetY);
                    if (error < minError) {
                        minError = error;
                        bestPitch = pitch;
                    }
                    hitFound = true;
                    break;
                }

                // Stop if we fall way below the target
                if (posY < targetY - 20 && vy < 0) break;
            }
        }

        return bestPitch;
    }
}