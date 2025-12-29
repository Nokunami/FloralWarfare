package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class SunBombProjectile extends AbstractSunBombProjectile {

    public SunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public SunBombProjectile(LivingEntity pShooter, Level pLevel) {
        super(FWEntityTypes.SUN_BOMB.get(), pShooter, pLevel);
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
//            ParticleOptions particleoptions = this.getParticle();

            for(int i = 0; i < 8; ++i) {
//                this.level().addParticle(particleoptions, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
                ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(5, 5), 0.55, 1);
            }
        }

    }
}
