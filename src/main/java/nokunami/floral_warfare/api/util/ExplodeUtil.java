package nokunami.floral_warfare.api.util;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.IPlantLike;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ExplodeUtil {
    private final Entity source;
    private boolean shouldDieAfterBomb;
    private Consumer<LivingEntity> applyOnBomb;

    private ResourceKey<DamageType> damageType;
    private SoundEvent sound;
    private double soundVol = 1;
    private double soundPitch = 1;

    private double damageDistanceMultiplier = 1;
    private double damageCoverMultiplier = 1;

    public ExplodeUtil(Entity entity) { source = entity; }

    public void setDeathAfterBomb(boolean b) { shouldDieAfterBomb = b; }
    public void setAfterEffects(Consumer<LivingEntity> consumer) { applyOnBomb = consumer; }

//    public void setAABB(AABB aabb) { boundingBox = aabb; }
    public void setDamageType(ResourceKey<DamageType> type) { damageType = type; }
    public void setSound(Supplier<SoundEvent> soundEvent) { setSound(soundEvent.get()); }
    public void setSound(SoundEvent soundEvent) { sound = soundEvent; }
    public void setSoundVolAndPitch(double vol, double pitch) { soundVol = vol; soundPitch = pitch; }

    protected Level level() { return source.level(); }

    public void genericExplode(double damage, AABB aabb, Predicate<Entity> filter) {
        if (!level().isClientSide()) {
            if (shouldDieAfterBomb) {
                if (source instanceof IPlantLike plantLike)
                    plantLike.setDead(true);
                source.discard();
            }
            if (sound != null) source.playSound(sound, (float) soundVol, (float) soundPitch);

            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, aabb, filter);
            for (LivingEntity target : list) {
                if (damageType == null) damageType = DamageTypes.GENERIC;
                if (target.getType().is(FWEntityTypeTags.INSTANT_PLANT_DAMAGE_REDUCTION) && damage > 100) damage /= 3;
                MobUtil.customHurt(target, damageType, source, damage);
                if (applyOnBomb != null) applyOnBomb.accept(target);

                double dX = target.getX() - source.getX();
                double dY = target.getEyeY() - (source.getY() + (source.getBbHeight() / 2));
                double dZ = target.getZ() - source.getZ();

                double d10 = damage * 0.0045;
                double d11 = target instanceof LivingEntity ? ProtectionEnchantment.getExplosionKnockbackAfterDampener(target, d10) : d10;

                dX *= d11;
                dY *= d11;
                dZ *= d11;

                Vec3 vec31 = new Vec3(dX, dY, dZ);
                target.setDeltaMovement(target.getDeltaMovement().add(vec31));
            }
        }
    }

    public void radiusExplode(float damage, float range, Predicate<Entity> filter) {
        if (!level().isClientSide()) {
            if (!shouldDieAfterBomb) {
                if (source instanceof IPlantLike plantLike)
                    plantLike.setDead(true);
                source.discard();
            }
            if (sound != null)
                source.playSound(sound, (float) soundVol, (float) soundPitch);
            for (LivingEntity target : FWEntityGetter.getEntitiesInSphere(source, LivingEntity.class, range, filter))
                if (MobUtil.canHitTarget(source, target)) {
                    if (damageType == null) damageType = DamageTypes.GENERIC;
                    MobUtil.customHurt(target, damageType, source, damage);
                    applyOnBomb.accept(target);

                    double dX = target.getX() - source.getX();
                    double dY = target.getEyeY() - source.getY();
                    double dZ = target.getZ() - source.getZ();

                    double d10 = damage * 0.0045;
                    double d11 = target instanceof LivingEntity ? ProtectionEnchantment.getExplosionKnockbackAfterDampener(target, d10) : d10;

                    dX *= d11;
                    dY *= d11;
                    dZ *= d11;

                    Vec3 vec31 = new Vec3(dX, dY, dZ);
                    target.setDeltaMovement(target.getDeltaMovement().add(vec31));
                }
        }
    }

    public static float getSeenPercent(Vec3 pExplosionVector, Entity entity) {
        AABB aabb = entity.getBoundingBox();
        double d0 = 1 / ((aabb.maxX - aabb.minX) * 2 + 1);
        double d1 = 1 / ((aabb.maxY - aabb.minY) * 2 + 1);
        double d2 = 1 / ((aabb.maxZ - aabb.minZ) * 2 + 1);
        double d3 = (1 - Math.floor(1 / d0) * d0) / 2;
        double d4 = (1 - Math.floor(1 / d2) * d2) / 2;
        if (!(d0 < 0) && !(d1 < 0) && !(d2 < 0)) {
            int i = 0;
            int j = 0;

            for(double d5 = 0; d5 <= 1; d5 += d0) {
                for(double d6 = 0; d6 <= 1; d6 += d1) {
                    for(double d7 = 0; d7 <= 1; d7 += d2) {
                        double d8 = Mth.lerp(d5, aabb.minX, aabb.maxX);
                        double d9 = Mth.lerp(d6, aabb.minY, aabb.maxY);
                        double d10 = Mth.lerp(d7, aabb.minZ, aabb.maxZ);
                        Vec3 vec3 = new Vec3(d8 + d3, d9, d10 + d4);
                        if (entity.level().clip(new ClipContext(vec3, pExplosionVector, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getType() == HitResult.Type.MISS) {
                            ++i;
                        }

                        ++j;
                    }
                }
            }

            return (float)i / (float)j;
        } else {
            return 0;
        }
    }
}