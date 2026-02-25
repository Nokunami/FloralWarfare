package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import java.util.HashSet;
import java.util.Set;

public class Snapdragon extends AbstractRangedPlant {

    public Snapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

    @Override
    public void performAttack(double damage) {
        SimpleParticleType particleTypes = ParticleTypes.SONIC_BOOM;
        Vec3 target = getEyePosition().add(Vec3.directionFromRotation(getXRot(), yHeadRot).scale(3));
        Vec3 source = getEyePosition();
        Vec3 offsetToTarget = target.subtract(source);
        Vec3 normalized = offsetToTarget.normalize();
        boolean firstTick = true;
        Set<Entity> hitSet = new HashSet<>();

        for(int particleIndex = 0; particleIndex < Mth.floor(offsetToTarget.length()) + 2; ++particleIndex) {
            Vec3 particle = source.add(normalized.scale(particleIndex));
//            if (firstTick) {
//                ((ServerLevel) level()).sendParticles(startParticle, particle.x, particle.y, particle.z, 0, 0, 0, 0, 0);
//                firstTick = false;
//            }
//            if (particleIndex > 2) ((ServerLevel) level()).sendParticles(particleTypes, particle.x, particle.y, particle.z, 0, 0, 0, 0, 0);
            if (particleIndex > 2) level().addParticle(particleTypes, particle.x, particle.y, particle.z, 0, 0, 0);
            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class, (new AABB(new BlockPos((int) particle.x(), (int) particle.y(), (int) particle.z()))).inflate(2.5),
//                    (e) -> MobUtil.allied(livingEntity, e, getFriendlyFire(stack))
                    e -> MobUtil.canHitTarget(this, e)
            ));
        }
        hitSet.remove(this);

        for(Entity hitTarget : hitSet) {
            if (hitTarget instanceof LivingEntity living) {
                MobUtil.customHurt(living, FWDamageTypes.PLANT_BURN, this, (float) damage);
            }
        }
    }

    @Override
    public void postAttack() {

    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().actionDelay(60);
    }
}