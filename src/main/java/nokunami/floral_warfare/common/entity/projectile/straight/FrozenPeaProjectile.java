package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.*;

import static nokunami.floral_warfare.common.entity.MobUtil.EffectUtil.effectUtil;

public class FrozenPeaProjectile extends PeaProjectile {

    public FrozenPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static FrozenPeaProjectile instance(LivingEntity entity, Level level) {
        FrozenPeaProjectile projectile = new FrozenPeaProjectile(FWEntityTypes.Projectiles.FROZEN_PEA.get(), level);
        projectile.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
        projectile.setOwner(entity);
        return projectile;
    }

    public static void defaultPea(AbstractPeashooter plant, Level level, double damage) {
        defaultPea(plant, level, damage, plant.getPeaType());
    }

    public static void defaultPea(AbstractPeashooter plant, Level level, double damage, int type) {
        FrozenPeaProjectile pea = FrozenPeaProjectile.instance(plant, level);
        pea.shootPea(plant, type, 1, damage);
        pea.addProjectileToLevel();
    }

    @Override
    protected void convertPea() {
        if (isOnFire()) {
            setType(getPeaType() + 1, getBaseDamage(), getBackupOwner());
            if (getPeaType() >= 0)
                convertProjectile(FWEntityTypes.Projectiles.PEA.get());
        }
    }

    @Override
    protected boolean damageEntity(Entity entity) {
        int i = effectUtil(entity, FWEffects.CHILLED_EFFECT).getAmp();
        addBonusDamage(i);
        return super.damageEntity(entity);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        if (getPeaType() <= -2) {
            effectUtil(target, FWEffects.CHILLED_EFFECT).increment(0, 6);
        }
    }
}