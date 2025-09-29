package nokunami.floral_warfare.common.entity.living.plants.spear;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.api.IStinger;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class Cattail extends AbstractPlant implements IUpgradePlant, IRangedAttacker, IStinger {
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(Cattail.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> STINGER_AMOUNT = SynchedEntityData.defineId(Cattail.class, EntityDataSerializers.INT);

    public Cattail(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cattail);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.removeAllGoals(g -> g instanceof PlantDefendAttackGoal);
//        this.goalSelector.addGoal(0, new StingerShootingAttackGoal<>(this));
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, 15, 24));
        this.goalSelector.addGoal(1, new PlantDefendAttackGoal(this, false, 24));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 27)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SHOOTING_INTERVAL, 3);
        this.entityData.define(STINGER_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ShootingInterval", this.getShootingInterval());
        tag.putInt("StingerAmount", this.getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ShootingInterval"))
            this.setShootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("StingerAmount", 99))
            this.setShotAmount(tag.getInt("StingerAmount"));
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.LILY_PAD.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        if (this.getRandom().nextIntBetweenInclusive(0, 100) == 50) return FWEntityTypes.PUMP_CATTAIL.get();
        return FWEntityTypes.CATTAIL.get();
    }

    @Override
    public boolean getStringerType() {
        return true;
    }

    @Override
    public int getAnimationDelay() {
        return 0;
    }

    @Override
    public int getShootingInterval() {
        return this.entityData.get(SHOOTING_INTERVAL);
    }

    public void setShootingInterval(int interval) {
        this.entityData.set(SHOOTING_INTERVAL, interval);
    }

    @Override
    public int getShotAmount() {
        return this.entityData.get(STINGER_AMOUNT);
    }

    @Override
    public void setShotAmount(int amount) {
        this.entityData.set(STINGER_AMOUNT, amount);
    }

    @Override
    public int getDefaultShotAmount() {
        return 2;
    }

    @Override
    public void performRangedAttack() {
        StingerProjectile stinger = new StingerProjectile(FWEntityTypes.STINGER.get(), this, this.level());
        stinger.setKnockback(0);
        stinger.setPierceLevel((byte) 0);
        stinger.shootStinger(this, this.getStringerType(), 0.5F, this.getAttributeValue(Attributes.ATTACK_DAMAGE));
        this.level().addFreshEntity(stinger);
        this.playSound(FWSounds.THROW.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}
