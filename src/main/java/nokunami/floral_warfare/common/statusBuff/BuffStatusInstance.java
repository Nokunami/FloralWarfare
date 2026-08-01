package nokunami.floral_warfare.common.statusBuff;

import com.google.common.collect.ComparisonChain;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.FWHooks;
import nokunami.floral_warfare.common.registries.FWRegistries;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class BuffStatusInstance implements Comparable<BuffStatusInstance> {
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final int INFINITE_DURATION = -1;
    private final BuffStatus effect;
    private int duration;
    private int amplifier;
//    private boolean ambient;
    private boolean visible;
    private boolean showIcon;
    @Nullable private BuffStatusInstance hiddenEffect;
    private final Optional<FactorData> factorData;
    private List<ItemStack> curativeItems;

//    public BuffStatusInstance(BuffStatus pEffect, int pDuration, int pAmplifier, boolean pAmbient, boolean pVisible) {
//        this(pEffect, pDuration, pAmplifier, pAmbient, pVisible, pVisible);
//    }
//
//    public BuffStatusInstance(BuffStatus pEffect, int pDuration, int pAmplifier, boolean pAmbient, boolean pVisible, boolean pShowIcon) {
//        this(pEffect, pDuration, pAmplifier, pAmbient, pVisible, pShowIcon, null, pEffect.createFactorData());
//    }

    public BuffStatusInstance(Supplier<BuffStatus> buff, int duration, int amp, boolean visible) { this(buff.get(), duration, amp, visible, visible); }
    public BuffStatusInstance(BuffStatus buff, int duration, int amp, boolean visible) { this(buff, duration, amp, visible, visible); }

    public BuffStatusInstance(Supplier<BuffStatus> buff, int duration, int amp, boolean visible, boolean showIcon) {
        this(buff.get(), duration, amp, visible, showIcon, null, buff.get().createFactorData());
    }
    public BuffStatusInstance(BuffStatus buff, int duration, int amp, boolean visible, boolean showIcon) {
        this(buff, duration, amp, visible, showIcon, null, buff.createFactorData());
    }

    public BuffStatusInstance(BuffStatus pEffect, int pDuration, int pAmplifier, boolean pVisible, boolean pShowIcon, @Nullable BuffStatusInstance pHiddenEffect, Optional<FactorData> pFactorData) {
        effect = pEffect;
        duration = pDuration;
        amplifier = pAmplifier;
//        ambient = pAmbient;
        visible = pVisible;
        showIcon = pShowIcon;
        hiddenEffect = pHiddenEffect;
        factorData = pFactorData;
    }

    public BuffStatusInstance(BuffStatusInstance pOther) {
        effect = pOther.effect;
        factorData = effect.createFactorData();
        setDetailsFrom(pOther);
    }

    public Optional<FactorData> getFactorData() { return factorData; }

    void setDetailsFrom(BuffStatusInstance pEffectInstance) {
        duration = pEffectInstance.duration;
        amplifier = pEffectInstance.amplifier;
//        ambient = pEffectInstance.ambient;
        visible = pEffectInstance.visible;
        showIcon = pEffectInstance.showIcon;
        curativeItems = pEffectInstance.curativeItems == null ? null : new ArrayList<ItemStack>(pEffectInstance.curativeItems);
    }

    public boolean update(BuffStatusInstance pOther) {
        if (effect != pOther.effect) {
            LOGGER.warn("This method should only be called for matching effects!");
        }

        int i = this.duration;
        boolean flag = false;
        if (pOther.amplifier > this.amplifier) {
            if (pOther.isShorterDurationThan(this)) {
                BuffStatusInstance mobeffectinstance = this.hiddenEffect;
                this.hiddenEffect = new BuffStatusInstance(this);
                this.hiddenEffect.hiddenEffect = mobeffectinstance;
            }

            this.amplifier = pOther.amplifier;
            this.duration = pOther.duration;
            flag = true;
        } else if (this.isShorterDurationThan(pOther)) {
            if (pOther.amplifier == this.amplifier) {
                this.duration = pOther.duration;
                flag = true;
            } else if (this.hiddenEffect == null) {
                this.hiddenEffect = new BuffStatusInstance(pOther);
            } else {
                this.hiddenEffect.update(pOther);
            }
        }

//        if (!pOther.ambient && this.ambient || flag) {
//            this.ambient = pOther.ambient;
//            flag = true;
//        }

        if (pOther.visible != this.visible) {
            this.visible = pOther.visible;
            flag = true;
        }

        if (pOther.showIcon != this.showIcon) {
            this.showIcon = pOther.showIcon;
            flag = true;
        }

        return flag;
    }

    private boolean isShorterDurationThan(BuffStatusInstance other) { return !isInfiniteDuration() && (duration < other.duration || other.isInfiniteDuration()); }
    public boolean isInfiniteDuration() { return duration == -1; }
    public boolean endsWithin(int duration) { return !isInfiniteDuration() && this.duration <= duration; }
    public int mapDuration(Int2IntFunction mapper) { return !isInfiniteDuration() && duration != 0 ? mapper.applyAsInt(duration) : duration; }
//    public BuffStatus getEffect() { return effect == null ? null : FWRegistries.statusEffects().getDelegateOrThrow(effect).get(); }
    public BuffStatus getBuff() {
        var i = FWRegistries.statusEffects().getEntries();
        var e = i.stream().filter(p -> p.getValue().getDescriptionId().equals(effect.getDescriptionId())).findAny();
        return e.map(Map.Entry::getValue).orElse(null);
    }

    public int getDuration() { return duration; }
    public int getAmplifier() { return amplifier; }
//    public boolean isAmbient() { return ambient; }
    public boolean isVisible() { return visible; }
    public boolean showIcon() { return showIcon; }

    public boolean tick(LivingEntity entity, Runnable onExpirationRunnable) {
        if (hasRemainingDuration()) {
            int i = isInfiniteDuration() ? entity.tickCount : duration;
            if (effect.isDurationEffectTick(i, amplifier)) {
                applyEffect(entity);
            }

            tickDownDuration();
            if (duration == 0 && hiddenEffect != null) {
                setDetailsFrom(hiddenEffect);
                hiddenEffect = hiddenEffect.hiddenEffect;
                onExpirationRunnable.run();
            }
        }

        factorData.ifPresent(data -> data.tick(this));
        return hasRemainingDuration();
    }

    private boolean hasRemainingDuration() { return isInfiniteDuration() || duration > 0; }
    private int tickDownDuration() { return hiddenEffect == null ? duration = mapDuration(i -> i - 1) : hiddenEffect.tickDownDuration(); }

    public void applyEffect(LivingEntity pEntity) {
        if (hasRemainingDuration())
            effect.applyEffectTick(pEntity, amplifier);
    }

    public String getDescriptionId() { return effect.getDescriptionId(); }

    public String toString() {
        String s;
        if (amplifier > 0) s = getDescriptionId() + " x " + (amplifier + 1) + ", Duration: " + describeDuration();
        else s = getDescriptionId() + ", Duration: " + describeDuration();

        if (!visible) s = s + ", Particles: false";
        if (!showIcon) s = s + ", Show Icon: false";

        return s;
    }

    private String describeDuration() { return isInfiniteDuration() ? "infinite" : Integer.toString(duration); }

    public boolean equals(Object pOther) {
        if (this == pOther)
            return true;
        else if (!(pOther instanceof BuffStatusInstance instance))
            return false;
        else return duration == instance.duration && amplifier == instance.amplifier /*&& ambient == instance.ambient*/ && effect.equals(instance.effect);
    }

    public int hashCode() {
        int i = effect.hashCode();
        i = 31 * i + duration;
        i = 31 * i + amplifier;
        return 31 * i/* + (ambient ? 1 : 0)*/;
    }

    public CompoundTag save(CompoundTag tag) {
//        tag.putInt("Id", MobEffect.getId(getEffect()));
//        ForgeHooks.saveMobEffect(tag, "forge:id", getEffect());
        FWHooks.saveBuffStatus(tag, "status_id", getBuff());
        writeDetailsTo(tag);
        return tag;
    }

    private void writeDetailsTo(CompoundTag tag) {
        tag.putByte("Amplifier", (byte) getAmplifier());
        tag.putInt("Duration", getDuration());
//        tag.putBoolean("Ambient", isAmbient());
        tag.putBoolean("ShowParticles", isVisible());
        tag.putBoolean("ShowIcon", showIcon());
        if (hiddenEffect != null) {
            CompoundTag compoundtag = new CompoundTag();
            hiddenEffect.save(compoundtag);
            tag.put("HiddenEffect", compoundtag);
        }
        writeCurativeItems(tag);

        factorData.flatMap(data -> FactorData.CODEC.encodeStart(NbtOps.INSTANCE, data).resultOrPartial(LOGGER::error)).ifPresent(codecTag -> tag.put("FactorCalculationData", codecTag));
    }

    @Nullable
    public static BuffStatusInstance load(CompoundTag tag) {
//        int i = tag.getByte("Id") & 0xFF;
//        MobEffect mobeffect = MobEffect.byId(i);
//        mobeffect = ForgeHooks.loadMobEffect(tag, "forge:id", mobeffect);
//        return mobeffect == null ? null : loadSpecifiedEffect(mobeffect, tag);

        String string = tag.getString("status_id");
        BuffStatus statusEffect = FWRegistries.statusEffects().getValue(ResourceLocation.parse(string));
        return statusEffect != null ? loadSpecifiedEffect(statusEffect, tag) : null;
    }

    private static BuffStatusInstance loadSpecifiedEffect(BuffStatus buff, CompoundTag tag) {
        int amp = tag.getByte("Amplifier");
        int duration = tag.getInt("Duration");
//        boolean flag = tag.getBoolean("Ambient");
        boolean visible = true;
        if (tag.contains("ShowParticles", 1)) visible = tag.getBoolean("ShowParticles");

        boolean showIcon = visible;
        if (tag.contains("ShowIcon", 1)) showIcon = tag.getBoolean("ShowIcon");

        BuffStatusInstance hiddenInstance = null;
        if (tag.contains("HiddenEffect", 10)) hiddenInstance = loadSpecifiedEffect(buff, tag.getCompound("HiddenEffect"));

        Optional<FactorData> optionalData;
        if (tag.contains("FactorCalculationData", 10))
            optionalData = FactorData.CODEC.parse(new Dynamic<>(NbtOps.INSTANCE, tag.getCompound("FactorCalculationData"))).resultOrPartial(LOGGER::error);
        else optionalData = Optional.empty();

        return readCurativeItems(new BuffStatusInstance(buff, duration, Math.max(0, amp), visible, showIcon, hiddenInstance, optionalData), tag);
    }

    @Override
    public int compareTo(@NotNull BuffStatusInstance o) {
        int i = 32147;
        return (getDuration() <= i || o.getDuration() <= i) /*&& (!isAmbient() || !o.isAmbient())*/ ? ComparisonChain
                .start()
                /*.compare(isAmbient(), o.isAmbient())*/
                .compare(getDuration(), o.getDuration())
                .compare(getBuff().getSortOrder(this), o.getBuff().getSortOrder(this))
                .result()
                : ComparisonChain
                .start()
                /*.compare(isAmbient(), o.isAmbient())*/
                .compare(getBuff().getSortOrder(this), o.getBuff().getSortOrder(this))
                .result();
    }

    public List<ItemStack> getCurativeItems() {
        if (curativeItems == null) //Lazy load this so that we don't create a circular dep on Items.
            curativeItems = getBuff().getCurativeItems();
        return curativeItems;
    }

    public void setCurativeItems(List<ItemStack> stacks) { curativeItems = stacks; }

    private static BuffStatusInstance readCurativeItems(BuffStatusInstance effect, CompoundTag tag) {
        if (tag.contains("CurativeItems", Tag.TAG_LIST)) {
            List<ItemStack> items = new ArrayList<>();
            ListTag list = tag.getList("CurativeItems", Tag.TAG_COMPOUND);
            for (int i = 0; i < list.size(); i++) {
                items.add(ItemStack.of(list.getCompound(i)));
            }
            effect.setCurativeItems(items);
        }
        return effect;
    }

    public static class FactorData {
        public static final Codec<FactorData> CODEC = RecordCodecBuilder.create(apply -> apply
                .group(ExtraCodecs.NON_NEGATIVE_INT.fieldOf("padding_duration")
                        .forGetter(data -> data.paddingDuration), Codec.FLOAT.fieldOf("factor_start").orElse(0.0F)
                        .forGetter((data) -> data.factorStart), Codec.FLOAT.fieldOf("factor_target").orElse(1.0F)
                        .forGetter((data) -> data.factorTarget), Codec.FLOAT.fieldOf("factor_current").orElse(0.0F)
                        .forGetter((data) -> data.factorCurrent), ExtraCodecs.NON_NEGATIVE_INT.fieldOf("ticks_active").orElse(0)
                        .forGetter((data) -> data.ticksActive), Codec.FLOAT.fieldOf("factor_previous_frame").orElse(0.0F)
                        .forGetter((data) -> data.factorPreviousFrame), Codec.BOOL.fieldOf("had_effect_last_tick").orElse(false)
                        .forGetter((data) -> data.hadEffectLastTick))
                .apply(apply, FactorData::new));
        private final int paddingDuration;
        private float factorStart;
        private float factorTarget;
        private float factorCurrent;
        private int ticksActive;
        private float factorPreviousFrame;
        private boolean hadEffectLastTick;

        public FactorData(int duration, float start, float target, float current, int tick, float previousFrame, boolean lastTick) {
            paddingDuration = duration;
            factorStart = start;
            factorTarget = target;
            factorCurrent = current;
            ticksActive = tick;
            factorPreviousFrame = previousFrame;
            hadEffectLastTick = lastTick;
        }

        public FactorData(int pPaddingDuration) { this(pPaddingDuration, 0.0F, 1.0F, 0.0F, 0, 0.0F, false); }

        public void tick(BuffStatusInstance instance) {
            factorPreviousFrame = factorCurrent;
            boolean flag = !instance.endsWithin(this.paddingDuration);
            ++ticksActive;
            if (hadEffectLastTick != flag) {
                hadEffectLastTick = flag;
                ticksActive = 0;
                factorStart = factorCurrent;
                factorTarget = flag ? 1.0F : 0.0F;
            }

            float f = Mth.clamp((float) ticksActive / (float) paddingDuration, 0, 1);
            factorCurrent = Mth.lerp(f, factorStart, factorTarget);
        }

        public float getFactor(LivingEntity pEntity, float pPartialTick) {
            if (pEntity.isRemoved()) factorPreviousFrame = factorCurrent;

            return Mth.lerp(pPartialTick, factorPreviousFrame, factorCurrent);
        }
    }

    public boolean isCurativeItem(ItemStack stack) {
        return getCurativeItems().stream().anyMatch(e -> ItemStack.isSameItem(e, stack));
    }

    public void addCurativeItem(ItemStack stack) {
        if (!isCurativeItem(stack))
            getCurativeItems().add(stack);
    }

    public void writeCurativeItems(CompoundTag nbt) {
        ListTag list = new ListTag();
        getCurativeItems().forEach(s -> list.add(s.save(new CompoundTag())));
        nbt.put("CurativeItems", list);
    }
}
