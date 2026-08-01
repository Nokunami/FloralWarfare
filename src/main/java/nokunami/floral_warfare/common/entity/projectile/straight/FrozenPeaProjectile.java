package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.api.util.EffectUtil.effectUtil;
import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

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
        int i = buffUtil(entity, FWBuffStatuses.CHILLED).getAmp();
        addBonusDamage(i);
        return super.damageEntity(entity);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        int i = getPeaType();
//        if (getPeaType() <= -2) {
        if (i <= -2) {
//            effectUtil(target, FWEffects.CHILLED_EFFECT).increment(0, 6);
            buffUtil(target, FWBuffStatuses.CHILLED).increment(0, 6);
//            statusData(target).stackBuff(new BuffStatusInstance(FWBuffStatuses.CHILLED.get(), 200, 1, false, false));
        }
    }
}