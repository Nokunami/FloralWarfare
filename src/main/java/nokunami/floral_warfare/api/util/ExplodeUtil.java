package nokunami.floral_warfare.api.util;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.IPlantLike;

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

    public ExplodeUtil(Entity entity) {
        source = entity;
    }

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
            if (sound != null)
                source.playSound(sound, (float) soundVol, (float) soundPitch);
            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, aabb, filter);
            for (LivingEntity target : list) {
                if (damageType == null) damageType = DamageTypes.GENERIC;
                MobUtil.customHurt(target, damageType, source, damage);
                if (applyOnBomb != null)
                    applyOnBomb.accept(target);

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

//    public void radiusExplode(float damage, float range, Predicate<Entity> filter) {
//        if (!level().isClientSide()) {
//            if (!shouldDieAfterBomb) {
//                if (source instanceof IPlantLike plantLike)
//                    plantLike.setDead(true);
//                source.discard();
//            }
//            if (sound != null)
//                source.playSound(sound, (float) soundVol, (float) soundPitch);
//            for (LivingEntity target : FWEntityGetter.getEntitiesInSphere(source, LivingEntity.class, range, filter))
//                if (MobUtil.canHitTarget(source, target)) {
//                    if (damageType == null) damageType = DamageTypes.GENERIC;
//                    MobUtil.customHurt(target, damageType, source, damage);
//                    applyOnBomb.accept(target);
//
//                    double dX = target.getX() - source.getX();
//                    double dY = target.getEyeY() - source.getY();
//                    double dZ = target.getZ() - source.getZ();
//
//                    double d10 = damage * 0.0045;
//                    double d11 = target instanceof LivingEntity ? ProtectionEnchantment.getExplosionKnockbackAfterDampener(target, d10) : d10;
//
//                    dX *= d11;
//                    dY *= d11;
//                    dZ *= d11;
//
//                    Vec3 vec31 = new Vec3(dX, dY, dZ);
//                    target.setDeltaMovement(target.getDeltaMovement().add(vec31));
//                }
//        }
//    }
}