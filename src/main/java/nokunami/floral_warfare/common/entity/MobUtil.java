package nokunami.floral_warfare.common.entity;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.PlantPersonality;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWEffects;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWTags.*;

public class MobUtil {

    public static boolean isGardenerOrOwnerAttacked(Entity plant, Entity target) {
        if (plant instanceof AbstractPlant abstractPlant && target instanceof Mob mob) {
            LivingEntity mobTarget = mob.getTarget();
            LivingEntity owner = abstractPlant.getOwner();
            LivingEntity gardener = abstractPlant.getGardener();
            return mobTarget != null && !isAttackedByPlayer(abstractPlant, mobTarget) && (mobTarget instanceof AbstractPlant || (owner != null && target.is(owner)) || (gardener != null && target.is(gardener)));
        }
        return false;
    }

    public static void customHurt(Entity entity, ResourceKey<DamageType> source, float amount) {
        customHurt(entity, entity.damageSources().source(source), amount);
    }

    public static void customHurt(Entity entity, DamageSource source, float amount) {
        entity.hurt(source, amount);
        entity.invulnerableTime = 0;
        if (entity instanceof LivingEntity living)
            living.hurtTime = 0;
    }

    public static boolean isGardenerOrOwner(Entity entity, Entity owner) {
        return entity instanceof AbstractPlant plant && ((plant.getOwner() != null && plant.getOwner().is(owner)) || (plant.getGardener() != null && plant.getGardener().is(owner)));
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

    public static boolean isSeenAsEnemy(Entity attacker, Entity target) {
//        return target instanceof Enemy /*&& isNotHypnotized(target) */&& isEnemyNotTamed(attacker, target) && (isTargetPlayer(attacker) || isTargetingMe(attacker, target));
        return target instanceof Mob mob && mob instanceof Enemy &&
                (isEnemyNotTamed(attacker, target) || (isTargetingFriendly(mob) || isGardenerOrOwnerAttacked(attacker, mob)));
    }

    public static boolean canHitEnemy(Entity attacker, Entity victim) {
        if (attacker instanceof Mob plant && victim instanceof Mob mob) {
            if (mob instanceof Enemy) {
                if (victim == attacker) return false;
                if (mob instanceof OwnableEntity o && o.getOwner() != null && !isTargetingFriendly(mob)) return false;
                return (isNotHypnotized(mob) || isGardenerOrOwnerAttacked(plant, mob)) && isEnemyNotTamed(attacker, victim);
            } else {
                return isGardenerOrOwnerAttacked(attacker, mob);
            }
        }
        return true;
    }

    public static boolean isTargetingFriendly(Mob mob) {
        return mob.getTarget() instanceof Player || mob.getTarget() instanceof AbstractPlant;
    }

    public static boolean isTargetPlayer(Entity entity) {
        return entity instanceof Mob mob && !(mob instanceof AbstractPlant) && mob.getTarget() instanceof Player;
    }

    public static boolean isNotHypnotized(Mob entity) {
        return !entity.hasEffect(FWEffects.HYPNOTIZED.get());
    }

    public static boolean isTargetingMe(Entity entity1, Entity entity2) {
        return entity2 instanceof Mob t && t.getTarget() != null && t.getTarget() == entity1 || (entity1 instanceof Mob at && at.getTarget() == entity2);
    }

    public static boolean isEnemyNotTamed(Entity attacker, Entity target) {
        return !(target instanceof Mob mob) || mob.getTarget() == attacker || !(target instanceof OwnableEntity ownable) || ownable.getOwner() == null;
    }

    public static boolean weakTO(@NotNull AbstractPlant plant, DamageSource source) {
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
    public static boolean resistTO(@NotNull AbstractPlant plant, DamageSource source) {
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
    public static boolean immuneTO(@NotNull AbstractPlant plant, DamageSource source) {
        return (plant.getType().is(FILA_MINT) && source.is(FILA_MINT_IMMUNE)) ||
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

    public static boolean moodInteraction(AbstractPlant plant) {
        int random = plant.getRandom().nextIntBetweenInclusive(0, 10);
        if (plant.getMood(PlantMood.IS_DEPRESSED)) return false;
        else if (plant.getMood(PlantMood.IS_SAD)) return plant.getRandom().nextBoolean();

        return true;
    }

    public static boolean personalityInteraction(AbstractPlant plant) {
        int random = plant.getRandom().nextIntBetweenInclusive(0, 10);
        if (plant.getPlantPersonality(PlantPersonality.NARCISSISTIC.id())) {
            int i = Math.max(0, Math.min(random, 3));
            return i == 0;
        } else if (plant.getPlantPersonality(PlantPersonality.INSECURE.id()) || plant.getPlantPersonality(PlantPersonality.NEUROTIC.id())) {
            int i = Math.max(0, Math.min(random, 1));
            return i == 0;
        }
        return true;
    }
}
