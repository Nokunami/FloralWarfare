package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.entity.plants.PlantRandomLookAroundGoal;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class AbstractPeaHead extends PlantPartEntity implements IRangedAttacker {
    public static final EntityDataAccessor<Integer> PEA_SHOOTING_INTERVAL = SynchedEntityData.defineId(AbstractPeaHead.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> PEA_AMOUNT = SynchedEntityData.defineId(AbstractPeaHead.class, EntityDataSerializers.INT);
    public int defaultPeaAmount = 1;
    public int peaType = 0;

    public AbstractPeaHead(EntityType<? extends BasePlant> type, AbstractPeashooter parent) {
        super(type, parent);
        this.setParent(parent);
    }

    public AbstractPeaHead(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new PlantLookAtPlayerGoal(this, 5));
        this.goalSelector.addGoal(2, new PlantRandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new PlantNearestTargetGoal(this, true));
        this.goalSelector.addGoal(0, new PlantAttackGoal<>(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PEA_SHOOTING_INTERVAL, 5);
        this.entityData.define(PEA_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putInt("ShootingInterval", this.getActInterval());
        tag.putInt("PeaAmount", this.getAmmoAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        if (tag.contains("ShootingInterval"))
//            this.setPeashootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("PeaAmount"))
            this.setAmmoAmount(tag.getInt("PeaAmount"));
    }

    @Override public int getDefaultAmmoAmount() { return defaultPeaAmount; }
    @Override public void setDefaultAmmoAmount(int amount) { defaultPeaAmount = amount; }

    @Override public void preAction() { }

    @Override
    public void performAction(double damage) {
        LivingEntity shooter = getParent() != null ? (LivingEntity) getParent() : this;
        PeaProjectile pea = PeaProjectile.instance(shooter, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), 1, damage);
        level().addFreshEntity(pea);
    }

    @Override
    public void postActionTick() {

    }

    @Override
    public void invalidateAction() {

    }

    public void setDefaultPeaAmount(int peaAmount) {
        this.defaultPeaAmount = peaAmount;
    }

    @Override
    public ActionConfig actConfig() {
//        return new ActionProperties(new ActionProperties.builder());
        return new ActionConfig(this);
    }

//    @Override
//    public int getActInterval() {
//        return this.entityData.get(PEA_SHOOTING_INTERVAL);
//    }

    @Override
    public boolean canUseActionGoal(Entity target) {
        return false;
    }

    public void setPeashootingInterval(int interval) {
        this.entityData.set(PEA_SHOOTING_INTERVAL, interval);
    }

    public int getPeaType() { return peaType; }
    public void setPeaType(int peaType) { this.peaType = peaType; }

    @Override
    public int getAmmoAmount() {
        return this.entityData.get(PEA_AMOUNT);
    }

    @Override
    public void setAmmoAmount(int amount) {
        this.entityData.set(PEA_AMOUNT, amount);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(FWItems.PlantSeedPackets.SPLIT_PEA_SEED_PACKET.get());
    }

    public boolean hurt(@NotNull DamageSource source, float amount) {
        return this.getParent() != null ? !this.isInvulnerableTo(source) && this.getParent().hurt(source, amount) : super.hurt(source, amount);
    }

    @Override
    public boolean isTamable() {
        return false;
    }

    @Override
    public void playAttackSound() {
        SoundEvent shoot = FWSounds.THROW.get();
        if (getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
        if (getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
        playSound(shoot, 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}