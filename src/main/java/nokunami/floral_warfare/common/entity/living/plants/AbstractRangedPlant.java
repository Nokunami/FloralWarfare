package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ActionProperties;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractRangedPlant extends BasePlant implements IRangedAttacker {
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(AbstractRangedPlant.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> CHAMBER_AMOUNT = SynchedEntityData.defineId(AbstractRangedPlant.class, EntityDataSerializers.INT);
    public int defaultChamberAmount = 1;

    public AbstractRangedPlant(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        attackingGoals();
    }

    public void attackingGoals() {
    }

    @Override
    public void personalityGoals() {
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SHOOTING_INTERVAL, 5);
        this.entityData.define(CHAMBER_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ShootingInterval", this.getActInterval());
        tag.putInt("ChamberAmount", this.getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ShootingInterval"))
            this.setShootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("ChamberAmount"))
            this.setShotAmount(tag.getInt("ChamberAmount"));
    }

    @Override
    public int getDefaultShotAmount() { return defaultChamberAmount; }
    public void setDefaultShotAmount(int defaultAmount) { defaultChamberAmount = defaultAmount; }

    @Override
    public void performRangedAttack(double damage) {}

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties();
    }

    @Override
    public int getActInterval() { return IRangedAttacker.super.getActInterval(); }
    public void setShootingInterval(int interval) { this.entityData.set(SHOOTING_INTERVAL, interval); }

    @Override
    public int getShotAmount() { return this.entityData.get(CHAMBER_AMOUNT); }
    @Override
    public void setShotAmount(int amount) { this.entityData.set(CHAMBER_AMOUNT, amount); }
}
