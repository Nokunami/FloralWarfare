package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.*;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class GatlingPea extends AbstractPeashooter implements IUpgradePlant {
    public static final EntityDataAccessor<Integer> GATLING = SynchedEntityData.defineId(GatlingPea.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Boolean> GATLING_MODE = SynchedEntityData.defineId(GatlingPea.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Boolean> ALT = SynchedEntityData.defineId(GatlingPea.class, EntityDataSerializers.BOOLEAN);

    public AnimationState gatlingOn = new AnimationState(), gatlingOff = new AnimationState();

    public GatlingPea(EntityType<? extends GatlingPea> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.32)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                ;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(GATLING, 0);
        entityData.define(GATLING_MODE, false);
        entityData.define(ALT, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Gatling", getGatling());
        tag.putBoolean("GatlingMode", isGatlingMode());
        tag.putBoolean("Alternate", isAlt());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setGatling(tag.getInt("Gatling"));
        setGatlingMode(tag.getBoolean("GatlingMode"));
        setAlt(tag.getBoolean("Alternate"));
    }

    public int getGatling() { return entityData.get(GATLING); }
    public void setGatling(int amount) { entityData.set(GATLING, amount); }

    public void addGatling(int amount) { if (!isGatlingMode()) setGatling(getGatling() + amount); }

    public boolean isGatlingMode() { return entityData.get(GATLING_MODE); }
    public void setGatlingMode(boolean mode) { entityData.set(GATLING_MODE, mode); }

    public boolean isAlt() { return entityData.get(ALT); }
    public void setAlt(boolean b) { entityData.set(ALT, b); }

//    @Override
//    public void tick() {
//        super.tick();
//        if (getGatling() >= 10) {
//            setAmmoAmount(40);
//            setGatling(0);
//            setGatlingMode(true);
//        }
//        if (getAmmoAmount() <= 0) {
//            setGatlingMode(false);
//
//        }
//        setDefaultAmmoAmount(isGatlingMode() ? 80 : 4);
//    }

    @Override
    public void animationTick() {
        super.animationTick();
//        actionAnim2.animateWhen(isGatlingMode() && isPlantAlive() && (shouldAttackOnSight() || isAggressive()), tickCount);
//        actionAnim3.animateWhen(!isGatlingMode() || (isGatlingMode() && !shouldAttackOnSight() && !isAggressive() || !isPlantAlive()), tickCount);
        gatlingOn.animateWhen(isGatlingMode() && isPlantAlive() && (shouldAttackOnSight() || isAggressive()), tickCount);
        gatlingOff.animateWhen(!isGatlingMode() || (isGatlingMode() && !shouldAttackOnSight() && !isAggressive() || !isPlantAlive()), tickCount);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 40);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 3.5);
    }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().gatlingPea)
                ;
    }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, tag, isTamed, isBaby);
        tag.putBoolean("Alt", isAlt());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        setAlt(tag.getBoolean("Alt"));
    }

    @Override
    public void getDataFromUpgradePacket(AbstractPlant plant) {
        if (plant instanceof Repeater repeater) repeater.setAlt(true);
    }

    @Override
    public boolean extraUpgradeConditions(Player player, AbstractPlant plant) {
        return playerInstaBuild(player) || plant.getExp() >= getMaxLevel();
    }

    @Override
    public void upgradeFailedMsg(Player player, int i) {
        if (i > 0) {
            player.displayClientMessage(Component.translatableWithFallback(
                            InteractionIds.upgradeFailedLevel,
                            "%s does not have enough experience to upgrade to %s",
                            getPreUpgradePlant().getDescription(),
                            getUpgradedPlant().getDescription()
                    ).withStyle(ChatFormatting.RED),
                    true);
        } else IUpgradePlant.super.upgradeFailedMsg(player, i);
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.REPEATER.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.GATLING_PEA.get(); }

    @Override public void syncedActions(int id) { blink(isGatlingMode() ? 1 : 5); }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        if (random.nextIntBetweenInclusive(0, 3) == 2) addGatling(1);
        if (getGatling() >= 10) {
            setRepeats(81);
            setGatling(0);
            setGatlingMode(true);
        }
        if (isGatlingMode() && getRepeats() <= 0) {
            setGatlingMode(false);
        }
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(isGatlingMode())
                .action(mob -> {
                    int v = isGatlingMode() ? (int) Math.max(getHealth() / getMaxHealth() * 4, 1) : 5;
                    return new ActionInterval(27, v, 5);
                })
                .repeat(mob -> isGatlingMode() ? 80 : 4, mob -> !isGatlingMode(), true)
                ;
    }

    @Override
    public void playAttackSound() {
        float gatling = getGatling() <= 0 ? 0 : (float) (getGatling() + 5) / 15;
//        float ammo = (float) (getRepeats() + 40) / 80;
        float ammo = (float) 80 / (getRepeats() + 40);
        float gatlingVol = isGatlingMode() ? 1 : gatling / 3;
        float gatlingPitch = isGatlingMode() ? ammo : gatling;

        if (gatlingVol > 0) playSound(FWSounds.GATLING_PEA_SHOT.get(), isGatlingMode() ? 2 : 0.5F, (random.nextFloat() - random.nextFloat()) * 0.2F + gatlingPitch);
        if (gatlingVol < 1) super.playAttackSound();
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        addGatling(1);
        amount = isGatlingMode() ? amount / 2 : amount;
        return super.hurt(source, amount);
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel level, @NotNull LivingEntity entity) {
        addGatling(1);
        return super.killedEntity(level, entity);
    }
}
