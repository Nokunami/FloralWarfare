package nokunami.floral_warfare.event;

import com.github.sculkhorde.core.ModMobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.LightLayer;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.List;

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

        if (source.is(FWDamageTypes.PEPPER)) {
            entity.setTicksFrozen(Math.max(entity.getTicksFrozen() - 140, 0));
            entity.removeEffect(FWEffects.CHILLED_EFFECT.get());
            entity.removeEffect(FWEffects.FREEZE_EFFECT.get());
        }
        if (source.is(FWDamageTypes.WINTER)) {
            if (!entity.hasEffect(FWEffects.CHILLED_EFFECT.get())) entity.playSound(FWSounds.FROZEN.get());
            entity.setTicksFrozen(Math.max(entity.getTicksFrozen() + 140, 0));
            entity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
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
            if (plant.getHealth() < plant.getMaxHealth()*0.6 || plant.getMood(IS_HAPPY)) {
                plant.addMorale(MoraleValue.SADGE.value(), EXTRINSIC);
            }
        if (entity instanceof Player player) {

        }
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

//    @SubscribeEvent
//    public static void plantGrowthMoralEvent(LivingEvent.LivingTickEvent event) {
//        LivingEntity entity = event.getEntity();
//
//        if (entity instanceof IceShroom shroom) {
//            FWSporeCompat.serverTick(shroom.level(), shroom.blockPosition(), shroom, 8);
//        }
//    }

    public static void plantInteractMoralEvent(LivingEvent event) {
    }

//    @SubscribeEvent
//    public static void effectsEvent(LivingEvent event) {
//        LivingEntity entity = event.getEntity();
//
//        if (ModCheck.SculkHorde) {
//            if (entity.getType().is(FWTags.ENLIGHTEN_MINT)) {
//                for (MobEffect effect : sculkHordeEffects) {
//                    if (entity.hasEffect(effect)) entity.removeEffect(effect);
//                }
//            }
//        }
//    }

    @SubscribeEvent
    public static void effectsEvent1(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();

        List<MobEffect> sculkHordeEffects = List.of(
                ModMobEffects.SCULK_INFECTION.get(),
                ModMobEffects.SCULK_LURE.get(),
                ModMobEffects.DISEASED_CYSTS.get(),
                ModMobEffects.NEUROTOXIN_STAGE1.get(),
                ModMobEffects.NEUROTOXIN_STAGE2.get(),
                ModMobEffects.NEUROTOXIN_STAGE3.get()
        );

        if (ModCheck.SculkHorde) {
            if (entity.getType().is(FWTags.ENLIGHTEN_MINT)) {
                if (sculkHordeEffects.contains(event.getEffectInstance().getEffect())) {
                    event.setResult(Event.Result.DENY);
                }
//                for (MobEffect effect : sculkHordeEffects) {
//                    event.setResult(Event.Result.DENY);
//                }
                MobEffectInstance effectInstance = event.getEffectInstance();
                if (effectInstance.getEffect() == ModMobEffects.PURITY.get()) {
                    entity.addEffect(new MobEffectInstance(effectInstance.getEffect(),
                            effectInstance.getDuration(), effectInstance.getAmplifier() + 1,
                            effectInstance.isAmbient(), effectInstance.isVisible(), effectInstance.showIcon()));
                }
            }
        }
    }

    @SubscribeEvent
    public static void addedEffectEvent(MobEffectEvent.Added event) {
        LivingEntity entity = event.getEntity();

        if (ModCheck.SculkHorde) {
            if (entity.getType().is(FWTags.ENLIGHTEN_MINT)) {
                if (event.getEffectInstance().getEffect() == ModMobEffects.PURITY.get()) {
//                    event.getEffectInstance().getAmplifier()
                }
//                for (MobEffect effect : sculkHordeEffects) {
//                    event.setResult(Event.Result.DENY);
//                }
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

    @SubscribeEvent
    public static void projectileEvents(ProjectileImpactEvent event) {
        Projectile projectile = event.getProjectile();

        if (projectile instanceof BasePlantProjectile plantProjectile) {
//            if (plantProjectile.getHitTrigger()) event.setImpactResult(ProjectileImpactEvent.ImpactResult.STOP_AT_CURRENT);
        }
    }

}