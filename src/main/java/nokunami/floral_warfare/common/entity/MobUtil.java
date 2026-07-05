package nokunami.floral_warfare.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.entity.PartEntity;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.api.common.IUpgradePlant;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import java.util.Map;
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

    public static boolean isPlayerFriendly(Entity entity, Player player) {
        return player.getTeam() == null || player.isAlliedTo(entity);
    }

    public static boolean isNotHypnotized(LivingEntity entity) {
        return !entity.hasEffect(FWEffects.HYPNOTIZED.get());
    }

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
        loadPacketData(entity, stack.getOrCreateTag());
        if (entity instanceof AbstractPlant plant) return plant.isPlantableOn(plant.level(), spawnPos, state, state.getCollisionShape(plant.level(), pos));
        return false;
    }
    public static boolean isPottableOn(Entity entity, Map<Item, PotInteraction> interactionMap, ItemStack stack) {
        loadPacketData(entity, stack.getOrCreateTag());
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

    public static void loadPacketData(Entity entity, CompoundTag tag) {
        if (entity instanceof AbstractPlant plant && tag.contains("ModifiedPacket")) {
            plant.loadFromPacketTag(tag);
        }
    }

    public static void setPotBeforePlanting(Entity entity, BlockPos pos) {
        if (entity instanceof AbstractPlant plant) {
            plant.setPotPos(pos);
            if (plant.isOrderedToSit()) plant.sit(false);
        }
    }

    public static int getSeedPacketCooldown(Entity entity) {
        return entity instanceof AbstractPlant plant ? plant.getPacketCooldown() : 0;
    }

    public static boolean isAnUpgradePlant(Entity upgrade) {
        return upgrade instanceof IUpgradePlant;
    }

    public static boolean isPacketModified(ItemStack stack) {
        return stack.getOrCreateTag().contains("ModifiedPacket");
    }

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

    // ------ [ MISC ]

    public static void tamedHealthStat(AbstractPlant plant, double value, double tamedValue) {
        attributeUtil(plant, Attributes.MAX_HEALTH).modify(plant.isTamed() ? tamedValue : value);
        if (plant.isTamed()) plant.setHealth((float) tamedValue);
    }

    public static void tamedStat(AbstractPlant plant, Attribute attribute, double value, double tamedValue) {
        attributeUtil(plant, attribute).modify(plant.isTamed() ? tamedValue : value);
    }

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

//    public static boolean projectileDespawnAnd(Entity entity, Entity projectile, double range) {
//        return projectileDespawnAnd(entity, projectile, range, 256);
//    }
//
//    public static boolean projectileDespawnAnd(Entity entity, Entity projectile, double min, double max) {
//        return entity instanceof Mob mob && mob.getTarget() == null && projectile.distanceTo(entity) > min
//                || projectile.distanceToSqr(entity) > max;
//    }

    public static boolean projectileDespawnAnd(Entity entity, AbstractPlantProjectile projectile, double min, double max) {
        var spawnPos = projectile.getSpawnPos();
        return entity instanceof Mob mob && mob.getTarget() == null && projectile.distanceTo(entity) > min
                || spawnPos != null && Math.sqrt(projectile.distanceToSqr(spawnPos.x, spawnPos.y, spawnPos.z)) > max;
    }

//    public static boolean projectileDespawnAnd(Entity entity, Entity projectile, double range) {
//        return entity instanceof Mob mob && mob.getTarget() == null || projectile.distanceTo(entity) > range
//                || projectile instanceof AbstractPlantProjectile plantProjectile
//                && projectile.distanceToSqr(plantProjectile.getSpawnPos().x, plantProjectile.getSpawnPos().y, plantProjectile.getSpawnPos().z) > range;
//    }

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

        public void add() {
            add(0, 0);
        }
        public void add(int duration, int level) {
            add(duration, level, false, true);
        }
        public void add(int duration, int level, boolean ambient, boolean visible) {
            add(duration, level, ambient, visible, visible);
        }
        public void add(int duration, int level, boolean ambient, boolean visible, boolean showIcon) {
            if (getEntity() != null) {
                getEntity().addEffect(new MobEffectInstance(effect, duration, level, ambient, visible, showIcon));
            }
        }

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

        public int getAmp() {
            if (getEntity() != null) {
                var inst = getEntity().getEffect(effect);
                if (inst != null) return inst.getAmplifier();
            }
            return 0;
        }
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

//    public static int adjustedTickDelay(int pAdjustment) {
//        return this.requiresUpdateEveryTick() ? pAdjustment : reducedTickDelay(pAdjustment);
//    }

    public static boolean playerInstaBuild(Entity entity) {
        if (entity instanceof Player player)
            return player.getAbilities().instabuild;
        return false;
    }

    public static boolean isPlantSwooned(Entity entity) {
        return entity instanceof AbstractPlant plant && !plant.isPlantAlive();
    }

    public static int reducedTickDelay(int reduction) {
        return Mth.positiveCeilDiv(reduction, 2);
    }

    public static AttributeSupplier.Builder defaultPlantAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.ATTACK_KNOCKBACK)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }
}