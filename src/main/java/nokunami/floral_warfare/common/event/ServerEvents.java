package nokunami.floral_warfare.common.event;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.HashSet;
import java.util.Set;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ServerEvents {

    @SubscribeEvent
    public static void plantHurtMoralEvent(LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();

        if (entity instanceof AbstractPlant plant)
            if (plant.getHealth() < plant.getMaxHealth()*0.6 || plant.getMood(IS_HAPPY)) {
                plant.addMorale(MoraleValue.SADGE.value(), EXTRINSIC);
            }
    }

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
            if (!entity.hasEffect(FWEffects.CHILLED_EFFECT.get()))
                entity.playSound(FWSounds.FROZEN.get());
            entity.setTicksFrozen(Math.min(entity.getTicksFrozen() + 140, 340));
            entity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
        }

//        if (source.is(FWDamageTypes.AIL)) {
//            entity.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 100, 0, false, false));
//        }
        if (source.is(FWDamageTypes.CONCEAL)) {
            if (entity.level().getLightEmission(entity.blockPosition()) < 7) {
                event.setAmount(event.getAmount() * 1.25F);
            }
        }
    }

    @SubscribeEvent
    public static void plantDeathMoralEvent(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        Level level = entity.level();
        float morale;

        if (entity instanceof AbstractPlant plant) {
            Set<Entity> hitSet = new HashSet<>(plant.level().getEntitiesOfClass(AbstractPlant.class, new AABB(plant.blockPosition()).inflate(16)));
            for (Entity target : hitSet) {
                if (target instanceof AbstractPlant otherPlant && otherPlant != plant) {
                    if (otherPlant.getMood(IS_VERY_HAPPY))
                        morale = MoraleValue.DEPRESSION.value();
                    else if (otherPlant.getMood(IS_HAPPY))
                        morale = MoraleValue.VERY_SADGE.value();
                    else morale = MoraleValue.SADGE.value();

                    otherPlant.addMorale(morale, EXTRINSIC);
                }
            }
        }
//        if (death != null) {
//            if (level instanceof ServerLevel) {
//                Set<Entity> hitSet = new HashSet<>(level.getEntitiesOfClass(AbstractPlant.class, new AABB(entity.blockPosition()).inflate(16)));
//                for (Entity target : hitSet) {
//                    if (target instanceof AbstractPlant plant && !plant.isDepressed()) {
//                        if (plant.isDelighted())
//                            plant.addMorale(MoraleValue.DEPRESSION.value());
//                        else if (plant.isHappy())
//                            plant.addMorale(MoraleValue.VERY_SADGE.value());
//                        else plant.addMorale(MoraleValue.SADGE.value());
//                    }
//                }
//            }
//        }
    }

    @SubscribeEvent
    public static void plantVictoryMoralEvent(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        Entity source = event.getSource().getEntity();
        Level level = entity.level();
        float morale;

        if (source instanceof AbstractPlant plant) {
            boolean veryHap = plant.getKillCredit() instanceof AbstractBrainMuncher || plant.getMood(IS_SAD);
            morale = MoraleValue.HAPPI.value();
            if (veryHap) {
                morale = MoraleValue.VERY_HAPPI.value();
            }

//            plant.addMorale(morale, INTRINSIC);
            Set<Entity> hitSet = new HashSet<>(plant.level().getEntitiesOfClass(AbstractPlant.class, new AABB(plant.blockPosition()).inflate(16)));
            for (Entity target : hitSet) {
                if (target instanceof AbstractPlant otherPlant && otherPlant != plant) {
                    morale = MoraleValue.HAPPI.value();
                    if (veryHap) morale = MoraleValue.VERY_HAPPI.value();

                    otherPlant.addMorale(morale, EXTRINSIC);
                }
            }
        }

//        if (entity instanceof AbstractPlant plant) {
//            if (!EmotionUtils.isPlantOppositeExtremes(plant)) {
//                if (level instanceof ServerLevel) {
//                    Set<Entity> hitSet = new HashSet<>(level.getEntitiesOfClass(AbstractPlant.class, new AABB(plant.blockPosition()).inflate(16)));
//                    for (Entity target : hitSet) {
//                        if (target instanceof AbstractPlant plant1 && plant1.getKillCredit() != null) {
//                            LivingEntity entity1 = plant1.getKillCredit();
//                            if (entity1 instanceof AbstractPVZZombie) {
//                                if (plant1.isSad())
//                                    plant1.addMorale(MoraleValue.VERY_HAPPI.getValue());
//                                plant1.addMorale(MoraleValue.HAPPI.getValue());
//                            } else if (entity1 instanceof Monster) {
//                                plant1.addMorale(MoraleValue.HAPPI.getValue());
//                            }
//                        }
//                    }
//                }
//                if (plant.canPlayHappyAnimation) plant.level().broadcastEntityEvent(plant, (byte) 5);
//            }
//        }
    }

    public static void plantGrowthMoralEvent(LivingEvent.LivingTickEvent event) {
    }

    public static void plantInteractMoralEvent(LivingEvent event) {
    }
}
