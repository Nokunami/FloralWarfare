package nokunami.floral_warfare.event;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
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
import nokunami.floral_warfare.common.capability.temperatureStatus.TemperatureStatus;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.MoraleEventType.INTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ServerEvents {

    @SubscribeEvent
    public static void damageEvents1(LivingHurtEvent event) {
        LivingEntity target = event.getEntity();
        DamageSource source = event.getSource();

        if (source.getDirectEntity() instanceof AbstractPlantProjectile plantProjectile) {
            plantProjectile.doPostHurtEffects(target);
            if (source.is(FWDamageTypes.WINTER)) if (!target.hasEffect(FWEffects.CHILLED_EFFECT.get())) target.playSound(FWSounds.FROZEN.get());
        }
    }

    @SubscribeEvent
    public static void damageEvents(LivingDamageEvent event) {
        DamageSource source = event.getSource();
        LivingEntity entity = event.getEntity();

        if (source.getEntity() instanceof AbstractPlant abstractPlant) {
            if (abstractPlant.getOwnerUUID() != null) {
                entity.setLastHurtByPlayer(entity.level().getPlayerByUUID(abstractPlant.getOwnerUUID()));
            }
        }

        if (ModCheck.sculkhorde) FWSculkHordeCompat.damageEvent(event);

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
            if (plant.getHealth() < plant.getMaxHealth() * 0.6 || plant.getMood(IS_HAPPY)) {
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
                    if (otherPlant.getMood(IS_VERY_HAPPY))
                        morale = MoraleValue.DEPRESSION.value();
                    else if (otherPlant.getMood(IS_HAPPY))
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
            boolean veryHap = plant.getKillCredit() instanceof AbstractBrainMuncher || plant.getMood(IS_SAD);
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
        GardenRaidSavedData raids;
        if (event.side == LogicalSide.SERVER) {
//            GardenRaids.manage(event.getServer());
            MinecraftServer server = event.getServer();

//            raids = server.overworld().getDataStorage().computeIfAbsent(
//                    tag -> GardenRaidSavedData.load(server.overworld(), tag),
//                    () -> new GardenRaidSavedData(server.overworld()),
//                    GardenRaidSavedData.getFileId(server.overworld().dimensionTypeRegistration()));
//            raids = GardenRaidSavedData.manage(server.overworld().getDataStorage(), server.overworld(), server.overworld().dimensionTypeRegistration());
            raids = GRUtil(server.overworld()).get();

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

        if (ModCheck.sculkhorde) FWSculkHordeCompat.effectAppliedEvent(event);
        if (ModCheck.sporeFungalInfection) FWSporeCompat.effectAppliedEvent(event);

        if (entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())) {
            if (event.getEffectInstance().getEffect().getCategory() == MobEffectCategory.HARMFUL) event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void addedEffectEvent(MobEffectEvent.Added event) {
        LivingEntity entity = event.getEntity();

        if (ModCheck.sculkhorde) FWSculkHordeCompat.effectAddedEvent(event);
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

//    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        var tempStatus = TemperatureStatus.instance(event.getEntity());
        if (tempStatus != null) {
            tempStatus.tickTempStatus(event.getEntity().level());
        }
    }
}