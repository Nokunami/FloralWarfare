package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.api.common.IHaveCooldown;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.common.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.api.util.ExplodeUtil;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

import static nokunami.floral_warfare.api.util.MobUtil.canInteractWithPlant;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;

public abstract class AbstractExplodingPlant extends BasePlant implements IExplodingPlant, IHaveCooldown {
    private static final EntityDataAccessor<Boolean> IS_PRIMED = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> FUSE_TIME = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN_DEFAULT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> MANUAL_ACT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> BOING = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    public boolean hasExploded = false;
    protected ExplodeUtil util;

    public boolean inverse;
    public float explodeCooldown;
    public float explodeCooldownO;
    public float swellO;
    public float swell;
    public int maxSwell = 30;

    public AbstractExplodingPlant(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        util = new ExplodeUtil(this);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        explodeGoals();
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setPriority(TargetPriority.CLOSEST_ANY)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    protected void explodeGoals() { }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(IS_PRIMED, false);
        entityData.define(FUSE_TIME, 0);
        entityData.define(EXPLOSION_COOLDOWN, 0);
        entityData.define(EXPLOSION_COOLDOWN_DEFAULT, 200);
        entityData.define(MANUAL_ACT, false);
        entityData.define(BOING, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Primed", isPrimed());
        tag.putInt("FuseTime", getFuseTime());
        tag.putInt("Cooldown", getCooldown());
        tag.putInt("DefaultCooldown", getDefaultCooldown());
        tag.putBoolean("Boing", getBoing());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPrimed(tag.getBoolean("Primed"));
        setFuseTime(tag.getInt("FuseTime"));
        setCooldown(tag.getInt("Cooldown"));
        setDefaultCooldown(tag.getInt("DefaultCooldown"));
        setBoing(tag.getBoolean("Boing"));
    }

    @Override public float getCooldownFrame() { return explodeCooldown; }
    @Override public float getCooldownFrameO() { return explodeCooldownO; }

    @Override public int getCooldown() { return entityData.get(EXPLOSION_COOLDOWN); }
    @Override public void setCooldown(int time) { entityData.set(EXPLOSION_COOLDOWN, time); }

    @Override public int getDefaultCooldown() { return entityData.get(EXPLOSION_COOLDOWN_DEFAULT); }
    @Override public void setDefaultCooldown(int time) { entityData.set(EXPLOSION_COOLDOWN_DEFAULT, time); }

    @Override public boolean isPrimed() { return this.entityData.get(IS_PRIMED); }
    @Override public void setPrimed(boolean primed) { this.entityData.set(IS_PRIMED, primed); }

    @Override public int getFuseTime() { return entityData.get(FUSE_TIME); }
    @Override public void setFuseTime(int fuse) { entityData.set(FUSE_TIME, fuse); }

    @Override public boolean isManuallyActivated() { return entityData.get(MANUAL_ACT); }
    @Override public void setManuallyActivated(boolean activated) { entityData.set(MANUAL_ACT, activated); }

    public void setBoing(boolean b) { entityData.set(BOING, b); }
    public boolean getBoing() { return entityData.get(BOING); }

    @Override
    public void tick() {
        if (getCooldown() > 0) setCooldown(getCooldown() - 1);

        if (level().isClientSide()) {
            cooldownTick();
            swellTick();
        }
        super.tick();
    }

    protected void swellTick() {
        float i = getActionState().is(ActionState.NONE) ? -1 : 1;
        if (getCooldown() > 0) i = -2;
        if (getBoing()) i = 1;
        i *= (float) getActionSpeed();

        swellO = swell;
        swell += i;

        if (swell < 0) swell = 0;
    }

    public float getSwelling(float partialTicks) {
        return Mth.lerp(partialTicks, swellO, swell) / (float) (maxSwell - 2);
    }

    /**
     * only ticks on the client side.
     */
    protected void cooldownTick() {
        if (getCooldown() > 0 || explodeCooldownO > 0) explodeCooldownO = explodeCooldown;
        if (getCooldown() > 0) {
            float e = ((float) getCooldown() / getDefaultCooldown());
            if (explodeCooldown >= Mth.clamp(0.5F + e, 0.1F, 1F)) inverse = true;
            if (explodeCooldown == 0) inverse = false;
            if (inverse) {
                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown - Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
            } else {
                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown + Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
            }
        } else {
            if (explodeCooldown == 0) inverse = false;
            explodeCooldown = 0;
        }
    }

    @Override
    public boolean secondaryInteract(Player player, ItemStack stack) {
        return canInteractWithPlant(this, player) && player.isSecondaryUseActive() && (!aggroTriggers(stack) || stack.is(Items.SLIME_BALL));
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        if (stack.is(Items.SLIME_BALL)) {
            setBoing(!getBoing());
            playSound(SoundEvents.SLIME_SQUISH);
            return InteractionResult.SUCCESS;
        }
        if (getCooldown() <= 0) {
            setManuallyActivated(!isManuallyActivated());
            if (isManuallyActivated()) {
                playSound(SoundEvents.FLINTANDSTEEL_USE);
            } else {
                playSound(SoundEvents.FIRE_EXTINGUISH);
            }
        } else {
            player.displayClientMessage(Component.translatable(InteractionIds.bombardMintCooldown.id(), getName()), true);
            playSound(FWSounds.BUZZER.get());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (isPrimed()) explode(getExplodeAttackDamage());
        super.die(source);
    }

    @Override public void fuseSound() { playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, (float) getActionSpeed()); }

    @Override public double getExplodeAttackDamage() { return 180; }

    @Override public void explode(double damage) {
        if (!isTamed()) AbstractPotBlock.setOccupied(this, level(), false);
        setPlantAlive(isTamed());
        setManuallyActivated(false);
        setPrimed(false);
        setCooldown(getDefaultCooldown());
//        spawnLingeringCloud();
    }

    @Override
    public void spawnLingeringCloud() {
        Collection<MobEffectInstance> collection = getActiveEffects();
        if (!collection.isEmpty()) {
            AreaEffectCloud areaeffectcloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
            areaeffectcloud.setRadius(2.5F);
            areaeffectcloud.setRadiusOnUse(-0.5F);
            areaeffectcloud.setWaitTime(10);
            areaeffectcloud.setDuration(areaeffectcloud.getDuration() / 2);
            areaeffectcloud.setRadiusPerTick(-areaeffectcloud.getRadius() / (float)areaeffectcloud.getDuration());

            for(MobEffectInstance mobeffectinstance : collection) {
                areaeffectcloud.addEffect(new MobEffectInstance(mobeffectinstance));
            }

            level().addFreshEntity(areaeffectcloud);
        }
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
                .action(40, 20, 20)
                .actionPredicate(DefaultActionPredicates.attackingPlant
                        .or((mob, goal) -> isManuallyActivated() || goal.defaultCanUse()))
                .shouldDecrementTick((mob, goal) -> goal.defaultTickAction() || isManuallyActivated())
                ;
    }

    @Override public void performAction(double damage) { explode(getExplodeAttackDamage()); }
}