package nokunami.floral_warfare.common.entity.plants.basic.enforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ChompActionGoal;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractChomper;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.*;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Chomper extends AbstractChomper {
    private static final EntityDataAccessor<Boolean> ATTACK_MODE = SynchedEntityData.defineId(Chomper.class, EntityDataSerializers.BOOLEAN);

    public AnimationState jawIdleAnim = new AnimationState(), chewingAnim = new AnimationState(), swallowAnim = new AnimationState();

    public Chomper(EntityType<? extends AbstractChomper> type, Level level) { super(type, level); }

    @Override
    protected void chomperGoals() {
        super.chomperGoals();
        goalSelector.addGoal(0, new ChompActionGoal<>(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 20)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(ATTACK_MODE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ChomperAttackMode", isAttackMode());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setAttackMode(tag.getBoolean("ChomperAttackMode"));
    }

    public void setAttackMode(boolean b) { entityData.set(ATTACK_MODE, b); }
    public boolean isAttackMode() { return entityData.get(ATTACK_MODE); }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 25);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().chomper)
                .babyBb(EntityDimensions.scalable(0.8F, 0.95F))
                .deathTicks(40)
                .eyeHeight(0.75)
                ;
    }

    @Override
    public void animationTick() {
        super.animationTick();
        actionAnim.animateWhen(canPerformActions() && getChompState() == 1 || getChompState() == 2, tickCount);
        jawIdleAnim.animateWhen(canPerformActions() && getChompState() == 0, tickCount);
        chewingAnim.animateWhen(canPerformActions() && getChompState() == 3, tickCount);
        swallowAnim.animateWhen(canPerformActions() && getChompState() == 4, tickCount);
    }

    @Override
    public boolean secondaryInteract(Player player, ItemStack stack) {
        return (isOwnedBy(player) || isGrownBy(player)) && player.isSecondaryUseActive();
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        setAttackMode(!isAttackMode());
        return InteractionResult.SUCCESS;
    }

    @Override public void playAttackSound() { playSound(FWSounds.CHOMPER_CHOMP.get()); }

    @Override public int getFinishedChewingTime() { return 30; }

    @Override
    public void performAction(double damage) {
        var living = getTarget();
        var chewTime = 200;
        var expdChewTime = 60;
        if (living != null) {
            if (MobUtil.isChompable(this, living, 1.6, 1.35) && !shouldBite()) {
                setEatTarget(true);
                heal(living.getMaxHealth() / 2);
                if (!(living instanceof Player)) {
                    living.die(level().damageSources().source(FWDamageTypes.PLANT_CHOMP, this));
                    living.level().broadcastEntityEvent(living, (byte) 60);
                    living.discard();
                } else {
                    living.setHealth(0);
                    living.die(level().damageSources().source(FWDamageTypes.PLANT_CHOMP, this));
                }
                setDefaultChewingTime(chewTime - (expdChewTime * ((float) getExp() / getMaxLevel())));
                setChewingTime(getDefaultChewingTime());
            } else {
                MobUtil.customHurt(living, FWDamageTypes.PLANT_NORMAL, this, damage * (isAttackMode() ? 0.75 : 1));
            }
            gainExp(ateTarget() ? random.nextIntBetweenInclusive(1, 4) : random.nextIntBetweenInclusive(0, 2));
        }
        super.performAction(damage);
    }

    protected boolean shouldBite() { return isAttackMode() && !percentHP(this, 0.5F); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
//                .action(25, 10, 15)
                .action(mob -> {
                    int i1 = isAttackMode() ? 10 : 15;
                    return new ActionInterval(30, 10, i1);
                })
                ;
    }
}