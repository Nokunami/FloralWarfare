package nokunami.floral_warfare.api.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.function.Predicate;

public class FWProjectileUtil {

    public static EntityHitResult getEntityHitResult(Entity except, Vec3 start, Vec3 end, AABB box, Predicate<Entity> filter, double distance) {
        Level level = except.level();
        double nearest = distance;
        Entity hovered = null;
        Vec3 hoveredPos = null;

        for(Entity entity : level.getEntities(except, box, filter)) {
            AABB bb = entity.getBoundingBox().inflate(entity.getPickRadius());
            Optional<Vec3> optional = bb.clip(start, end);
            if (bb.contains(start)) {
                if (nearest >= 0.0D) {
                    hovered = entity;
                    hoveredPos = optional.orElse(start);
                    nearest = 0.0D;
                }
            } else if (optional.isPresent()) {
                Vec3 vec31 = optional.get();
                double d1 = start.distanceToSqr(vec31);
                if (d1 < nearest || nearest == 0) {
                    if (entity.getRootVehicle() == except.getRootVehicle() && !entity.canRiderInteract()) {
                        if (nearest == 0) {
                            hovered = entity;
                            hoveredPos = vec31;
                        }
                    } else {
                        hovered = entity;
                        hoveredPos = vec31;
                        nearest = d1;
                    }
                }
            }
        }

        return hovered == null ? null : new EntityHitResult(hovered, hoveredPos);
    }

    @Nullable
    public static EntityHitResult getEntityHitResult(Level level, Entity source, Vec3 from, Vec3 to, AABB pBoundingBox, Predicate<Entity> matching) {
        return getEntityHitResult(level, source, from, to, pBoundingBox, matching, computeMargin(source));
    }

    public static float computeMargin(Entity source) {
        return Math.max(0.0F, Math.min(0.3F, (source.tickCount - 2) / 20.0F));
    }

    @Nullable
    public static EntityHitResult getEntityHitResult(Level level, Entity projectile, Vec3 from, Vec3 to, AABB targetSearchArea, Predicate<Entity> matching, float entityMargin) {
        double nearest = Double.MAX_VALUE;
        Optional<Vec3> nearestLocation = Optional.empty();
        Entity entity = null;

        for(Entity entity1 : level.getEntities(projectile, targetSearchArea, matching)) {
            AABB bb = entity1.getBoundingBox().inflate(entityMargin);
//            Optional<Vec3> location = bb.clip(from, to);
            Optional<Vec3> location = extraCheck(bb, from, to, projectile, entity1);
            if (location.isPresent()) {
                double dd = from.distanceToSqr(location.get());
                if (dd < nearest) {
                    entity = entity1;
                    nearest = dd;
                    nearestLocation = location;
                }
            }
        }

        return entity == null ? null : new EntityHitResult(entity, nearestLocation.get());
    }

    // Credits: ProjectileGhostFix | https://github.com/shardmods/ProjectileGhostFix/blob/main/src/main/java/sh/lyosha/projectileghostfix/mixin/ProjectileUtilMixin.java
    private static final double VELOCITY_EPSILON_SQR = 1.0e-8;
    private static boolean enabled = true;
    private static boolean modeRaystartInside = true;
    private static boolean modeSweptVolume = true;

    private static Optional<Vec3> extraCheck(AABB inflatedBox, Vec3 rayStart, Vec3 rayEnd, Entity projectile, Entity candidate) {
        if (!enabled /*|| !ProjectileGhostFixConfig.isCombinationEnabled(projectile, candidate)*/) {
            return inflatedBox.clip(rayStart, rayEnd);
        }

        if (modeRaystartInside && inflatedBox.contains(rayStart)) {
            return Optional.of(rayStart);
        }

        Optional<Vec3> vanillaHit = inflatedBox.clip(rayStart, rayEnd);
        if (vanillaHit.isPresent()) {
            return vanillaHit;
        }

        if (modeSweptVolume) {
            Vec3 targetVelocity = candidate.getDeltaMovement();
            if (targetVelocity.lengthSqr() > VELOCITY_EPSILON_SQR) {
                Vec3 projectileVelocity = rayEnd.subtract(rayStart);
                Vec3 relativeVelocity = projectileVelocity.subtract(targetVelocity);
                return inflatedBox.clip(rayStart, rayStart.add(relativeVelocity));
            }
        }

        return Optional.empty();
    }
}
