package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantAttributeValues;
import org.jetbrains.annotations.NotNull;

public class DarkFlower extends AbstractSunProducer implements IRangedAttacker {
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(DarkFlower.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> CHAMBER_AMOUNT = SynchedEntityData.defineId(DarkFlower.class, EntityDataSerializers.INT);
    public int defaultChamberAmount = 1;

    public DarkFlower(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.darkFlower);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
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
        tag.putInt("ShootingInterval", getActInterval());
        tag.putInt("ChamberAmount", getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setShootingInterval(tag.getInt("ShootingInterval"));
        setShotAmount(tag.getInt("ChamberAmount"));
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 16, 24);
    }

    @Override public int getShotAmount() { return this.entityData.get(CHAMBER_AMOUNT); }
    @Override public void setShotAmount(int amount) { this.entityData.set(CHAMBER_AMOUNT, amount); }

    @Override public int getDefaultShotAmount() { return defaultChamberAmount; }
    public void setDefaultShotAmount(int defaultAmount) { defaultChamberAmount = defaultAmount; }

    @Override
    public void prepareAttack() {
        sendAnimEvent(1, false);
    }

    @Override
    public void performAttack(double damage) {

    }

    @Override
    public void postAttack() { }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties()
                .actInterval(80);
    }

    public void setShootingInterval(int interval) { this.entityData.set(SHOOTING_INTERVAL, interval); }
}
