package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class SunBombProjectile extends AbstractSunBombProjectile {

    public SunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    public static SunBombProjectile instance(LivingEntity pShooter, Level pLevel) {
        SunBombProjectile projectile = new SunBombProjectile(FWEntityTypes.Projectiles.SUN_BOMB.get(), pLevel);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            for(int i = 0; i < 8; ++i) {
                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(5, 5), 0.55, 1);
            }
        }

    }
}
