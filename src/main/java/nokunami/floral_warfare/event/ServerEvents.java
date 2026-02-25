package nokunami.floral_warfare.event;

import com.Harbinger.Spore.Core.Seffects;
import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import com.github.sculkhorde.core.ModMobEffects;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.gardenOps.GardenRaids;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.MoraleEventType.INTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ServerEvents {

    @SubscribeEvent
    public static void damageEvents(LivingDamageEvent event) {
        DamageSource source = event.getSource();
        LivingEntity entity = event.getEntity();

        if (source.getEntity() instanceof AbstractPlant abstractPlant) {
            if (abstractPlant.getOwnerUUID() != null) {
                entity.setLastHurtByPlayer(entity.level().getPlayerByUUID(abstractPlant.getOwnerUUID()));
            }
        }

        if (source.is(FWDamageTypes.PEPPER)) {
            entity.setTicksFrozen(Math.max(entity.getTicksFrozen() - 140, 0));
            entity.removeEffect(FWEffects.CHILLED_EFFECT.get());
            entity.removeEffect(FWEffects.FREEZE_EFFECT.get());
        }
        if (source.is(FWDamageTypes.WINTER)) {
            if (!entity.hasEffect(FWEffects.CHILLED_EFFECT.get())) entity.playSound(FWSounds.FROZEN.get());
            entity.setTicksFrozen(Math.max(entity.getTicksFrozen() + 140, 0));
            entity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
//            FWSporeCompat.flashFreeze(entity.blockPosition(), entity.level(), 0.075F, 1.25);
            FWSporeCompat.basicFreeze(entity.blockPosition(), entity.level(), 0.075F, 1.25);
        }
        if (source.is(FWDamageTypes.ENLIGHTEN)) {
            entity.addEffect(new MobEffectInstance(ModMobEffects.PURITY.get(), 200, 1, false, true));
            if (ModCheck.SculkHorde) {
                CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(entity.level());
                cursor.setPos(entity.getX(), entity.getY() - 1, entity.getZ());
                cursor.setMaxTransformations(10);
                cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                cursor.setSearchIterationsPerTick(4);
                cursor.setMaxLifeTimeMillis(TimeUnit.SECONDS.toMillis(5L));
                cursor.setTickIntervalMilliseconds(20L);
                entity.level().addFreshEntity(cursor);
            }
            if (entity.getType().is(FWEntityTypeTags.SCHD_SCULK_ENTITIES)) {
                event.setAmount(event.getAmount() * 2);
            }
        }

        if (source.is(FWDamageTypes.CONCEAL)) {
//            if (entity.level().getLightEmission(entity.blockPosition()) < 7) {
//                event.setAmount(event.getAmount() * 1.25F);
//            }
            int lightSky = entity.level().getBrightness(LightLayer.SKY, entity.blockPosition());
            int lightBlock = entity.level().getBrightness(LightLayer.BLOCK, entity.blockPosition());
            if (lightSky < 7 || lightBlock < 7) {
                event.setAmount(event.getAmount() * 1.25F);
            }
        }
    }

    @SubscribeEvent
    public static void plantHurtMoralEvent(LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();

        if (entity instanceof BasePlant plant)
            if (plant.getHealth() < plant.getMaxHealth()*0.6 || plant.isMood(IS_HAPPY)) {
                plant.addMorale(MoraleValue.SADGE.value(), EXTRINSIC);
            }
//        if (entity instanceof Player player) {
//
//        }
    }

    @SubscribeEvent
    public static void plantDeathMoralEvent(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        float morale;

        if (entity instanceof BasePlant plant) {
            for (Entity target : plant.getNearbyPlants(16)) {
                if (target instanceof BasePlant otherPlant && otherPlant != plant) {
                    if (otherPlant.isMood(IS_VERY_HAPPY))
                        morale = MoraleValue.DEPRESSION.value();
                    else if (otherPlant.isMood(IS_HAPPY))
                        morale = MoraleValue.VERY_SADGE.value();
                    else morale = MoraleValue.SADGE.value();

                    otherPlant.addMorale(morale, EXTRINSIC);
                }
            }
        }
    }

    @SubscribeEvent
    public static void plantVictoryMoralEvent(LivingDeathEvent event) {
        Entity source = event.getSource().getEntity();
        float morale;

        if (source instanceof BasePlant plant) {
            boolean veryHap = plant.getKillCredit() instanceof AbstractBrainMuncher || plant.isMood(IS_SAD);
            morale = MoraleValue.HAPPI.value();
            if (veryHap) {
                morale = MoraleValue.VERY_HAPPI.value();
            }

            plant.addMorale(morale, INTRINSIC);
            for (Entity target : plant.getNearbyPlants(16)) {
                if (target instanceof BasePlant otherPlant && otherPlant != plant) {
                    morale = MoraleValue.HAPPI.value();
                    if (veryHap) morale = MoraleValue.VERY_HAPPI.value();

                    otherPlant.addMorale(morale, EXTRINSIC);
                }
            }
        }
    }

    @SubscribeEvent
    public static void serverTick(TickEvent.ServerTickEvent event) {
        GardenRaids raids;
        if (event.side == LogicalSide.SERVER) {
//            GardenRaids.manage(event.getServer());
            MinecraftServer server = event.getServer();

            raids = server.overworld().getDataStorage().computeIfAbsent(
                    tag -> GardenRaids.load(server.overworld(), tag),
                    () -> new GardenRaids(server.overworld()),
                    GardenRaids.getFileId(server.overworld().dimensionTypeRegistration()));

            event.getServer().getProfiler().popPush("garden_raid");
            raids.tick();

            raids.setDirty();
        }
    }


    public static void plantInteractMoralEvent(LivingEvent event) {
    }

    @SubscribeEvent
    public static void effectsEvent(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();

        List<MobEffect> sculkHordeEffects = List.of();
        List<MobEffect> sporeEffects = List.of();

        if (ModCheck.SculkHorde) {
            sculkHordeEffects = List.of(
                    ModMobEffects.SCULK_INFECTION.get(),
                    ModMobEffects.SCULK_LURE.get(),
                    ModMobEffects.DISEASED_CYSTS.get(),
                    ModMobEffects.NEUROTOXIN_STAGE1.get(),
                    ModMobEffects.NEUROTOXIN_STAGE2.get(),
                    ModMobEffects.NEUROTOXIN_STAGE3.get()
            );
        }
        if (entity.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT)/* || entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())*/) {
            if (sculkHordeEffects.contains(event.getEffectInstance().getEffect())) {
                event.setResult(Event.Result.DENY);
            }
        }

        if (ModCheck.SporeFungalInfection) {
            sporeEffects = List.of(
                    Seffects.MYCELIUM.get(),
                    Seffects.UNEASY.get(),
                    Seffects.MADNESS.get(),
                    Seffects.MARKER.get()
            );
        }
        if (entity.getType().is(FWEntityTypeTags.WINTER_MINT)/* || entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())*/) {
            if (sporeEffects.contains(event.getEffectInstance().getEffect())) {
                event.setResult(Event.Result.DENY);
            }
        }

        if (entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())) {
            if (event.getEffectInstance().getEffect().getCategory() == MobEffectCategory.HARMFUL) event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void addedEffectEvent(MobEffectEvent.Added event) {
        LivingEntity entity = event.getEntity();

        if (ModCheck.SculkHorde) {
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

    @SubscribeEvent
    public static void targetingEvent(LivingChangeTargetEvent event) {
        LivingEntity entity = event.getEntity();
        LivingEntity target = event.getNewTarget();

        if (entity.hasEffect(FWEffects.HYPNOTIZED.get())) {
            if (target != null && (target instanceof Player || target instanceof BasePlant || target.hasEffect(FWEffects.HYPNOTIZED.get())))
                event.setCanceled(true);
        }
    }

//    @SubscribeEvent
//    public static void projectileEvents(ProjectileImpactEvent event) {
//        Projectile projectile = event.getProjectile();
//
//        if (projectile instanceof BasePlantProjectile plantProjectile) {
////            if (plantProjectile.getHitTrigger()) event.setImpactResult(ProjectileImpactEvent.ImpactResult.STOP_AT_CURRENT);
//        }
//    }

}