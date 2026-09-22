package nokunami.floral_warfare.api.util;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;

import java.util.function.Supplier;

import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public class BuffUtil {
    Entity entity;
    BuffStatus buffStatus;

    public static BuffUtil buffUtil(Entity entity, Supplier<BuffStatus> effect) {
        return new BuffUtil(entity, effect.get());
    }

    public static BuffUtil buffUtil(Entity entity, BuffStatus effect) {
        return new BuffUtil(entity, effect);
    }

    public BuffUtil(Entity entity, BuffStatus mobEffect) {
        this.entity = entity;
        this.buffStatus = mobEffect;
    }

    LivingEntity getEntity() {
        return (LivingEntity) entity;
    }

    BuffStatusData getBuffData() {
        return statusData(getEntity());
    }

    public void add() { add(0, 0); }

    public void add(int duration, int level) { add(duration, level, false, true); }

    public void add(int duration, int level, boolean visible) { add(duration, level, visible, visible); }

    public void add(int duration, int level, boolean visible, boolean showIcon) {
        if (getEntity() != null) {
            getBuffData().addBuff(new BuffStatusInstance(buffStatus, duration, level, visible, showIcon));
        }
    }

    public void increment() { increment(-1, -1); }

    public void increment(int min, int max) {
        if (getEntity() != null) {
            var inst = getBuffData().getBuff(buffStatus);
            if (inst != null) {
                int amp = inst.getAmplifier();
                amp = Mth.clamp(amp + 1, Math.max(min, 0), max < 0 ? Integer.MAX_VALUE : max);
                BuffStatusInstance effectInst = new BuffStatusInstance(inst.getBuff(), inst.getDuration(), amp, inst.isVisible(), inst.showIcon());
                getBuffData().removeBuff(buffStatus);
                getBuffData().addBuff(effectInst);
            }
        }
    }

    public void stackBuff(int duration) {
        if (getEntity() != null) {
            var buff = getBuffData().getBuff(buffStatus);
            int i = 1;
            int d = 100;
            if (buff != null) {
                i += buff.getAmplifier();
                d += buff.getDuration();
                getBuffData().removeEffectNoUpdate(buffStatus);
            } else {
                --i;
                --d;
            }
            var instance = new BuffStatusInstance(buffStatus, d, i, false, true);
            getBuffData().addBuff(instance);
        }
    }

    public void decrement() {
        decrement(-1, -1);
    }

    public void decrement(int min, int max) {
        if (getEntity() != null) {
            var inst = getBuffData().getBuff(buffStatus);
            if (inst != null) {
                int i = inst.getAmplifier();
                i = Mth.clamp(i - 1, Math.max(min, 0), max < 0 ? Integer.MAX_VALUE : max);
                BuffStatusInstance effectInst = new BuffStatusInstance(inst.getBuff(), inst.getDuration(), i, inst.isVisible(), inst.showIcon());
                getBuffData().removeBuff(buffStatus);
                getBuffData().addBuff(effectInst);
            }
        }
    }

    public void clear() {
        if (getEntity() != null && getBuffData().getBuff(buffStatus) != null)
            getBuffData().removeBuff(buffStatus);
    }

    public int getAmp() {
        if (getEntity() != null) {
            var inst = getBuffData().getBuff(buffStatus);
            if (inst != null) return inst.getAmplifier();
        }
        return 0;
    }

    public static boolean hasBuff(Entity entity, Supplier<? extends BuffStatus> buff) {
        return hasBuff(entity, buff.get());
    }
    public static boolean hasBuff(Entity entity, BuffStatus buff) {
        if (entity instanceof LivingEntity living) {
            var data = BuffStatusData.statusData(living);
            return data.hasBuff(buff);
        }
        return false;
    }
}
