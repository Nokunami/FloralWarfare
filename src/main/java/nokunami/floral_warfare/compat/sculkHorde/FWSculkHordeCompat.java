package nokunami.floral_warfare.compat.sculkHorde;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import com.github.sculkhorde.core.ModMobEffects;
import com.github.sculkhorde.util.EntityAlgorithms;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.*;
import java.util.concurrent.TimeUnit;

import static nokunami.floral_warfare.api.util.EffectUtil.effectUtil;

public class FWSculkHordeCompat {

    public static void sculkHordePurifierFunctions(Plantern plantern, Level level, BlockPos pos, List<EntityDataAccessor<Optional<UUID>>> list) {
        if (ModCheck.sculkhorde) {
            if (!level.isClientSide) {
                Random random = new Random();
                if (random.nextInt(50) == 0) {
                    tellServerToSpawnCursors(plantern, level, pos, list);
                    areaOfEffect(plantern, level);
                }
            }
        }
    }

    public static void tellServerToSpawnCursors(Entity spawner, Level level, BlockPos pos, List<EntityDataAccessor<Optional<UUID>>> list) {
        if (ModCheck.sculkhorde) {
            for (EntityDataAccessor<Optional<UUID>> optionalEntityDataAccessor : list) {
                var entity1 = getCursor(level, spawner.getEntityData().get(optionalEntityDataAccessor).orElse(null));
                if (!level.isClientSide() && level.getServer() != null) {
                    level.getServer().tell(new TickTask(level.getServer().getTickCount() + 1, () -> {
                        if (entity1 == null || !entity1.isAlive()) {
                            CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                            cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                            cursor.setMaxTransformations(50);
                            cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                            cursor.setSearchIterationsPerTick(2);
                            cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                            cursor.setTickIntervalMilliseconds(20L);
                            level.addFreshEntity(cursor);
                            var cursorUUID = cursor.getUUID();
                            spawner.getEntityData().set(optionalEntityDataAccessor, Optional.of(cursorUUID));
                        }
                    }));
                }
            }
        }
    }

    public static void areaOfEffect(Plantern entity, Level level) {
        if (ModCheck.sculkhorde) {
            for (LivingEntity living : EntityAlgorithms.getLivingEntitiesInBoundingBox((ServerLevel) level, entity.getBoundingBox().inflate(20))) {
                if (living != null && EntityAlgorithms.isSculkLivingEntity.test(living) || EntityAlgorithms.isLivingEntityAllyToSculkHorde(living)) {
                    living.setSecondsOnFire(60);
                    effectUtil(living, MobEffects.MOVEMENT_SLOWDOWN).add(60, 3);
                    effectUtil(living, MobEffects.WEAKNESS).add(60, 3);
                    effectUtil(living, MobEffects.POISON).add(60, 3);
                }
            }
        }
    }

    public static void planternAura(LivingEntity mob) {
        if (ModCheck.sculkhorde) {
            if (mob.hasEffect(ModMobEffects.SCULK_INFECTION.get()))
                mob.removeEffect(ModMobEffects.SCULK_INFECTION.get());
            if (mob.hasEffect(ModMobEffects.SCULK_LURE.get()))
                mob.removeEffect(ModMobEffects.SCULK_LURE.get());
            if (mob.hasEffect(ModMobEffects.DISEASED_CYSTS.get()))
                mob.removeEffect(ModMobEffects.DISEASED_CYSTS.get());
            if (mob.hasEffect(ModMobEffects.ROOTED_EFFECT.get()))
                mob.removeEffect(ModMobEffects.ROOTED_EFFECT.get());
        }
    }

    public static void damageEvent(LivingDamageEvent event) {
        DamageSource source = event.getSource();
        LivingEntity entity = event.getEntity();

        if (ModCheck.sculkhorde) {
            if (source.is(FWDamageTypes.PLANT_SMITE)) {
                entity.addEffect(new MobEffectInstance(ModMobEffects.PURITY.get(), 200, 1, false, true));
                CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(entity.level());
                cursor.setPos(entity.getX(), entity.getY() - 1, entity.getZ());
                cursor.setMaxTransformations(10);
                cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                cursor.setSearchIterationsPerTick(4);
                cursor.setMaxLifeTimeMillis(TimeUnit.SECONDS.toMillis(5L));
                cursor.setTickIntervalMilliseconds(20L);
                entity.level().addFreshEntity(cursor);
                if (entity.getType().is(FWEntityTypeTags.SCHD_SCULK_ENTITIES)) event.setAmount(event.getAmount() * 2);
            }
        }
    }

    public static void effectAppliedEvent(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();

        if (ModCheck.sculkhorde) {
            List<MobEffect> sculkHordeEffects;
            sculkHordeEffects = List.of(
                    ModMobEffects.SCULK_INFECTION.get(),
                    ModMobEffects.SCULK_LURE.get(),
                    ModMobEffects.DISEASED_CYSTS.get(),
                    ModMobEffects.ROOTED_EFFECT.get()
            );
            if (entity.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT)/* || entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())*/) {
                if (sculkHordeEffects.contains(event.getEffectInstance().getEffect())) {
                    event.setResult(Event.Result.DENY);
                }
            }
        }
    }

    public static void effectAddedEvent(MobEffectEvent.Added event) {
        if (ModCheck.sculkhorde) {
            LivingEntity entity = event.getEntity();

            int i = 0;
            MobEffectInstance effectInst = event.getEffectInstance();
            MobEffect mobEffect = effectInst.getEffect();
            if (entity.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT)) {
                if (mobEffect == ModMobEffects.PURITY.get()) {
                    effectInst = new MobEffectInstance(mobEffect, effectInst.getDuration() * 2, effectInst.getAmplifier(),
                            effectInst.isAmbient(), effectInst.isVisible(), effectInst.showIcon());
                    entity.addEffect(effectInst);
                }
            }
        }
    }

    public static void writeData(CompoundTag tag, SynchedEntityData data, List<EntityDataAccessor<Optional<UUID>>> list) {
        for (int i = 0; i < list.size(); i++) {
            var uuid = list.get(i);
            writeData(tag, i, data.get(uuid).orElse(null));
        }
    }
    public static void writeData(CompoundTag tag, int count, UUID cursorUUID) {
        if (cursorUUID != null) tag.putUUID("Cursor" + count + "UUID", cursorUUID);
    }

    public static void readData(CompoundTag tag, SynchedEntityData data, List<EntityDataAccessor<Optional<UUID>>> list) {
        for (int i = 0; i < list.size(); i++) {
            var uuid = list.get(i);
            readData(tag, i, data, uuid);
        }
    }
    public static void readData(CompoundTag tag, int i, SynchedEntityData entityData, EntityDataAccessor<Optional<UUID>> optUUID) {
        UUID cursor1UUID = null;
        if (tag.hasUUID("Cursor" + i + "UUID")) cursor1UUID = tag.getUUID("Cursor" + i + "UUID");
        if (cursor1UUID != null) entityData.set(optUUID, Optional.of(cursor1UUID));
    }

    public static Entity getCursor(Level level, UUID uuid) {
        if (uuid != null && !level.isClientSide()) return ((ServerLevel) level).getEntity(uuid);
        return null;
    }
}
