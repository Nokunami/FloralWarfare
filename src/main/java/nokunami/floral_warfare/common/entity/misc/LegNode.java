package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class LegNode {
    public final Vec3 restingPos;
    public Vec3 pos;
    public Vec3 step;
    public Vec3 target;
    public int ticks;
    public int duration = 6;
    public boolean stepping = false;

    public LegNode(Vec3 restPos) { restingPos = restPos; }

    public static Vec3 findTarget(Entity entity, Vec3 vec3) {
        var yaw = Math.toRadians(entity.getYRot());
        var x = entity.getX() + (vec3.x * Math.cos(yaw) - vec3.z * Math.sin(yaw));
        var z = entity.getZ() + (vec3.x * Math.cos(yaw) + vec3.z * Math.sin(yaw));

        var from = new Vec3(x, entity.getY() + 1, z);
        var to = new Vec3(x, entity.getY() - 1, z);

        var result = entity.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        return result.getType() == HitResult.Type.BLOCK ? result.getLocation() : new Vec3(x, entity.getY(), z);
    }

    public static void update(LegNode node, Entity entity) {
        var ground = findTarget(entity, node.restingPos);

        if (node.pos == null) {
            node.pos = ground;
            return;
        }

        if (!node.stepping) {
            var dist = horizontalDistance(node.pos, ground);
            if (dist > 0.6) {
                node.stepping = true;
                node.step = node.pos;
                node.target = ground;
                node.ticks = 0;
            }
        } else {
            node.ticks++;
            var progress = node.ticks / (float) node.duration;

            if (progress >= 1) {
                node.pos = node.target;
                node.stepping = false;
            } else {
                var flat = node.step.lerp(node.target, progress);
                var lift = Math.sin(progress * Math.PI) * 0.3;
                node.pos = new Vec3(flat.x, flat.y + lift, flat.z);
            }
        }
    }

    public void update(Entity entity) {
        var ground = findTarget(entity, restingPos);

        if (pos == null) {
            pos = ground;
            return;
        }

        if (!stepping) {
            var dist = horizontalDistance(pos, ground);
            if (dist > 0.6) {
                stepping = true;
                step = pos;
                target = ground;
                ticks = 0;
            }
        } else {
            ticks++;
            var progress = ticks / (float) duration;

            if (progress >= 1) {
                pos = target;
                stepping = false;
            } else {
                var flat = step.lerp(target, progress);
                var lift = Math.sin(progress * Math.PI) * 0.3;
                pos = new Vec3(flat.x, flat.y + lift, flat.z);
            }
        }
    }

    private static double horizontalDistance(Vec3 from, Vec3 to) {
        var dx = from.x - to.x;
        var dz = from.z - to.z;
        return Math.sqrt(dx * dx + dz * dz);
    }

    public record IKResult(float upperXRot, float lowerXRot) { }

    public IKResult nodeIK(Vec3 hip, Vec3 node, double upper, double lower) {
        var dist = hip.distanceTo(node);
        var clampedDist = Math.min(dist, upper + lower - 0.001);

        var cosHipAngle = (upper * upper + clampedDist * clampedDist - lower * lower) / (2 * upper * clampedDist);
        var hipBendAngle = Math.acos(Mth.clamp(cosHipAngle, -1, 1));

        var dy = node.y - hip.y;
        var dH = Math.sqrt(node.x * node.x + node.z * node.z);
        var angle = Math.atan2(dH, -dy);

        var upperRot = angle - hipBendAngle;
        var kneeCos = (upper * upper + lower * lower - clampedDist * clampedDist) / (2 * upper * lower);
        var kneeInterior = Math.acos(Mth.clamp(kneeCos, -1, 1));
        var lowerRot = Math.PI - kneeInterior;

        return new IKResult((float) upperRot, (float) lowerRot);
    }
}