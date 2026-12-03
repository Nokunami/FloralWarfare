package nokunami.floral_warfare.api.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

public interface FWEntityGetter {

    static <T extends Entity> Set<T> getEntitiesInSphere(Entity entity, Class<T> tClass, double range) {
        return getEntitiesInSphere(entity, tClass, range, EntitySelector.NO_SPECTATORS);
    }

    static <T extends Entity> Set<T> getEntitiesInSphere(Entity entity, Class<T> tClass, double range, Predicate<Entity> filter) {
        Vec3 origin = entity.getEyePosition();
        Vec3 direction = Vec3.directionFromRotation(entity.getXRot(), entity.getYRot());
        double cosHalfAngle = Math.cos(Math.toRadians((double) 360 / 2));

        AABB bounds = new AABB(
                origin.x - range, origin.y - range, origin.z - range,
                origin.x + range, origin.y + range, origin.z + range
        );

        Set<T> hitSet = new HashSet<>(entity.level().getEntitiesOfClass(tClass, bounds, filter.and(
                e -> {
                    Vec3 toTarget = e.getEyePosition().subtract(origin);
                    double distance = toTarget.length();
                    if (distance > range || distance < 1.0E-4) return false;

                    Vec3 toTargetNormalized = toTarget.scale(1 / distance);
                    return direction.dot(toTargetNormalized) >= cosHalfAngle;
                }
        )));
        hitSet.remove((T) entity);
        return hitSet;
    }

    static <T extends Entity> Set<T> getEntitiesInDegrees(LivingEntity entity, Class<T> tClass, double range, double angleDegrees) {
        return getEntitiesInDegrees(entity, tClass, range, angleDegrees, EntitySelector.NO_SPECTATORS);
    }

    static <T extends Entity> Set<T> getEntitiesInDegrees(LivingEntity entity, Class<T> tClass, double range, double angleDegrees, Predicate<Entity> filter) {
        Vec3 origin = entity.getEyePosition();
        Vec3 direction = Vec3.directionFromRotation(entity.getXRot(), entity.yHeadRot);
        double cosHalfAngle = Math.cos(Math.toRadians(angleDegrees / 2.0));

        AABB bounds = new AABB(
                origin.x - range, origin.y - range, origin.z - range,
                origin.x + range, origin.y + range, origin.z + range
        );

        Set<T> hitSet = new HashSet<>(entity.level().getEntitiesOfClass(tClass, bounds, filter.and(
                e -> {
                    Vec3 toTarget = e.getEyePosition().subtract(origin);
                    double distance = toTarget.length();
                    if (distance > range || distance < 1.0E-4) return false;

                    Vec3 toTargetNormalized = toTarget.scale(1 / distance);
                    return direction.dot(toTargetNormalized) >= cosHalfAngle;
                }
        )));
        hitSet.remove((T) entity);
        return hitSet;
    }
}
