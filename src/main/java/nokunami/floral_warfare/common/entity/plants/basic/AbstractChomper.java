package nokunami.floral_warfare.common.entity.plants.basic;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.CombatMovementGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.ChewingGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.EnforcemintPlant;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;

public abstract class AbstractChomper extends EnforcemintPlant implements IChomper {
    protected static final EntityDataAccessor<Float> CHEWING_TIME = SynchedEntityData.defineId(AbstractChomper.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> DEFAULT_CHEWING_TIME = SynchedEntityData.defineId(AbstractChomper.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Integer> CHOMP_STATE = SynchedEntityData.defineId(AbstractChomper.class, EntityDataSerializers.INT);

    public AbstractChomper(EntityType<? extends AbstractChomper> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        chomperGoals();
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, new HurtByTargetGoal(this).setAlertOthers());
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setPriority(TargetPriority.CLOSEST_ANY)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    protected void chomperGoals() {
        goalSelector.addGoal(1, new ChewingGoal<>(this));
    }

    @Override
    public void movementGoals() {
        super.movementGoals();
        goalSelector.addGoal(1, new CombatMovementGoal(this, defaultPlant()
                .goalProperties(mob -> getChewingTime() <= 0)
                .setStrafe(0)));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CHEWING_TIME, 0F);
        entityData.define(DEFAULT_CHEWING_TIME, 200F);
        entityData.define(CHOMP_STATE, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("ChewingTime", getChewingTime());
        tag.putFloat("DefaultChewingTime", getChewingTime());
        tag.putInt("ChompState", getChompState());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setChewingTime(tag.getFloat("ChewingTime"));
        setChewingTime(tag.getFloat("DefaultChewingTime"));
        setChompState(tag.getInt("ChompState"));
    }

    public float getChewingTime() { return entityData.get(CHEWING_TIME); }
    public void setChewingTime(float chewingTime) { entityData.set(CHEWING_TIME, chewingTime); }

    public float getDefaultChewingTime() { return entityData.get(DEFAULT_CHEWING_TIME); }
    public void setDefaultChewingTime(float chewingTime) { entityData.set(DEFAULT_CHEWING_TIME, chewingTime); }

    @Override public int getChompState() { return entityData.get(CHOMP_STATE); }
    @Override public void setChompState(int state) { entityData.set(CHOMP_STATE, state); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
//                .predicate(plant -> getTarget() != null && getTarget().isAlive() && canPerformActions() && getChompState() < 2)
//                .goalStop(entity -> {
//                    if (getChewingTime() > 0) setChompState(2);
//                    else setChompState(0);
//                })
                .actionPredicate(DefaultActionPredicates.chomper)
                ;
    }

    @Override public void resetAction() {
        if (getChewingTime() > 0) setChompState(2);
        else setChompState(0);
//        setActTick(getDefaultDelay());
    }

    @Override public void startAction() {
//        setActTick(getDefaultDelay());
    }

    @Override public void stopAction() {
        if (getChewingTime() > 0) setChompState(3);
        else setChompState(0);
    }

    @Override
    public void preAction() {
        setChompState(1);
        super.preAction();
    }

    @Override
    public void performAction(double damage) {
        if (getChewingTime() > 0) setChompState(2);
    }
}