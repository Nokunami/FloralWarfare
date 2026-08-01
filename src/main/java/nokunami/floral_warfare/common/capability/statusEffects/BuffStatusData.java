package nokunami.floral_warfare.common.capability.statusEffects;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.network.PacketDistributor;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.BuffStatusSyncS2CPacket;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Supplier;

public class BuffStatusData {
    private final LivingEntity entity;
    private final Map<BuffStatus, BuffStatusInstance> activeEffects = new HashMap<>();
    public boolean effectsDirty = true;

    public static BuffStatusData statusData(LivingEntity entity) {
        var cap = entity.getCapability(StatusEffectCap.CAP);
        var opt = cap.resolve();
        if (cap.isPresent()) {
            return opt.orElseGet(() -> new BuffStatusData(entity));
        }
        return new BuffStatusData(entity);
    }

    public BuffStatusData(LivingEntity livingEntity) { entity = livingEntity; }

    public Level level() { return entity.level(); }

    public void save(CompoundTag tag) {
        if (!activeEffects.isEmpty()) {
            ListTag listtag = new ListTag();
            for(BuffStatusInstance instance : activeEffects.values())
                listtag.add(instance.save(new CompoundTag()));
            tag.put("Buffs", listtag);
        }
    }

    public void load(CompoundTag tag) {
        activeEffects.clear();
        if (tag.contains("Buffs", 9)) {
            ListTag listtag = tag.getList("Buffs", 10);

            for(int i = 0; i < listtag.size(); ++i) {
                CompoundTag compoundtag = listtag.getCompound(i);
                BuffStatusInstance instance = BuffStatusInstance.load(compoundtag);
                if (instance != null) activeEffects.put(instance.getBuff(), instance);
            }
        }
    }

    public static void tick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity != null && !entity.level().isClientSide()) {
            var statusBuffs = statusData(event.getEntity());
            statusBuffs.tickEffects();
        }
    }

    protected void tickEffects() {
        Iterator<BuffStatus> iterator = activeEffects.keySet().iterator();

        try {
            while(iterator.hasNext()) {
                BuffStatus mobeffect = iterator.next();
                BuffStatusInstance mobeffectinstance = this.activeEffects.get(mobeffect);
                if (!mobeffectinstance.tick(entity, () -> onEffectUpdated(mobeffectinstance, true, null))) {
//                    if (!level().isClientSide && !MinecraftForge.EVENT_BUS.post(new MobEffectEvent.Expired(this, mobeffectinstance))) {
//                        iterator.remove();
//                        onEffectRemoved(mobeffectinstance);
//                    }
                    iterator.remove();
                    onEffectRemoved(mobeffectinstance);
                } else if (mobeffectinstance.getDuration() % 600 == 0) {
                    onEffectUpdated(mobeffectinstance, false, null);
                }
            }
        } catch (ConcurrentModificationException ignored) {
        }

//        int i = this.entityData.get(DATA_EFFECT_COLOR_ID);
//        boolean flag1 = this.entityData.get(DATA_EFFECT_AMBIENCE_ID);
//        if (i > 0) {
//            boolean flag;
//            if (this.isInvisible()) {
//                flag = this.random.nextInt(15) == 0;
//            } else {
//                flag = this.random.nextBoolean();
//            }
//
//            if (flag1) {
//                flag &= this.random.nextInt(5) == 0;
//            }
//
//            if (flag && i > 0) {
//                double d0 = (double)(i >> 16 & 255) / 255.0D;
//                double d1 = (double)(i >> 8 & 255) / 255.0D;
//                double d2 = (double)(i >> 0 & 255) / 255.0D;
//                this.level().addParticle(flag1 ? ParticleTypes.AMBIENT_ENTITY_EFFECT : ParticleTypes.ENTITY_EFFECT, this.getRandomX(0.5D), this.getRandomY(), this.getRandomZ(0.5D), d0, d1, d2);
//            }
//        }
    }

    protected void onEffectRemoved(BuffStatusInstance instance) {
        effectsDirty = true;
        if (!level().isClientSide) {
            instance.getBuff().removeAttributeModifiers(entity, entity.getAttributes(), instance.getAmplifier());
            sync();
//            for(Entity entity : entity.getPassengers()) {
//                if (entity instanceof ServerPlayer) {
//                    ServerPlayer serverplayer = (ServerPlayer)entity;
//                    serverplayer.connection.send(new ClientboundRemoveMobEffectPacket(this.getId(), instance.getEffect()));
//                }
//            }
        }
    }

    protected void onEffectUpdated(BuffStatusInstance pEffectInstance, boolean pForced, @Nullable Entity pEntity) {
        effectsDirty = true;
        if (pForced && !level().isClientSide) {
            BuffStatus status = pEffectInstance.getBuff();
            status.removeAttributeModifiers(entity, entity.getAttributes(), pEffectInstance.getAmplifier());
            status.addAttributeModifiers(entity, entity.getAttributes(), pEffectInstance.getAmplifier());
            sync();
        }

//        if (!level().isClientSide) {
//            sendEffectToPassengers(pEffectInstance);
//        }
    }

    @Nullable
    public BuffStatusInstance removeEffectNoUpdate(@Nullable BuffStatus status) {
        return activeEffects.remove(status);
    }

    public boolean removeBuff(BuffStatus status) {
//        if (MinecraftForge.EVENT_BUS.post(new MobEffectEvent.Remove(this, status))) return false;
        BuffStatusInstance instance = removeEffectNoUpdate(status);
        if (instance != null) {
            onEffectRemoved(instance);
            return true;
        } else {
            return false;
        }
    }

    protected void onEffectAdded(BuffStatusInstance instance, @Nullable Entity pEntity) {
        this.effectsDirty = true;
        if (!this.level().isClientSide) {
            instance.getBuff().addAttributeModifiers(entity, entity.getAttributes(), instance.getAmplifier());
//            if (!entity.getPassengers().isEmpty())
//            entity.sendEffectToPassengers(instance);
            sync();
        }

    }

    public boolean addBuff(BuffStatusInstance instance) {
        return addBuff(instance, null);
    }
    public boolean addBuff(BuffStatusInstance instance, @Nullable Entity pEntity) {
//        if (!this.canBeAffected(instance)) {
//            return false;
//        } else {
//        }
        BuffStatusInstance existingInstance = activeEffects.get(instance.getBuff());
//        MinecraftForge.EVENT_BUS.post(new MobEffectEvent.Added(this, existingInstance, instance, pEntity));
        if (existingInstance == null) {
            activeEffects.put(instance.getBuff(), instance);
            onEffectAdded(instance, pEntity);
            return true;
        } else if (existingInstance.update(instance)) {
            this.onEffectUpdated(existingInstance, true, pEntity);
            return true;
        } else {
            return false;
        }
    }

    public void stackBuff(BuffStatusInstance instance) {
        var buff = instance.getBuff();
        if (hasBuff(buff)) {
            var existingBuff = getBuff(buff);
            int amp = instance.getAmplifier();
            int duration = instance.getDuration();
            if (existingBuff != null) {
                amp += existingBuff.getAmplifier();
                duration += existingBuff.getDuration();
            } else {
                --amp;
                --duration;
            }

            removeEffectNoUpdate(buff);
            addBuff(new BuffStatusInstance(buff, duration, amp, instance.isVisible(), instance.showIcon()));
        } else {
            addBuff(instance);
        }
    }

    public Collection<BuffStatusInstance> getActiveEffects() { return activeEffects.values(); }

    public boolean removeAllEffects() {
        if (level().isClientSide) {
            return false;
        } else {
            Iterator<BuffStatusInstance> iterator = activeEffects.values().iterator();

            boolean flag;
            for(flag = false; iterator.hasNext(); flag = true) {
                BuffStatusInstance effect = iterator.next();
//                if (MinecraftForge.EVENT_BUS.post(new MobEffectEvent.Remove(this, effect))) continue;
                onEffectRemoved(effect);
                iterator.remove();
            }

            return flag;
        }
    }

    public boolean hasBuff(BuffStatus buff) { return hasBuff(() -> buff); }
    public boolean hasBuff(Supplier<BuffStatus> buff) { return activeEffects.containsKey(buff.get()); }
    @Nullable public BuffStatusInstance getBuff(BuffStatus buff) { return activeEffects.get(buff); }

    public void sync() {
        if (!entity.level().isClientSide) {
            CompoundTag tag = new CompoundTag();
            save(tag);
            FWNet.sentToTrackingEntityAndPlayer(entity, new BuffStatusSyncS2CPacket(entity.getId(), tag));
        }
    }
}