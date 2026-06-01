package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.PlantAttributeValues;
import nokunami.floral_warfare.common.entity.projectile.straight.SolarPeaProjectile;
import nokunami.floral_warfare.common.registries.FWAttributes;

public class SolarPea extends AbstractPeashooter implements ISolarPower {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.INT);

    public SolarPea(EntityType<? extends SolarPea> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28.0D)
                .add(FWAttributes.SOLAR_BANK.get(), 8)
                .add(FWAttributes.ACCUMULATION_TIME.get())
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
        MobUtil.tamedHealthStat(this, PlantAttributeValues.normalHealth, PlantAttributeValues.normalTamedHealth);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 6, 7);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.solarPea, PacketCooldown.solarPea);
    }

    @Override
    public void performAction(double damage) {
        SolarPeaProjectile pea = SolarPeaProjectile.instance(this, level());
        pea.setKnockback(0);
        pea.shootPea(this, getPeaType(), 0.75F, damage);
        level().addFreshEntity(pea);
    }

//    @Override public int getMaxSolarBank() { return 8; }

//    @Override public int getSolarBank() { return entityData.get(SOLAR_BANK); }
//    @Override public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

//    @Override public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }
//    @Override public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        SolarBank.saveToPacket(this, stack);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        SolarBank.loadFromPacket(this, tag);
    }
}