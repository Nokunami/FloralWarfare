package nokunami.floral_warfare.common.entity;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEffects;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWTags.*;

public class MobUtil {

    public static boolean isGardenerOrOwnerAttacked(Entity plant, Entity target) {
        if (plant instanceof BasePlant abstractPlant && target instanceof Mob mob) {
            LivingEntity mobTarget = mob.getTarget();
            LivingEntity owner = abstractPlant.getOwner();
            LivingEntity gardener = abstractPlant.getGardener();
            return mobTarget != null && !isAttackedByPlayer(abstractPlant, mobTarget) && (mobTarget instanceof BasePlant || (owner != null && target.is(owner)) || (gardener != null && target.is(gardener)));
        }
        return false;
    }

    public static void customHurt(Entity target, ResourceKey<DamageType> source, Entity attacker, float amount) {
        target.hurt(attacker.damageSources().source(source, attacker), amount);
        target.invulnerableTime = 0;
    }

    public static void customHurt(Entity entity, ResourceKey<DamageType> source, float amount) {
        customHurt(entity, entity.damageSources().source(source), amount);
    }

    public static void customHurt(Entity entity, DamageSource source, float amount) {
        entity.hurt(source, amount);
        entity.invulnerableTime = 0;
    }

    public static boolean isGardenerOrOwner(Entity entity, Entity owner) {
        return entity instanceof BasePlant plant && ((plant.getOwner() != null && plant.getOwner().is(owner)) || (plant.getGardener() != null && plant.getGardener().is(owner)));
    }

    public static boolean projectileDespawnAnd(Entity entity, Entity projectile, double range) {
        return entity instanceof Mob mob && mob.getTarget() == null && projectile.distanceTo(entity) > range;
    }

    public static boolean projectileDespawnOr(Entity entity, Entity projectile, double range) {
        return entity instanceof Mob mob && mob.getTarget() == null || projectile.distanceTo(entity) > range;
    }

    public static boolean isTargetInRange(Entity entity, double range) {
        Mob plant = (Mob) entity;
        Entity enemy = plant.getTarget();
        return isTargetValid(plant) && enemy != null && enemy.distanceTo(enemy) < range;
    }

    public static boolean isTargetValid(Entity entity) {
        return entity instanceof Mob plant && plant.getTarget() != null;
    }

    public static boolean percentHP(LivingEntity plant, float percent) {
        return plant.getHealth() < (plant.getMaxHealth() * percent);
    }

    public static boolean isAttackedByPlayer(Entity victim, Entity abuser) {
        return victim instanceof LivingEntity l && abuser instanceof Player pp && l.getLastAttacker() instanceof Player && pp.getLastHurtMob() == l;
    }

    public static boolean validHealTarget(Entity target) {
        return target instanceof Mob mob && !isTargetingFriendly(mob) && isEntityHurt(mob);
    }

    public static boolean validEffectTarget(Entity target, MobEffectCategory category) {
//        return target instanceof Mob mob && mob.getActiveEffects().stream().findAny().filter(e -> e.getEffect().getCategory() == category).isPresent() && !isTargetingFriendly(mob);
        return target instanceof LivingEntity living
                && living.getActiveEffects().stream().findAny().filter(e -> e.getEffect().getCategory() == category).isPresent()
                && !(living instanceof Enemy);
    }

    public static boolean validReviveTarget(Entity target) {
        return target instanceof BasePlant plant && !plant.isPlantAlive();
    }

    public static boolean isEntityHurt(Entity entity) {
        return entity instanceof LivingEntity living && living.getHealth() < living.getMaxHealth();
    }

    public static boolean isSeenAsEnemy(Entity attacker, Entity target) {
        return target instanceof Mob mob && isNotHypnotized(mob)
                && mob instanceof Enemy && isNeutral(attacker, target)
                && (isEnemyNotTamed(attacker, target) || (isTargetingFriendly(mob) || isGardenerOrOwnerAttacked(attacker, mob)));
    }

    public static boolean canHitTarget(Entity attacker, Entity victim) {
        return victim instanceof Enemy || (attacker instanceof Mob mob && mob.getTarget() == victim) || isValidAttackTarget(attacker, victim);
    }

    public static boolean isTargetingFriendly(Entity entity) {
        return entity instanceof Mob mob && (mob.getTarget() instanceof Player || mob.getTarget() instanceof BasePlant);
    }

    public static boolean isNotHypnotized(LivingEntity entity) {
        return !entity.hasEffect(FWEffects.HYPNOTIZED.get());
    }

    public static boolean isValidAttackTarget(Entity me, Entity attacker) {
        return attacker instanceof Mob t && t.getTarget() != null && t.getTarget() == me || (me instanceof Mob at && at.getTarget() == attacker) || me instanceof Mob mob && mob.getTarget() == attacker;
    }

    public static boolean isEnemyNotTamed(Entity attacker, Entity target) {
        return !(target instanceof Mob mob) || mob.getTarget() == attacker || !(target instanceof OwnableEntity ownable) || ownable.getOwner() == null;
    }

    public static boolean isNeutral(Entity attacker, Entity target) {
//        return !(target instanceof Mob mob) || mob.getTarget() == attacker || !(target instanceof NeutralMob neutralMob) || neutralMob.getTarget() == null;
        if (!(target instanceof NeutralMob mob)) return true;
        return mob.isAngry() || mob.getTarget() instanceof BasePlant || mob.getTarget() instanceof Player || mob.getTarget() == attacker;
    }

    public static boolean isSmallerThan(Entity entity, double width, double height) {
//        return !(entity.getBbWidth() < width || entity.getBbHeight() < height);
//        return entity.getBbHeight() < width && entity.getBbHeight() < height;
        return (entity.getBbWidth() > width || entity.getBbHeight() > height);
    }

    public static void tamedHealthStat(BasePlant plant, boolean tamed, double value, double tamedValue) {
        if (tamed) {
            plant.getAttribute(Attributes.MAX_HEALTH).setBaseValue(tamedValue);
            plant.setHealth((float) tamedValue);
        } else plant.getAttribute(Attributes.MAX_HEALTH).setBaseValue(value);
    }

    public static void tamedStat(BasePlant plant, Attribute attribute, boolean tamed, double value, double tamedValue) {
        plant.getAttribute(attribute).setBaseValue(tamed ? tamedValue : value);
    }

    public static boolean targetHasLineOfSight(Entity entity1, Entity entity2) {
        return entity2 instanceof Mob mob && mob.getTarget() == entity1 && mob.hasLineOfSight(entity1);
    }

    public static boolean weakTO(@NotNull BasePlant plant, DamageSource source) {
        return (plant.getType().is(FILA_MINT) && source.is(FILA_MINT_WEAK) && !(source.is(FILA_MINT_IMMUNE) || source.is(FILA_MINT_RESIST))) ||
                (plant.getType().is(REINFORCE_MINT) && source.is(REINFORCE_MINT_WEAK) && !(source.is(REINFORCE_MINT_IMMUNE) || source.is(REINFORCE_MINT_RESIST))) ||
                (plant.getType().is(BOMBARD_MINT) && source.is(BOMBARD_MINT_WEAK) && !(source.is(BOMBARD_MINT_IMMUNE) || source.is(BOMBARD_MINT_RESIST))) ||
                (plant.getType().is(ARMA_MINT) && source.is(ARMA_MINT_WEAK) && !(source.is(ARMA_MINT_IMMUNE) || source.is(ARMA_MINT_RESIST))) ||
                (plant.getType().is(CONTAIN_MINT) && source.is(CONTAIN_MINT_WEAK) && !(source.is(CONTAIN_MINT_IMMUNE) || source.is(CONTAIN_MINT_RESIST))) ||
                (plant.getType().is(SPEAR_MINT) && source.is(SPEAR_MINT_WEAK) && !(source.is(SPEAR_MINT_IMMUNE) || source.is(SPEAR_MINT_RESIST))) ||
                (plant.getType().is(PEPPER_MINT) && source.is(PEPPER_MINT_WEAK) && !(source.is(PEPPER_MINT_IMMUNE) || source.is(PEPPER_MINT_RESIST))) ||
                (plant.getType().is(ENCHANT_MINT) && source.is(ENCHANT_MINT_WEAK) && !(source.is(ENCHANT_MINT_IMMUNE) || source.is(ENCHANT_MINT_RESIST))) ||
                (plant.getType().is(WINTER_MINT) && source.is(WINTER_MINT_WEAK) && !(source.is(WINTER_MINT_IMMUNE) || source.is(WINTER_MINT_RESIST))) ||
                (plant.getType().is(APPEASE_MINT) && source.is(APPEASE_MINT_WEAK) && !(source.is(APPEASE_MINT_IMMUNE) || source.is(APPEASE_MINT_RESIST))) ||
                (plant.getType().is(AIL_MINT) && source.is(AIL_MINT_WEAK) && !(source.is(AIL_MINT_IMMUNE) || source.is(AIL_MINT_RESIST))) ||
                (plant.getType().is(ENFORCE_MINT) && source.is(ENFORCE_MINT_WEAK) && !(source.is(ENFORCE_MINT_IMMUNE) || source.is(ENFORCE_MINT_RESIST))) ||
                (plant.getType().is(CONCEAL_MINT) && source.is(CONCEAL_MINT_WEAK) && !(source.is(CONCEAL_MINT_IMMUNE) || source.is(CONCEAL_MINT_RESIST))) ||
                (plant.getType().is(ENLIGHTEN_MINT) && source.is(ENLIGHTEN_MINT_WEAK) && !(source.is(ENLIGHTEN_MINT_IMMUNE) || source.is(ENLIGHTEN_MINT_RESIST)));
    }
    public static boolean resistTO(@NotNull BasePlant plant, DamageSource source) {
        return (plant.getType().is(FILA_MINT) && source.is(FILA_MINT_RESIST)) ||
                (plant.getType().is(REINFORCE_MINT) && source.is(REINFORCE_MINT_RESIST)) ||
                (plant.getType().is(BOMBARD_MINT) && source.is(BOMBARD_MINT_RESIST)) ||
                (plant.getType().is(ARMA_MINT) && source.is(ARMA_MINT_RESIST)) ||
                (plant.getType().is(CONTAIN_MINT) && source.is(CONTAIN_MINT_RESIST)) ||
                (plant.getType().is(SPEAR_MINT) && source.is(SPEAR_MINT_RESIST)) ||
                (plant.getType().is(PEPPER_MINT) && source.is(PEPPER_MINT_RESIST)) ||
                (plant.getType().is(ENCHANT_MINT) && source.is(ENCHANT_MINT_RESIST)) ||
                (plant.getType().is(WINTER_MINT) && source.is(WINTER_MINT_RESIST)) ||
                (plant.getType().is(APPEASE_MINT) && source.is(APPEASE_MINT_RESIST)) ||
                (plant.getType().is(AIL_MINT) && source.is(AIL_MINT_RESIST)) ||
                (plant.getType().is(ENFORCE_MINT) && source.is(ENFORCE_MINT_RESIST)) ||
                (plant.getType().is(CONCEAL_MINT) && source.is(CONCEAL_MINT_RESIST)) ||
                (plant.getType().is(ENLIGHTEN_MINT) && source.is(ENLIGHTEN_MINT_RESIST));
    }
    public static boolean immuneTO(@NotNull BasePlant plant, DamageSource source) {
        return (source.is(PLANT_IMMUNE) ||
                plant.getType().is(FILA_MINT) && source.is(FILA_MINT_IMMUNE)) ||
                (plant.getType().is(REINFORCE_MINT) && source.is(REINFORCE_MINT_IMMUNE)) ||
                (plant.getType().is(BOMBARD_MINT) && source.is(BOMBARD_MINT_IMMUNE)) ||
                (plant.getType().is(ARMA_MINT) && source.is(ARMA_MINT_IMMUNE)) ||
                (plant.getType().is(CONTAIN_MINT) && source.is(CONTAIN_MINT_IMMUNE)) ||
                (plant.getType().is(SPEAR_MINT) && source.is(SPEAR_MINT_IMMUNE)) ||
                (plant.getType().is(PEPPER_MINT) && source.is(PEPPER_MINT_IMMUNE)) ||
                (plant.getType().is(ENCHANT_MINT) && source.is(ENCHANT_MINT_IMMUNE)) ||
                (plant.getType().is(WINTER_MINT) && source.is(WINTER_MINT_IMMUNE)) ||
                (plant.getType().is(APPEASE_MINT) && source.is(APPEASE_MINT_IMMUNE)) ||
                (plant.getType().is(AIL_MINT) && source.is(AIL_MINT_IMMUNE)) ||
                (plant.getType().is(ENFORCE_MINT) && source.is(ENFORCE_MINT_IMMUNE)) ||
                (plant.getType().is(CONCEAL_MINT) && source.is(CONCEAL_MINT_IMMUNE)) ||
                (plant.getType().is(ENLIGHTEN_MINT) && source.is(ENLIGHTEN_MINT_IMMUNE));
    }
}
