package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.abstracts.ActionPerformingPlant;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractRangedPlant extends ActionPerformingPlant implements IRangedAttacker {
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(AbstractRangedPlant.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> CHAMBER_AMOUNT = SynchedEntityData.defineId(AbstractRangedPlant.class, EntityDataSerializers.INT);
    public int defaultChamberAmount = 1;

    public AbstractRangedPlant(EntityType<? extends AbstractRangedPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        attackingGoals();
    }

    public void attackingGoals() { }

    @Override public void personalityGoals() { }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SHOOTING_INTERVAL, 5);
        this.entityData.define(CHAMBER_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putInt("ShootingInterval", this.getActInterval());
        tag.putInt("ChamberAmount", this.getAmmoAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        if (tag.contains("ShootingInterval"))
//            this.setShootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("ChamberAmount"))
            this.setAmmoAmount(tag.getInt("ChamberAmount"));
    }

    @Override public int getAmmoAmount() { return this.entityData.get(CHAMBER_AMOUNT); }
    @Override public void setAmmoAmount(int amount) { this.entityData.set(CHAMBER_AMOUNT, amount); }

    @Override public int getDefaultAmmoAmount() { return defaultChamberAmount; }
    @Override public void setDefaultAmmoAmount(int amount) { defaultChamberAmount = amount; }

    public void setShootingInterval(int interval) { this.entityData.set(SHOOTING_INTERVAL, interval); }

    @Override public void preAction() {
        super.preAction();
        setAct(actConfig().actionState());
    }

    @Override public void performAction(double damage) { }

    @Override public void postActionTick() { }

    @Override
    public void invalidateAction() {
        setAct(false);
        setAmmoAmount(getDefaultAmmoAmount());
//        setActTick((float) Math.max((getMinActionDelay() + (randomDelay() ? getRandom().nextInt(5) : 0)) / getActionSpeed(), 1));
        setActTick(getDefaultDelay());
    }

    @Override public ActionConfig actConfig() { return new ActionConfig(this); }

//    @Override public int getActInterval() { return IRangedAttacker.super.getActInterval(); }

    @Override
    public boolean canUseActionGoal(Entity target) {
        return !isSleeping() && target != null && target.isAlive() && isPlantAlive() && level().getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    public void startAction() {
        super.startAction();
        if (!resetAmmo()) setAmmoAmount(getDefaultAmmoAmount());
        setAggressive(true);
    }

    @Override
    public void stopAction() {
        setAct(false);
        setActTick(getDefaultDelay());
        setAggressive(false);
    }
}
