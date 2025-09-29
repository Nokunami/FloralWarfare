package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IPeashooter;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractPeashooter extends AbstractPlant implements IRangedAttacker, IPeashooter {
    public static final EntityDataAccessor<Integer> PEA_SHOOTING_INTERVAL = SynchedEntityData.defineId(AbstractPeashooter.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> PEA_AMOUNT = SynchedEntityData.defineId(AbstractPeashooter.class, EntityDataSerializers.INT);
    public int defaultPeaAmount = 1;
    public int peaType = 0;

    public AbstractPeashooter(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
    }

    @Override
    public int getMaxHeadXRot() {
        return 20;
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
        tag.putInt("ShootingInterval", this.getShootingInterval());
        tag.putInt("PeaAmount", this.getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ShootingInterval"))
            this.setPeashootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("PeaAmount", 99))
            this.setShotAmount(tag.getInt("PeaAmount"));
    }

    @Override
    public int getDefaultShotAmount() {
        return this.defaultPeaAmount;
    }

    @Override
    public void performRangedAttack() {
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), this, this.level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, this.getPeaType(), 1F, this.getAttributeValue(Attributes.ATTACK_DAMAGE));
        this.level().addFreshEntity(pea);
        SoundEvent shoot = FWSounds.THROW.get();
        if (this.getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
        if (this.getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
        this.playSound(shoot, 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    public void setDefaultPeaAmount(int peaAmount) {
        this.defaultPeaAmount = peaAmount;
    }

    @Override
    public int getAnimationDelay() {
        return 0;
    }

    @Override
    public int getShootingInterval() {
        return this.entityData.get(PEA_SHOOTING_INTERVAL);
    }

    public void setPeashootingInterval(int interval) {
        this.entityData.set(PEA_SHOOTING_INTERVAL, interval);
    }

    @Override
    public int getPeaType() {
        return this.peaType;
    }

    public void setPeaType(int peaType) {
        this.peaType = peaType;
    }

    @Override
    public int getShotAmount() {
        return this.entityData.get(PEA_AMOUNT);
    }

    @Override
    public void setShotAmount(int amount) {
        this.entityData.set(PEA_AMOUNT, amount);
    }

    @Override
    public void setTame(boolean tamed) {
        super.setTame(tamed);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(3);
    }
}
