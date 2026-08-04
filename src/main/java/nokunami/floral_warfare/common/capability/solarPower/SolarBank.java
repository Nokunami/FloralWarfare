package nokunami.floral_warfare.common.capability.solarPower;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.common.registries.FWAttributes;

import static nokunami.floral_warfare.api.util.MobUtil.AttributeUtil.attributeUtil;

public class SolarBank {
    private final Entity entity;
    private int solarBank;
    private int accumulateTick;
    private boolean requestForSun;
    private int requestAmount;

    public SolarBank(Entity entity) {
        this.entity = entity;
        accumulateTick = getAccumulationTime();
    }

    public int getSolarBank() { return solarBank; }
    public void setSolarBank(int i) { solarBank = i; }
    public void addSolarBank(int i) { setSolarBank(Mth.clamp(getSolarBank() + i, 0, getMaxSolarBank())); }

//    public int getMaxSolarBank() { return (int) getAttributeValue(solarBankEntity, FWAttributes.SOLAR_BANK); }
    public int getMaxSolarBank() { return attributeUtil(entity, FWAttributes.SOLAR_BANK).intBaseValue(); }

//    public boolean capReached() { return getSolarBank() >= getMaxSolarBank(); }
    public boolean capReached() { return moreOrEqual(getMaxSolarBank()); }

    public boolean moreThan(int i) { return getSolarBank() > i; }
    public boolean lessThan(int i) { return getSolarBank() < i; }
    public boolean hasSun() { return moreThan(0); }

    public boolean moreOrEqual(int i) { return getSolarBank() >= i; }
    public boolean lessOrEqual(int i) { return getSolarBank() <= i; }

//    public boolean shouldAccumulate() { return getSolarBank() < getMaxSolarBank(); }
    public boolean shouldAccumulate() { return lessThan(getMaxSolarBank()); }

    public int getAccumulateTick() { return accumulateTick; }
    public void setAccumulateTick(int i) { accumulateTick = i; }
    public void tickAccumulation(int i) {
        int tick = Mth.clamp(getAccumulateTick() - i, 0, getAccumulationTime());
        setAccumulateTick(getAccumulateTick() <= 0 ? getAccumulationTime() : tick);
    }

    public int getAccumulationTime() { return attributeUtil(entity, FWAttributes.ACCUMULATION_TIME).intBaseValue(); }

    public boolean isRequestingSun() { return requestForSun; }
    public void setRequestForSun(boolean state) { requestForSun = state; }

    public int getRequestAmount() { return requestAmount; }
    public void setRequestAmount(int i) { requestAmount = i; }


    public void copyFrom(SolarBank source) {
        solarBank = source.solarBank;
        accumulateTick = source.accumulateTick;
    }

    public static SolarBank instance(Entity entity) {
        if (entity instanceof ISolarPower) {
            var cap = entity.getCapability(SolarPowerCap.CAP);
            var opt = cap.resolve();
            if (cap.isPresent()) {
                return opt.orElseGet(() -> new SolarBank(entity));
            }
        }
        return null;
    }

    public void save(CompoundTag tag) {
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulationTime", getAccumulateTick());
    }
    public void load(CompoundTag tag) {
        setSolarBank(tag.getInt("SolarBank"));
        setAccumulateTick(tag.getInt("AccumulationTime"));
    }

//    public static void saveToPacket(Entity entity, ItemStack stack) {
//        saveToPacket(entity, stack.getOrCreateTag());
//    }
    public static void saveToPacket(Entity entity, CompoundTag tag, boolean isTamed, boolean isBaby) {
        var solarBank = instance(entity);
        if (solarBank.hasSun()) tag.putInt("SolarBank", solarBank.getSolarBank());
        if (isTamed) tag.putInt("AccumulateTick", solarBank.getAccumulateTick());
        var bank = attributeUtil(entity, FWAttributes.SOLAR_BANK);
        if (bank.doubleDefaultValue() != bank.doubleValue())
            tag.putInt("SolarBankTotal", bank.intValue());
    }
    public static void loadFromPacket(Entity entity, CompoundTag tag) {
        var solarBank = instance(entity);
        if (tag.contains("SolarBank")) solarBank.setSolarBank(tag.getInt("SolarBank"));
        if (tag.contains("AccumulateTick")) solarBank.setAccumulateTick(tag.getInt("AccumulateTick"));
        if (tag.contains("SolarBankTotal")) attributeUtil(entity, FWAttributes.SOLAR_BANK).modify(tag.getInt("SolarBankTotal"));
    }

    public static void setSolarBank(LivingEntity entity, int i) { instance(entity).setSolarBank(i); }

    public static void addSolarBank(LivingEntity entity, int i) {
        var inst = instance(entity);
        inst.setSolarBank(inst.getSolarBank() + i);
    }
}
