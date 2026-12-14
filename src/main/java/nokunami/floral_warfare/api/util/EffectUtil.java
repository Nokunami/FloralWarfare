package nokunami.floral_warfare.api.util;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagManager;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class EffectUtil {
    Entity entity;
    Holder<MobEffect> effect;

//    public static EffectUtil effectUtil(Entity entity, Holder<MobEffect> effect) {
//        return new EffectUtil(entity, effect);
//    }

    public static EffectUtil effectUtil(Entity entity, Holder<MobEffect> effect) { return new EffectUtil(entity, effect); }

    public EffectUtil(Entity entity, Holder<MobEffect> mobEffect) {
        this.entity = entity;
        this.effect = mobEffect;
    }

    LivingEntity getEntity() { return (LivingEntity) entity; }

    public void add() { add(0, 0); }

    public void add(int duration, int level) { add(duration, level, false, true); }

    public void add(int duration, int level, boolean ambient, boolean visible) {
        add(duration, level, ambient, visible, visible);
    }

    public void add(int duration, int level, boolean ambient, boolean visible, boolean showIcon) {
        if (getEntity() != null) {
            getEntity().addEffect(new MobEffectInstance(effect, duration, level, ambient, visible, showIcon));
        }
    }

    public void increment() { increment(-1, -1); }

    public void increment(int min, int max) {
        if (getEntity() != null) {
            var inst = getEntity().getEffect(effect);
            if (inst != null) {
                int i = inst.getAmplifier();
                i = Mth.clamp(i + 1, Math.max(min, 0), max < 0 ? Integer.MAX_VALUE : max);
                MobEffectInstance effectInst = new MobEffectInstance(inst.getEffect(), inst.getDuration(), i, inst.isAmbient(), inst.isVisible(), inst.showIcon());
                getEntity().removeEffect(effect);
                getEntity().addEffect(effectInst);
            }
        }
    }

    public void decrement() { decrement(-1, -1); }

    public void decrement(int min, int max) {
        if (getEntity() != null) {
            var inst = getEntity().getEffect(effect);
            if (inst != null) {
                int i = inst.getAmplifier();
                i = Mth.clamp(i - 1, Math.max(min, 0), max < 0 ? Integer.MAX_VALUE : max);
                MobEffectInstance effectInst = new MobEffectInstance(inst.getEffect(), inst.getDuration(), i, inst.isAmbient(), inst.isVisible(), inst.showIcon());
                getEntity().removeEffect(effect);
                getEntity().addEffect(effectInst);
            }
        }
    }

    public void clear() {
        if (getEntity() != null && getEntity().getEffect(effect) != null)
            getEntity().removeEffect(effect);
    }

    public int getAmp() {
        if (getEntity() != null) {
            var inst = getEntity().getEffect(effect);
            if (inst != null) return inst.getAmplifier();
        }
        return 0;
    }

    public static boolean is(MobEffectInstance effect, TagKey<MobEffect> tagKey) {
//        return is(effect.getEffect(), tagKey);
        return is(effect.getEffect(), tagKey);
    }
    public static boolean is(Holder<MobEffect> effect, TagKey<MobEffect> tagKey) {
//        ITagManager<MobEffect> tags = ForgeRegistries.MOB_EFFECTS.tags();
//        BuiltInRegistries.MOB_EFFECT.getTags();
//        if (tags == null) return false;
//        return tags.getTag(tagKey).contains(effect);
        return effect.is(tagKey);
    }
}