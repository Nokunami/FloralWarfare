package nokunami.floral_warfare.common.entity.projectile;

public class ProjectileMotion {

//    public static void main(String[] args) {
//        // Example values
////        double range = 50.0;       // Horizontal distance (R) in meters
////        double velocity = 25.0;    // Initial velocity (v0) in m/s
////        double g = 9.81;           // Gravity in m/s^2
//
//        double range = 5.0;       // Horizontal distance (R) in meters
//        double velocity = 50;    // Initial velocity (v0) in m/s
//        double g = 9.81 * 2.9;           // Gravity in m/s^2
//
//        findLaunchAngles(range, velocity, g);
//    }

    /**
     * Calculates and prints the two possible launch angles for a given range and velocity.
     */
    public static void findLaunchAngles(double R, double v0, double g) {
        // 1. Calculate the value for sin(2θ)
        // Formula: sin(2θ) = (R * g) / v0^2
        double sin2Theta = (R * g) / Math.pow(v0, 2);

        // Check if the range is physically possible with the given velocity
        if (sin2Theta > 1.0) {
            System.out.println("The requested range is out of reach for the given velocity.");
            return;
        }

        // 2. Find 2θ using arcsin (Result is in radians)
        double twoThetaRadians = Math.asin(sin2Theta);

        // 3. Solve for θ (First angle)
        double theta1Radians = twoThetaRadians / 2.0;

        // Convert to degrees for readability
        double theta1Degrees = Math.toDegrees(theta1Radians);
        double theta2Degrees = 90.0 - theta1Degrees;

        // Output results
        System.out.printf("Results for Range: %.2fm at Velocity: %.2fm/s%n", R, v0);
        System.out.printf("Primary Angle (θ₁): %.2f°%n", theta1Degrees);
        System.out.printf("Complementary Angle (θ₂): %.2f°%n", theta2Degrees);
    }

}
