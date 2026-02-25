package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.PlantAttributeValues;
import nokunami.floral_warfare.common.entity.projectile.straight.SolarPeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class SolarPea extends AbstractPeashooter implements ISolarPower {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.INT);

    public SolarPea(EntityType<? extends SolarPea> type, Level level) {
        super(type, level);
        setSunCost(8);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28.0D)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PRODUCE_SUN, false);
        entityData.define(SOLAR_BANK, 0);
        entityData.define(ACCUMULATE_TICK, 0);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, PlantAttributeValues.normalHealth, PlantAttributeValues.normalTamedHealth);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 6, 7);
    }

    @Override
    public void performAttack(double damage) {
        SolarPeaProjectile pea = new SolarPeaProjectile(FWEntityTypes.SOLAR_PEA_PROJECTILE.get(), this, level());
        pea.setKnockback(0);
        pea.shootPea(this, getPeaType(), 0.75F, damage);
        level().addFreshEntity(pea);
    }

    @Override public int getMaxSolarBank() { return 8; }

    @Override public int getSolarBank() { return entityData.get(SOLAR_BANK); }
    @Override public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

    @Override public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }
    @Override public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    //    @Override
//    public boolean hurt(@NotNull DamageSource source, float amount) {
//        if (getExp() < 100) setExp(Mth.clamp(getExp() + 1, 0, 100));
//        return super.hurt(source, amount);
//    }
//
//    @Override
//    public boolean killedEntity(@NotNull ServerLevel serverLevel, @NotNull LivingEntity entity) {
//        if (getExp() < 100) setExp(Mth.clamp(getExp() + random.nextIntBetweenInclusive(1, 3), 0, 100));
//        return super.killedEntity(serverLevel, entity);
//    }
//
//    @Override
//    public ActionProperties actConfig() {
//        int exp = Mth.clamp((getExp() / 100) * 20, 0, 20);
//        return new ActionProperties().actionDelay(32 - exp, 28 - exp, 32 - exp);
//    }
}
