package nokunami.floral_warfare.api.util;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.entity.PartEntity;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.function.Supplier;

import static nokunami.floral_warfare.api.util.AttributeUtil.attributeUtil;

public class MobUtil {

    // ------ [ HURTING ]

    public static boolean customHurt(Entity target, ResourceKey<DamageType> source, Entity attacker, Entity directEntity, double amount) {
        return customHurt(target, target.damageSources().source(source, attacker, directEntity), amount);
    }
    public static boolean customHurt(Entity target, ResourceKey<DamageType> source, Entity attacker, double amount) {
        return customHurt(target, target.damageSources().source(source, attacker), amount);
    }
    public static boolean customHurt(Entity target, ResourceKey<DamageType> source, double amount) {
        return customHurt(target, target.damageSources().source(source), amount);
    }

    public static boolean customHurt(Entity target, DamageSource source, double amount) {
        return target.hurt(source, (float) amount);
    }

    // ------ [ TARGETING ]

    public static boolean allied(Entity alliedTo, Entity target) { return alliedTo.isAlliedTo(target); }

    public static boolean hypnotized(Entity target) {
        // TODO: update this method when hypnotized is finalized.
        return false;
    }

    public static boolean isTarget(Entity attacker, Entity target) {
        return attacker instanceof Mob mob && mob.getTarget() == target;
    }

//    public static boolean isNeutralAttackable(Entity attacker, Entity target) {
//        return attacker instanceof NeutralMob neutral
//                && target instanceof LivingEntity living
//                && neutral.isAngry() && neutral
//                ;
//    }

//    public static boolean isOwnableAttackable(Entity attacker, Entity target) {
//        return attacker instanceof OwnableEntity oe && target instanceof LivingEntity living
//                && oe.getOwner() != null
//                && (!oe.getOwner().is(living))
//                ;
//    }

    public static boolean isSeenAsEnemyByPlant(Entity plant, Entity target) {
//        return target instanceof Mob mob && isNotHypnotized(mob) && mob instanceof Enemy && isNeutral(plant, target)
//                && (
//                        isEnemyNotTamed(plant, target)
//                        || (
//                                isTargetingFriendly(mob)
//                                || isGardenerOrOwnerAttacked(plant, mob)
//                            )
//                        || mob instanceof AbstractBrainMuncher
//                    );

//        if (target instanceof LivingEntity living && !isNotHypnotized(living)) return false;
//        if (target instanceof AbstractBrainMuncher) return true;
//        return target instanceof Mob mob && mob instanceof Enemy && isNeutral(plant, target)
//                && (isEnemyNotTamed(plant, target)
//                || (isTargetingFriendly(mob) || isGardenerOrOwnerAttacked(plant, mob))
//        );
        boolean isTarget = isTarget(plant, target);
        boolean isTargeted = isTarget(target, plant);

        if (hypnotized(target) || allied(plant, target)) return false;
        return (isTarget || isTargeted || target instanceof Enemy || isGardenerOrOwnerAttacked(plant, target));
    }

    public static boolean isGardenerOrOwnerAttacked(Entity plant, Entity target) {
//        if (plant instanceof AbstractPlant ap && target instanceof Mob mob) {
//            var mobTarget = mob.getTarget();
//            var owner = ap.getOwner();
//            var gardener = ap.getGardener();
//            return mobTarget != null && !isAttackedByPlayer(ap, mobTarget)
//                    && (
//                            mobTarget instanceof AbstractPlant
//                            || owner != null && target.is(owner)
//                            || gardener != null && target.is(gardener)
//                        );
//        }
//        return false;
        return plant instanceof AbstractPlant ap && target instanceof Mob mob
                && mob.getTarget() != null && isAttackedByPlayer(ap, mob.getTarget())
                && (mob.getTarget() instanceof AbstractPlant
                || ap.getOwner() != null && target.is(ap.getOwner())
                || ap.getGardener() != null && target.is(ap.getGardener())
        );
    }

    public static boolean isGardenerOrOwner(Entity entity, Entity owner) {
        return entity instanceof AbstractPlant plant && owner instanceof LivingEntity living
                && (
//                        plant.getOwner() != null && plant.getOwner().is(owner)
//                        || plant.getGardener() != null && plant.getGardener().is(owner)
                        plant.isOwnedBy(living) || plant.isGrownBy(living)
                    );
    }

    public static boolean isAttackedByPlayer(Entity victim, Entity abuser) {
        return victim instanceof LivingEntity l
                && abuser instanceof Player pp
                && l.getLastAttacker() instanceof Player
                && pp.getLastHurtMob() == l;
    }

    @Nullable
    public static LivingEntity getLastHurtByEntity(Entity attacker) {
        return attacker instanceof LivingEntity living ? living.getLastHurtByMob() : null;
    }

    @Nullable
    public static LivingEntity getLastHurtEntity(Entity attacker) {
        return attacker instanceof LivingEntity living ? living.getLastHurtMob() : null;
    }

    public static boolean isEnemyNotTamed(Entity attacker, Entity target) {
        return !(target instanceof Mob mob)
                || mob.getTarget() == attacker
                || !(target instanceof OwnableEntity ownable)
                || ownable.getOwner() == null;
    }

//    public static boolean isNeutral(Entity attacker, Entity target) {
//        return !(target instanceof NeutralMob mob) || mob.isAngry()
//                || mob.getTarget() instanceof AbstractPlant
//                || mob.getTarget() instanceof Player
//                || mob.getTarget() == attacker
//                || isTargetingFriendly(target);
//    }

    /**
     * @param entity to be checked.
     * @return true if entity is not null and is alive.
     */
    public static boolean isEntityValid(Entity entity) { return entity != null && entity.isAlive(); }

    public static boolean isPeacefulMode(@NotNull Level level) { return level.getDifficulty() == Difficulty.PEACEFUL; }

    public static boolean validHealTarget(Entity target) {
        return !isTargetingFriendly(target) && isEntityHurt(target);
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
                && (mob.getTarget() != null
                && mob.getTarget().isAlliedTo(entity)
                || mob.getTarget() instanceof AbstractPlant);
    }

    public static boolean isPlayerFriendly(Entity entity, Player player) {
        return player.getTeam() == null || player.isAlliedTo(entity);
    }

    public static boolean isNotHypnotized(LivingEntity entity) { return !entity.hasEffect(FWEffects.HYPNOTIZED.get()); }

    public static boolean isValidAttackTarget(Entity me, Entity attacker) {
        return attacker instanceof Mob mob
                && mob.getTarget() != null
                && mob.getTarget() == me
                || (
                        me instanceof Mob at
                        && at.getTarget() == attacker
                    )
                || me instanceof Mob tamedMob
                && tamedMob.getTarget() == attacker;
    }

    public static boolean isRequestingSun(Entity entity) {
        return entity instanceof ISolarPower sp && sp.requestForSun();
    }

    public static boolean isValidSunCollector(Entity entity) {
        return entity instanceof ISolarPower sp && (!sp.getBank().capReached() || sp.requestForSun());
    }

    // ------ [ INTERACTION ]

    public static boolean isSmallerThan(Entity entity, double width, double height) {
        return (entity.getBbWidth() < width && entity.getBbHeight() < height);
    }

    public static boolean isChompable(Entity entity, double width, double height) {
        return entity.isAttackable() &&
                (entity instanceof AbstractBrainMuncher zombie ? !zombie.isDecaying() : !entity.isRemoved())
                && isSmallerThan(entity, width, height)
                && !entity.getType().is(FWEntityTypeTags.UNCHOMPABLE);
    }

    public static boolean isChompable(Entity plant, Entity target) { return isChompable(plant, target, 1.6, 1.35); }
    public static boolean isChompable(Entity plant, Entity target, double width, double height) {
        return target.isAttackable() &&
                (target instanceof AbstractBrainMuncher zombie ? !zombie.isDecaying() : !target.isRemoved())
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
                || target instanceof AbstractBrainMuncher
                || isPartEntity(attacker, target);
    }

    public static boolean isPartEntity(Entity attacker, Entity target) {
        return target instanceof PartEntity<?> partEntity
                && partEntity.getParent() != null
                && partEntity.getParent() instanceof Mob mob
                && isValidAttackTarget(attacker, mob);
    }

    public static int getSunCost(Entity entity) {
        if (entity instanceof AbstractPlant plant) return plant.getSunCost();
        return 0;
    }

    public static boolean isPlantableOn(Entity entity, BlockState state, BlockPos pos, BlockPos spawnPos, ItemStack stack) {
//        loadPacketData(entity, stack.getOrCreateTag());
        if (entity instanceof AbstractPlant plant) return plant.isPlantableOn(plant.level(), spawnPos, state, state.getCollisionShape(plant.level(), pos));
        return false;
    }
    public static boolean isPottableOn(Entity entity, Map<Item, PotInteraction> interactionMap, ItemStack stack) {
//        loadPacketData(entity, stack.getOrCreateTag());
        if (entity instanceof AbstractPlant plant) return plant.isPottableOn(interactionMap);
        return false;
    }

    public static boolean checkForSpace(Entity entity) {
        if (entity != null) {
            var list = entity.level().getEntitiesOfClass(AbstractPlant.class, entity.getBoundingBox());
            return list.isEmpty();
        }
        return false;
    }

    public static void playPlantingSound(Entity entity) {
        if (entity instanceof AbstractPlant plant) {
            plant.playSound(plant.getPacketSound(), 0.5F, 1);
        }
    }

//    public static void loadPacketData(Entity entity, CompoundTag tag) {
//        if (entity instanceof AbstractPlant plant && tag.contains("ModifiedPacket")) {
//            plant.loadFromPacketTag(tag);
//        }
//    }

    public static void setPotBeforePlanting(Entity entity, BlockPos pos) {
        if (entity instanceof AbstractPlant plant) {
            plant.setPotPos(pos);
            plant.setPosToPot(pos);
            if (plant.isOrderedToSit()) plant.sit(false);
        }
    }

    public static int getSeedPacketCooldown(Entity entity) {
        return entity instanceof AbstractPlant plant ? plant.getPacketCooldown() : 0;
    }

    public static boolean isAnUpgradePlant(Entity upgrade) { return upgrade instanceof IUpgradePlant; }

    public static boolean isPlantUpgradable(Entity upgrade, Entity target) {
        return upgrade instanceof IUpgradePlant upgradePlant && target instanceof AbstractPlant abstractPlant
                && upgradePlant.getPreUpgradePlant() == abstractPlant.getType();
    }

    public static InteractionResult upgradeFailedMsg(Player player, Entity upgrade, int i) {
        if (upgrade instanceof IUpgradePlant plant)
            plant.upgradeFailedMsg(player, i);
        player.level().playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
        return InteractionResult.CONSUME;
    }

    public static void convertPlant(Entity upgrade, Entity target) {
        if (upgrade instanceof IUpgradePlant && target instanceof AbstractPlant plant) {
            plant.convertPlant(upgrade.getType(), true);
        }
    }

    public static BlockPos blockPosFromVec3(Vec3 pos) {
        return new BlockPos((int) pos.x(), (int) pos.y(), (int) pos.z());
    }

    // ------ [ MISC ]

    public static void tamedHealthStat(AbstractPlant plant, double tamedValue) {
        attributeUtil(plant, Attributes.MAX_HEALTH).modify(plant.isTamed() ? Math.max(tamedValue, plant.getHealth()) : plant.getHealth());
        if (plant.isTamed()) plant.setHealth((float) tamedValue);
    }

    public static void tamedStat(AbstractPlant plant, Attribute attribute, double tamedValue) {
        if (plant.isTamed()) attributeUtil(plant, attribute).modify(tamedValue);
    }

    public static boolean percentHP(LivingEntity plant, float percent) {
        return plant.getHealth() < (plant.getMaxHealth() * percent);
    }

    public static boolean projectileDespawnAnd(Entity entity, AbstractPlantProjectile projectile, double min, double max) {
        var spawnPos = projectile.getSpawnPos();
        return entity instanceof Mob mob && mob.getTarget() == null && projectile.distanceTo(entity) > min
                || spawnPos != null && Math.sqrt(projectile.distanceToSqr(spawnPos.x, spawnPos.y, spawnPos.z)) > max;
    }
    public static boolean projectileDespawnAnd(AbstractPlantProjectile projectile) {
        var spawnPos = projectile.getSpawnPos();
        var dist = projectile.getDespawnDistance();
//        return spawnPos != null && Math.sqrt(projectile.distanceToSqr(spawnPos)) > dist;
        return spawnPos != null && Math.sqrt(projectile.distanceToSqr(spawnPos)) > dist;
    }

    public static void levelPlaySound(Level level, BlockPos pos, Supplier<SoundEvent> sound, SoundSource source, float vol, float pitch) {
        levelPlaySound(level, pos.getX(), pos.getY(), pos.getZ(), sound.get(), source, vol, pitch);
    }
    public static void levelPlaySound(Level level, BlockPos pos, SoundEvent sound, SoundSource source, float vol, float pitch) {
        levelPlaySound(level, pos.getX(), pos.getY(), pos.getZ(), sound, source, vol, pitch);
    }

    public static void levelPlaySound(Level level, double pX, double pY, double pZ, Supplier<SoundEvent> sound, SoundSource source, float vol, float pitch) {
        levelPlaySound(level, pX, pY, pZ, sound.get(), source, vol, pitch);
    }
    public static void levelPlaySound(Level level, double pX, double pY, double pZ, SoundEvent sound, SoundSource source, float vol, float pitch) {
        level.playSound(null, pX, pY, pZ, sound, source, vol, pitch);
    }

    public static boolean playerInstaBuild(Entity entity) {
        if (entity instanceof Player player)
            return player.getAbilities().instabuild;
        return false;
    }

    public static boolean isPlantSwooned(Entity entity) {
        return entity instanceof AbstractPlant plant && !plant.isPlantAlive();
    }

    public static AttributeSupplier.Builder defaultPlantAttributes() {
        return AttributeSupplier.builder()
                .add(Attributes.MAX_HEALTH)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.MOVEMENT_SPEED)
                .add(Attributes.ARMOR)
                .add(Attributes.ARMOR_TOUGHNESS)
                .add(ForgeMod.SWIM_SPEED.get())
                .add(ForgeMod.NAMETAG_DISTANCE.get())
                .add(ForgeMod.ENTITY_GRAVITY.get())
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get())

                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_KNOCKBACK, 0)
                .add(Attributes.ATTACK_SPEED, 1)
                ;
    }

    public static double distanceToSqr(Entity entity, AABB boundingBox) {
        double dx = Math.max(Math.max(entity.getBoundingBox().minX - boundingBox.maxX, boundingBox.minX - entity.getBoundingBox().maxX), 0);
        double dy = Math.max(Math.max(entity.getBoundingBox().minY - boundingBox.maxY, boundingBox.minY - entity.getBoundingBox().maxY), 0);
        double dz = Math.max(Math.max(entity.getBoundingBox().minZ - boundingBox.maxZ, boundingBox.minZ - entity.getBoundingBox().maxZ), 0);
        return Mth.lengthSquared(dx, dy, dz);
    }
}