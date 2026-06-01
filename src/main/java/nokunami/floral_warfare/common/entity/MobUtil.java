package nokunami.floral_warfare.common.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static nokunami.floral_warfare.common.entity.MobUtil.AttributeUtil.attributeUtil;

public class MobUtil {

    // ------ [ HURTING ]

    public static void customHurt(Entity target, ResourceKey<DamageType> source, Entity attacker, float amount) {
        target.invulnerableTime = 0;
        target.hasImpulse = false;
        target.hurt(attacker.damageSources().source(source, attacker), amount);
        target.hasImpulse = false;
        target.invulnerableTime = 0;
    }

    public static void customHurt(Entity target, ResourceKey<DamageType> source, float amount) {
        customHurt(target, target.damageSources().source(source), amount);
    }

    public static void customHurt(Entity target, DamageSource source, float amount) {
        target.invulnerableTime = 0;
        target.hasImpulse = false;
        target.hurt(source, amount);
        target.hasImpulse = false;
        target.invulnerableTime = 0;
    }

    public static boolean customHurt1(Entity target, DamageSource source, float amount) {
        target.invulnerableTime = 0;
        target.hasImpulse = false;
        if (target.hurt(source, amount)) {
            target.hasImpulse = false;
            target.invulnerableTime = 0;
            return true;
        }
        return false;
    }

    // ------ [ TARGETING ]

    public static boolean isGardenerOrOwnerAttacked(Entity plant, Entity target) {
        if (plant instanceof AbstractPlant abstractPlant && target instanceof Mob mob) {
            LivingEntity mobTarget = mob.getTarget();
            LivingEntity owner = abstractPlant.getOwner();
            LivingEntity gardener = abstractPlant.getGardener();
            return mobTarget != null && !isAttackedByPlayer(abstractPlant, mobTarget)
                    && (
                            mobTarget instanceof AbstractPlant
                            || owner != null && target.is(owner)
                            || gardener != null && target.is(gardener)
                        );
        }
        return false;
    }

    public static boolean isGardenerOrOwner(Entity entity, Entity owner) {
        return entity instanceof AbstractPlant plant
                && (
                        plant.getOwner() != null && plant.getOwner().is(owner)
                        || plant.getGardener() != null && plant.getGardener().is(owner)
                    );
    }

    public static boolean isAttackedByPlayer(Entity victim, Entity abuser) {
        return victim instanceof LivingEntity l
                && abuser instanceof Player pp
                && l.getLastAttacker() instanceof Player
                && pp.getLastHurtMob() == l;
    }

    public static boolean isSeenAsEnemy(Entity attacker, Entity target) {
        return target instanceof Mob mob && isNotHypnotized(mob)
                && mob instanceof Enemy && isNeutral(attacker, target)
                && (
                        isEnemyNotTamed(attacker, target)
                        || (
                                isTargetingFriendly(mob)
                                || isGardenerOrOwnerAttacked(attacker, mob)
                            )
                        || mob instanceof AbstractBrainMuncher
                    );
    }

    public static boolean isEnemyNotTamed(Entity attacker, Entity target) {
        return !(target instanceof Mob mob)
                || mob.getTarget() == attacker
                || !(target instanceof OwnableEntity ownable)
                || ownable.getOwner() == null;
    }

    public static boolean isNeutral(Entity attacker, Entity target) {
//        if (!(target instanceof NeutralMob mob)) return true;
//        return mob.isAngry()
//                || mob.getTarget() instanceof AbstractPlant
//                || mob.getTarget() instanceof Player
//                || mob.getTarget() == attacker;
        return !(target instanceof NeutralMob mob) || mob.isAngry()
                || mob.getTarget() instanceof AbstractPlant
                || mob.getTarget() instanceof Player
                || mob.getTarget() == attacker;
    }

    public static boolean validHealTarget(Entity target) {
        return target instanceof Mob mob
                && !isTargetingFriendly(mob)
                && isEntityHurt(mob);
    }

    public static boolean validEffectTarget(Entity target, MobEffectCategory category) {
        return target instanceof LivingEntity living
                && living.getActiveEffects().stream().anyMatch(e -> e.getEffect().getCategory().equals(category))
                && !(living instanceof Enemy);
    }

    public static boolean validReviveTarget(Entity target) {
        return target instanceof AbstractPlant plant
                && !plant.isPlantAlive();
    }

    public static boolean isEntityHurt(Entity entity) {
        return entity instanceof LivingEntity living
                && living.getHealth() < living.getMaxHealth();
    }

    public static boolean isTargetingFriendly(Entity entity) {
        return entity instanceof Mob mob
                && (mob.getTarget() instanceof Player
                || mob.getTarget() instanceof AbstractPlant);
    }

    public static boolean isNotHypnotized(LivingEntity entity) {
        return !entity.hasEffect(FWEffects.HYPNOTIZED.get());
    }

    public static boolean isValidAttackTarget(Entity me, Entity attacker) {
        return attacker instanceof Mob t
                && t.getTarget() != null
                && t.getTarget() == me
                || (
                        me instanceof Mob at
                        && at.getTarget() == attacker
                    )
                || me instanceof Mob mob
                && mob.getTarget() == attacker;
    }

    // ------ [ INTERACTION ]

    public static boolean isSmallerThan(Entity entity, double width, double height) {
        return (entity.getBbWidth() < width && entity.getBbHeight() < height);
    }

    public static boolean isChompable(Entity entity, double width, double height) {
        return entity.isAttackable() &&
                (
                entity instanceof AbstractBrainMuncher zombie ? !zombie.isDecaying()
                        : !entity.isRemoved()
                )
                && isSmallerThan(entity, width, height)
                && !entity.getType().is(FWEntityTypeTags.UNCHOMPABLE);
    }

    public static boolean isChompable(Entity plant, Entity target) { return isChompable(plant, target, 1.6, 1.35); }
    public static boolean isChompable(Entity plant, Entity target, double width, double height) {
        return target.isAttackable() &&
                (
                target instanceof AbstractBrainMuncher zombie ? !zombie.isDecaying()
                        : !target.isRemoved()
                )
                && isSmallerThan(target, plant.getBbWidth() * width, plant.getBbHeight() * height)
                && !target.getType().is(FWEntityTypeTags.UNCHOMPABLE);
    }

    public static boolean targetHasLineOfSight(Entity entity1, Entity entity2) {
        return entity2 instanceof Mob mob
                && mob.getTarget() == entity1
                && mob.hasLineOfSight(entity1);
    }

    public static boolean canHitTarget(Entity attacker, Entity target) {
        return target instanceof Enemy
                || (
                        attacker instanceof Mob mob
                        && mob.getTarget() == target
                    )
                || isValidAttackTarget(attacker, target)
                || target instanceof AbstractBrainMuncher;
    }

    // ------ [ MISC ]

    public static void tamedHealthStat(AbstractPlant plant, double value, double tamedValue) {
        attributeUtil(plant, Attributes.MAX_HEALTH).modify(plant.isTamed() ? tamedValue : value);
        if (plant.isTamed()) plant.setHealth((float) tamedValue);
    }

    public static void tamedStat(AbstractPlant plant, Attribute attribute, double value, double tamedValue) {
        attributeUtil(plant, attribute).modify(plant.isTamed() ? tamedValue : value);
    }

//    public static double getAttributeValue(Entity entity, Supplier<Attribute> attribute) {
//        return getAttributeValue(entity, attribute.get());
//    }

//    public static double getAttributeValue(Entity entity, Attribute attribute) {
//        var attributeInst = getAttributeInstance(entity, attribute);
//        return attributeInst != null ? attributeInst.getValue() : 0;
//    }

//    public static double getAttributeBaseValue(Entity entity, Supplier<Attribute> attribute) {
//        return getAttributeBaseValue(entity, attribute.get());
//    }

//    public static double getAttributeBaseValue(Entity entity, Attribute attribute) {
//        return entity instanceof LivingEntity living ? living.getAttributeBaseValue(attribute) : 0;
//    }

//    public static void changeAttribute(Entity entity, Supplier<Attribute> attribute, double value) {
//        changeAttribute(entity, attribute.get(), value);
//    }

//    public static void changeAttribute(Entity entity, Attribute attribute, double value) {
//        var attributeInst = getAttributeInstance(entity, attribute);
//        if (attributeInst != null) attributeInst.setBaseValue(value);
//    }

//    @Nullable
//    public static AttributeInstance getAttributeInstance(Entity entity, Attribute attribute) {
//        return entity instanceof LivingEntity living && living.getAttribute(attribute) != null ? living.getAttribute(attribute) : null;
//    }

    public static class AttributeUtil {
        Entity entity;
        Attribute attribute;

        public static AttributeUtil attributeUtil(Entity entity, Supplier<Attribute> attribute) {
            return new AttributeUtil(entity, attribute.get());
        }
        public static AttributeUtil attributeUtil(Entity entity, Attribute attribute) {
            return new AttributeUtil(entity, attribute);
        }

        public AttributeUtil(Entity entity, Attribute attribute) {
            this.entity = entity;
            this.attribute = attribute;
        }

        LivingEntity getEntity() { return (LivingEntity) entity; }

        public int intDefaultValue() { return (int) doubleValueWithFallback(attribute.getDefaultValue()); }
        public int intValueWithFallback(int fallback) { return (int) doubleValueWithFallback(fallback); }
        public int intValue() { return (int) doubleValue(); }
        public int intBaseValue() { return (int) doubleBaseValue(); }

        public double doubleDefaultValue() { return doubleValueWithFallback(attribute.getDefaultValue()); }
        public double doubleValueWithFallback(double fallback) {
            var attr = getEntity().getAttribute(attribute);
            if (attr != null) return attr.getValue();
            return fallback;
        }

        public double doubleValue() { return getEntity().getAttributeValue(attribute); }
        public double doubleBaseValue() { return getEntity().getAttributeBaseValue(attribute); }

        public void modify(double value) {
            var attr = getEntity().getAttribute(attribute);
            if (attr != null) attr.setBaseValue(value);
        }
    }

    public static boolean percentHP(LivingEntity plant, float percent) {
        return plant.getHealth() < (plant.getMaxHealth() * percent);
    }

    public static boolean projectileDespawnAnd(Entity entity, Entity projectile, double range) {
        return entity instanceof Mob mob && mob.getTarget() == null && projectile.distanceTo(entity) > range;
    }

    public static class EffectUtil {
        Entity entity;
        MobEffect effect;

        public static EffectUtil effectUtil(Entity entity, Supplier<MobEffect> effect) {
            return new EffectUtil(entity, effect.get());
        }
        public static EffectUtil effectUtil(Entity entity, MobEffect effect) {
            return new EffectUtil(entity, effect);
        }

        public EffectUtil(Entity entity, MobEffect mobEffect) {
            this.entity = entity;
            this.effect = mobEffect;
        }

        LivingEntity getEntity() { return (LivingEntity) entity; }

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
    }

    public static int getSunFromPlant(Entity entity) {
        if (entity instanceof AbstractPlant plant) return plant.getSunCost();
        return 0;
    }

    public static boolean isPlantableOn(Entity entity, BlockState state, BlockPos pos, BlockPos spawnPos) {
        if (entity instanceof AbstractPlant plant) return plant.isPlantableOn(plant.level(), spawnPos, state, state.getCollisionShape(plant.level(), pos));
        return false;
    }

    public static boolean weakTO(@NotNull AbstractPlant plant, DamageSource source) {
        return (plant.getType().is(FWEntityTypeTags.FILA_MINT) && source.is(FWDamageTags.FILA_MINT_WEAK) && !(source.is(FWDamageTags.FILA_MINT_IMMUNE) || source.is(FWDamageTags.FILA_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.REINFORCE_MINT) && source.is(FWDamageTags.REINFORCE_MINT_WEAK) && !(source.is(FWDamageTags.REINFORCE_MINT_IMMUNE) || source.is(FWDamageTags.REINFORCE_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.BOMBARD_MINT) && source.is(FWDamageTags.BOMBARD_MINT_WEAK) && !(source.is(FWDamageTags.BOMBARD_MINT_IMMUNE) || source.is(FWDamageTags.BOMBARD_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.ARMA_MINT) && source.is(FWDamageTags.ARMA_MINT_WEAK) && !(source.is(FWDamageTags.ARMA_MINT_IMMUNE) || source.is(FWDamageTags.ARMA_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.CONTAIN_MINT) && source.is(FWDamageTags.CONTAIN_MINT_WEAK) && !(source.is(FWDamageTags.CONTAIN_MINT_IMMUNE) || source.is(FWDamageTags.CONTAIN_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.SPEAR_MINT) && source.is(FWDamageTags.SPEAR_MINT_WEAK) && !(source.is(FWDamageTags.SPEAR_MINT_IMMUNE) || source.is(FWDamageTags.SPEAR_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.PEPPER_MINT) && source.is(FWDamageTags.PEPPER_MINT_WEAK) && !(source.is(FWDamageTags.PEPPER_MINT_IMMUNE) || source.is(FWDamageTags.PEPPER_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.ENCHANT_MINT) && source.is(FWDamageTags.ENCHANT_MINT_WEAK) && !(source.is(FWDamageTags.ENCHANT_MINT_IMMUNE) || source.is(FWDamageTags.ENCHANT_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.WINTER_MINT) && source.is(FWDamageTags.WINTER_MINT_WEAK) && !(source.is(FWDamageTags.WINTER_MINT_IMMUNE) || source.is(FWDamageTags.WINTER_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.APPEASE_MINT) && source.is(FWDamageTags.APPEASE_MINT_WEAK) && !(source.is(FWDamageTags.APPEASE_MINT_IMMUNE) || source.is(FWDamageTags.APPEASE_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.AIL_MINT) && source.is(FWDamageTags.AIL_MINT_WEAK) && !(source.is(FWDamageTags.AIL_MINT_IMMUNE) || source.is(FWDamageTags.AIL_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.ENFORCE_MINT) && source.is(FWDamageTags.ENFORCE_MINT_WEAK) && !(source.is(FWDamageTags.ENFORCE_MINT_IMMUNE) || source.is(FWDamageTags.ENFORCE_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.CONCEAL_MINT) && source.is(FWDamageTags.CONCEAL_MINT_WEAK) && !(source.is(FWDamageTags.CONCEAL_MINT_IMMUNE) || source.is(FWDamageTags.CONCEAL_MINT_RESIST))) ||
                (plant.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT) && source.is(FWDamageTags.ENLIGHTEN_MINT_WEAK) && !(source.is(FWDamageTags.ENLIGHTEN_MINT_IMMUNE) || source.is(FWDamageTags.ENLIGHTEN_MINT_RESIST)));
    }
    public static boolean resistTO(@NotNull AbstractPlant plant, DamageSource source) {
        return (plant.getType().is(FWEntityTypeTags.FILA_MINT) && source.is(FWDamageTags.FILA_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.REINFORCE_MINT) && source.is(FWDamageTags.REINFORCE_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.BOMBARD_MINT) && source.is(FWDamageTags.BOMBARD_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.ARMA_MINT) && source.is(FWDamageTags.ARMA_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.CONTAIN_MINT) && source.is(FWDamageTags.CONTAIN_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.SPEAR_MINT) && source.is(FWDamageTags.SPEAR_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.PEPPER_MINT) && source.is(FWDamageTags.PEPPER_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.ENCHANT_MINT) && source.is(FWDamageTags.ENCHANT_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.WINTER_MINT) && source.is(FWDamageTags.WINTER_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.APPEASE_MINT) && source.is(FWDamageTags.APPEASE_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.AIL_MINT) && source.is(FWDamageTags.AIL_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.ENFORCE_MINT) && source.is(FWDamageTags.ENFORCE_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.CONCEAL_MINT) && source.is(FWDamageTags.CONCEAL_MINT_RESIST)) ||
                (plant.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT) && source.is(FWDamageTags.ENLIGHTEN_MINT_RESIST));
    }
    public static boolean immuneTO(@NotNull AbstractPlant plant, DamageSource source) {
        return (source.is(FWDamageTags.PLANT_IMMUNE) ||
                plant.getType().is(FWEntityTypeTags.FILA_MINT) && source.is(FWDamageTags.FILA_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.REINFORCE_MINT) && source.is(FWDamageTags.REINFORCE_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.BOMBARD_MINT) && source.is(FWDamageTags.BOMBARD_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.ARMA_MINT) && source.is(FWDamageTags.ARMA_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.CONTAIN_MINT) && source.is(FWDamageTags.CONTAIN_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.SPEAR_MINT) && source.is(FWDamageTags.SPEAR_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.PEPPER_MINT) && source.is(FWDamageTags.PEPPER_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.ENCHANT_MINT) && source.is(FWDamageTags.ENCHANT_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.WINTER_MINT) && source.is(FWDamageTags.WINTER_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.APPEASE_MINT) && source.is(FWDamageTags.APPEASE_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.AIL_MINT) && source.is(FWDamageTags.AIL_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.ENFORCE_MINT) && source.is(FWDamageTags.ENFORCE_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.CONCEAL_MINT) && source.is(FWDamageTags.CONCEAL_MINT_IMMUNE)) ||
                (plant.getType().is(FWEntityTypeTags.ENLIGHTEN_MINT) && source.is(FWDamageTags.ENLIGHTEN_MINT_IMMUNE));
    }

    public static Component plantFam(EntityType<?> type) {
        return Component.translatableWithFallback("tag.entity_type.floral_warfare." + famTLid(type), famBackupTL(type)).withStyle(famColor(type)).withStyle(ChatFormatting.BOLD);
    }

    public static String famTLid(EntityType<?> type) {
        if (type.is(FWEntityTypeTags.FILA_MINT))
            return "fila_mint_plants";
        if (type.is(FWEntityTypeTags.REINFORCE_MINT))
            return "reinforce_mint_plants";
        if (type.is(FWEntityTypeTags.BOMBARD_MINT))
            return "bombard_mint_plants";
        if (type.is(FWEntityTypeTags.ARMA_MINT))
            return "arma_mint_plants";
        if (type.is(FWEntityTypeTags.CONTAIN_MINT))
            return "contain_mint_plants";
        if (type.is(FWEntityTypeTags.SPEAR_MINT))
            return "spear_mint_plants";
        if (type.is(FWEntityTypeTags.PEPPER_MINT))
            return "pepper_mint_plants";
        if (type.is(FWEntityTypeTags.ENCHANT_MINT))
            return "enchant_mint_plants";
        if (type.is(FWEntityTypeTags.WINTER_MINT))
            return "winter_mint_plants";
        if (type.is(FWEntityTypeTags.APPEASE_MINT))
            return "appease_mint_plants";
        if (type.is(FWEntityTypeTags.AIL_MINT))
            return "ail_mint_plants";
        if (type.is(FWEntityTypeTags.ENFORCE_MINT))
            return "enforce_mint_plants";
        if (type.is(FWEntityTypeTags.CONCEAL_MINT))
            return "conceal_mint_plants";
        if (type.is(FWEntityTypeTags.ENLIGHTEN_MINT))
            return "enlighten_mint_plants";
        return "none";
    }

    private static String famBackupTL(EntityType<?> type) {
        if (type.is(FWEntityTypeTags.FILA_MINT))
            return "Fila-mint";
        if (type.is(FWEntityTypeTags.REINFORCE_MINT))
            return "Reinforce-mint";
        if (type.is(FWEntityTypeTags.BOMBARD_MINT))
            return "Bombard-mint";
        if (type.is(FWEntityTypeTags.ARMA_MINT))
            return "Arma-mint";
        if (type.is(FWEntityTypeTags.CONTAIN_MINT))
            return "Contain-mint";
        if (type.is(FWEntityTypeTags.SPEAR_MINT))
            return "Spear-mint";
        if (type.is(FWEntityTypeTags.PEPPER_MINT))
            return "Pepper-mint";
        if (type.is(FWEntityTypeTags.ENCHANT_MINT))
            return "Enchant-mint";
        if (type.is(FWEntityTypeTags.WINTER_MINT))
            return "Winter-mint";
        if (type.is(FWEntityTypeTags.APPEASE_MINT))
            return "Appease-mint";
        if (type.is(FWEntityTypeTags.AIL_MINT))
            return "Ail-mint";
        if (type.is(FWEntityTypeTags.ENFORCE_MINT))
            return "Enforce-mint";
        if (type.is(FWEntityTypeTags.CONCEAL_MINT))
            return "Conceal-mint";
        if (type.is(FWEntityTypeTags.ENLIGHTEN_MINT))
            return "Enlighten-mint";
        return "None";
    }

    private static ChatFormatting famColor(EntityType<?> type) {
        if (type.is(FWEntityTypeTags.FILA_MINT))
            return ChatFormatting.AQUA;
        if (type.is(FWEntityTypeTags.REINFORCE_MINT))
            return ChatFormatting.GOLD;
        if (type.is(FWEntityTypeTags.BOMBARD_MINT))
            return ChatFormatting.GOLD;
        if (type.is(FWEntityTypeTags.ARMA_MINT))
            return ChatFormatting.DARK_RED;
        if (type.is(FWEntityTypeTags.CONTAIN_MINT))
            return ChatFormatting.GRAY;
        if (type.is(FWEntityTypeTags.SPEAR_MINT))
            return ChatFormatting.DARK_GRAY;
        if (type.is(FWEntityTypeTags.PEPPER_MINT))
            return ChatFormatting.RED;
        if (type.is(FWEntityTypeTags.ENCHANT_MINT))
            return ChatFormatting.LIGHT_PURPLE;
        if (type.is(FWEntityTypeTags.WINTER_MINT))
            return ChatFormatting.BLUE;
        if (type.is(FWEntityTypeTags.APPEASE_MINT))
            return ChatFormatting.GREEN;
        if (type.is(FWEntityTypeTags.AIL_MINT))
            return ChatFormatting.DARK_PURPLE;
        if (type.is(FWEntityTypeTags.ENFORCE_MINT))
            return ChatFormatting.DARK_GREEN;
        if (type.is(FWEntityTypeTags.CONCEAL_MINT))
            return ChatFormatting.DARK_PURPLE;
        if (type.is(FWEntityTypeTags.ENLIGHTEN_MINT))
            return ChatFormatting.YELLOW;
        return ChatFormatting.GRAY;
    }
}