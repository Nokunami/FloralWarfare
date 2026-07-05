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

    public enum Easing {
        easeInSine(x -> 1 - cos(x * PI) / 2),
        easeOutSine(x -> sin(x * PI) / 2),
        easeInOutSine(x -> -(cos(PI * x) - 1) / 2),
        easeInQuad(x -> x * x),
        easeOutQuad(x -> 1 - (1 - x) * (1 - x)),
        easeInOutQuad(x -> x < 0.5 ? 2 * x * x : 1 - pow(-2 * x + 2, 2) / 2),
        easeInCubic(x -> x * x * x),
        easeOutCubic(x -> 1 - pow(1 - x, 3)),
        easeInOutCubic(x -> x < 0.5 ? 4 * x * x * x : 1 - pow(-2 * x + 2, 3) / 2),
        easeInQuart(x -> x * x * x * x),
        easeOutQuart(x -> 1 - pow(1 - x, 4)),
        easeInOutQuart(x -> x < 0.5 ? 8 * x * x * x * x : 1 - pow(-2 * x + 2, 4) / 2),
        easeInQuint(x -> x * x * x * x * x),
        easeOutQuint(x -> 1 - pow(1 - x, 5)),
        easeInOutQuint(x -> x < 0.5 ? 16 * x * x * x * x * x : 1 - pow(-2 * x + 2, 5) / 2),
        easeInExpo(x -> x == 0 ? 0 : pow(2, 10 * x - 10)),
        easeOutExpo(x -> x == 1 ? 1 : 1 - pow(2, -10 * x)),
        easeInOutExpo(x -> x == 0 ? 0 : x == 1 ? 1 : x < 0.5 ? pow(2, 20 * x - 10) / 2 : (2 - pow(2, -20 * x + 10)) / 2),
        easeInCirc(x -> 1 - sqrt(1 - pow(x, 2))),
        easeOutCirc(x -> sqrt(1 - pow(x - 1, 2))),
        easeInOutCirc(x -> x < 0.5 ? (1 - sqrt(1 - pow(2 * x, 2))) / 2 : (sqrt(1 - pow(-2 * x + 2, 2)) + 1) / 2),
        easeInBack(x -> 2.70158 * x * x * x - 1.70158 * x * x),
        easeOutBack(x -> 1 + 2.70158 * pow(x - 1, 3) + 1.70158 * pow(x - 1, 2)),
        easeInOutBack(x -> x < 0.5 ? (pow(2 * x, 2) * ((1.70158 * 1.525 + 1) * 2 * x - 1.70158 * 1.525)) / 2 : (pow(2 * x - 2, 2) * ((1.70158 * 1.525 + 1) * (x * 2 - 2) + 1.70158 * 1.525) + 2) / 2),
        easeInElastic(x -> x == 0 ? 0 : x == 1 ? 1 : -pow(2, 10 * x - 10) * sin((x * 10 - 10.75) * ((2 * PI) / 3))),
        easeOutElastic(x -> x == 0 ? 0 : x == 1 ? 1 : pow(2, -10 * x) * sin((x * 10 - 0.75) * ((2 * PI) / 3)) + 1),
        easeInOutElastic(x -> x == 0 ? 0 : x == 1 ? 1 : x < 0.5 ? -(pow(2, 20 * x - 10) * sin((20 * x - 11.125) * ((2 * PI) / 4.5))) / 2 : (pow(2, -20 * x + 10) * sin((20 * x - 11.125) * ((2 * PI) / 4.5))) / 2 + 1);

        final Function<Double, Number> function;
        Easing(Function<Double, Number> function) {
            this.function = function;
        }

        public Function<Double, Number> getFunction() {
            return function;
        }

        public float apply(float value) { return getFunction().apply((double) value).floatValue(); }
        public double apply(double value) { return getFunction().apply(value).doubleValue(); }
    }
}
