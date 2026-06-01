package nokunami.floral_warfare.compat.sculkHorde;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import com.github.sculkhorde.core.ModMobEffects;
import com.github.sculkhorde.util.EntityAlgorithms;
import net.minecraft.core.BlockPos;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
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

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class FWSculkHordeCompat {

    public static void sculkHordePurifierFunctions(Plantern plantern, Level level, BlockPos pos, Entity entity1, Entity entity2, Entity entity3, Entity entity4) {
        if (ModCheck.sculkhorde) {
            if (!level.isClientSide) {
                Random random = new Random();
                if (random.nextInt(50) == 0) {
                    tellServerToSpawnCursors(plantern, level, pos, entity1, entity2, entity3, entity4);
                    areaOfEffect(plantern, level);
                }
            }
        }
    }

    public static void tellServerToSpawnCursors(Plantern plantern, Level level, BlockPos pos, Entity entity1, Entity entity2, Entity entity3, Entity entity4) {
        if (ModCheck.sculkhorde) {
            if (!level.isClientSide()) {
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
                        plantern.setCursor1(cursor);
                    }
                    if (entity2 == null || !entity2.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor2(cursor);
                    }
                    if (entity3 == null || !entity3.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor1(cursor);
                    }
                    if (entity4 == null || !entity4.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor1(cursor);
                    }
                }));
            }
        }
    }

    public static void areaOfEffect(Plantern entity, Level level) {
        if (ModCheck.sculkhorde) {
            for (LivingEntity living : EntityAlgorithms.getLivingEntitiesInBoundingBox((ServerLevel) level, entity.getBoundingBox().inflate(20))) {
                if (living != null && EntityAlgorithms.isSculkLivingEntity.test(living) || EntityAlgorithms.isLivingEntityAllyToSculkHorde(living)) {
                    living.setSecondsOnFire(60);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.MOVEMENT_SLOWDOWN, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.WEAKNESS, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.POISON, 60, 3);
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
            if (source.is(FWDamageTypes.ENLIGHTEN)) {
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
}
