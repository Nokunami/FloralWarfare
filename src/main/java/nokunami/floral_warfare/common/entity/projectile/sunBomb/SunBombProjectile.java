package nokunami.floral_warfare.common.entity.projectile.sunBomb;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SunBombProjectile extends AbstractSunBombProjectile {

    public SunBombProjectile(EntityType<? extends AbstractSunBombProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    public void spawnSunBomb(Entity pShooter, Level level, ItemStack stack) {
        SunBombProjectile projectile = new SunBombProjectile(FWEntityTypes.Projectiles.SUN_BOMB.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        projectile.setItem(stack);
        projectile.shootFromRotation(pShooter, pShooter.getXRot(), pShooter.getYRot(), 0.0F, 1.5F, 1.0F);
        level.addFreshEntity(projectile);
    }

    public void handleEntityEvent(byte pId) {
        if (pId == 3) {
            for(int i = 0; i < 8; ++i) {
//                FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(5, 5), 0.55, 1);
                particleUtil(level(), ParticleTypes.FLAME, position()).spread(false, this, UniformInt.of(5, 5), 0.55, 1);
            }
        }

    }
}
