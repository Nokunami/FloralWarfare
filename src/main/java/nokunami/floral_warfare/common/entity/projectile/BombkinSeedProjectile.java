package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.ExplodeUtil;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public class BombkinSeedProjectile extends AbstractPlantProjectile {
    private final ExplodeUtil util;

    public BombkinSeedProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        setEntityCollision(false);
        util = new ExplodeUtil(this);
    }

    public static void shotPumpKatSeeds(BombkinProjectile bomb, float velocity, double xOffset, double yOffset) {
        var seed = new BombkinSeedProjectile(FWEntityTypes.Projectiles.BOMBKIN_SEED.get(), bomb.level());
        seed.setup(bomb.getOwner(), bomb.getFinalDamage() * 1.5, bomb.position());

        float pX = (float) (bomb.getViewXRot(bomb.tickCount) + xOffset);
        float pY = (float) (bomb.getViewYRot(bomb.tickCount) + yOffset);
        float pZ = 0;
        float f = -Mth.sin(pY * Mth.DEG_TO_RAD) * Mth.cos(pX * Mth.DEG_TO_RAD);
        float f1 = -Mth.sin((pX + pZ) * Mth.DEG_TO_RAD);
        float f2 = Mth.cos(pY * Mth.DEG_TO_RAD) * Mth.cos(pX * Mth.DEG_TO_RAD);
        seed.shoot(f, f1, f2, velocity, 1);
        Vec3 vec3 = seed.getDeltaMovement();
        seed.setDeltaMovement(seed.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        seed.setXRot(pX);
        seed.setYRot(pY);
        bomb.level().addFreshEntity(seed);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(FWDamageTypes.PLANT_BLAST)
                .setImpactSound(FWSounds.KERNEL_IMPACT)
                .setDespawnDistance(3.75)
                ;
    }

    @Override protected ParticleOptions getImpactParticle() { return FWParticles.BOMBKIN_SEED_EXPLOSION.get(); }

    @Override
    public void onDespawn() {
        util.setDamageType(FWDamageTypes.PLANT_BLAST);
        util.genericExplode(getFinalDamage(), getBoundingBox().inflate(5), e -> MobUtil.canHitTarget(getOwner(), e));
        playSound(SoundEvents.FIREWORK_ROCKET_TWINKLE, 1, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
    }

    @Override protected float getWaterInertia() { return 1; }
}
