package nokunami.floral_warfare.api;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.function.Function;

import static java.lang.Math.*;

public class MathFunc {

    /**
     * Returns the distance to the entity.
     */
    public static float distanceTo(Vec3 pos1, Vec3 pos2) {
        float x = (float) (pos1.x - pos2.x);
        float y = (float) (pos1.y - pos2.y);
        float z = (float) (pos1.z - pos2.z);
        return Mth.sqrt(x * x + y * y + z * z);
    }

    /**
     * Gets the squared distance to the position.
     */
    public static double distanceToSqr(double x, double y, double z, double pX, double pY, double pZ) {
        double d0 = x - pX;
        double d1 = y - pY;
        double d2 = z - pZ;
        return d0 * d0 + d1 * d1 + d2 * d2;
    }

    public static Vec2 rotationFromDirection(Vec3 vector) {
        float pitch = (float) Math.asin(vector.y);
        float yaw = (float) Math.atan2(vector.x, vector.z);
        return new Vec2(pitch, yaw);
    }
}
