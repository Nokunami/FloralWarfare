package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;

public class FrozenPeaProjectile extends PeaProjectile {

    public FrozenPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static FrozenPeaProjectile instance(LivingEntity entity, Level level) {
        FrozenPeaProjectile projectile = new FrozenPeaProjectile(FWEntityTypes.Projectiles.FROZEN_PEA.get(), level);
        projectile.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
        projectile.setOwner(entity);
        return projectile;
    }

    @Override
    protected void convertPea() {
        if (isOnFire()) {
            setType(getPeaType() + 1);
            if (getPeaType() >= 0)
                convertProjectile(FWEntityTypes.Projectiles.PEA.get());
        }
    }

    @Override
    protected boolean damageEntity(Entity entity) {
        int i = buffUtil(entity, FWBuffStatuses.CHILLED).getAmp();
        addBonusDamage(i);
        return super.damageEntity(entity);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        int i = getPeaType();
        if (i <= -2) {
            buffUtil(target, FWBuffStatuses.CHILLED).increment(0, 6);
        }
    }
}