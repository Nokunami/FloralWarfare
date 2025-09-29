package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import nokunami.floral_warfare.api.IPeashooter;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.PlantPartEntity;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SplitPeaHead extends PlantPartEntity implements IRangedAttacker, IPeashooter {
    public static final EntityDataAccessor<Integer> PEA_SHOOTING_INTERVAL = SynchedEntityData.defineId(SplitPeaHead.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> PEA_AMOUNT = SynchedEntityData.defineId(SplitPeaHead.class, EntityDataSerializers.INT);
    public int defaultPeaAmount = 1;
    public int peaType = 0;

    public SplitPeaHead(EntityType<? extends AbstractPlant> type, SplitPea parent) {
        super(type, parent);
        this.setParent(parent);
        this.setDefaultPeaAmount(2);
        this.setPeashootingInterval(3);
    }

    public SplitPeaHead(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        this.setDefaultPeaAmount(2);
        this.setPeashootingInterval(3);
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new SplitPeaHeadBodyControl(this);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new PlantLookAtPlayerGoal(this, 5));
        this.goalSelector.addGoal(2, new PlantRandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new PlantDefendAttackGoal(this, true));
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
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
        if (tag.contains("PeaAmount"))
            this.setShotAmount(tag.getInt("PeaAmount"));
    }

    @Override
    public int getDefaultShotAmount() {
        return this.defaultPeaAmount;
    }

    @Override
    public void performRangedAttack() {
        if (this.getParent() != null && this.getParent() instanceof SplitPea splitPea) {
            PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), splitPea, this.level());
            pea.setKnockback(0);
            pea.setPierceLevel((byte) 0);
            pea.shootPea(this, this.getPeaType(), 1F, this.getAttributeValue(Attributes.ATTACK_DAMAGE));
            this.level().addFreshEntity(pea);
            SoundEvent shoot = FWSounds.THROW.get();
            if (this.getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
            if (this.getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
            this.playSound(shoot, 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
        }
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
    public void tick() {
        super.tick();
        if (this.getParent() != null && this.getParent() instanceof SplitPea pea) {
            pea.split = this;
            this.setYBodyRot(-pea.yBodyRot);
            if (this.getTarget() != null)
                pea.setYHeadRot(-this.yBodyRot);
        }
    }

    @Override
    public int getMaxHeadYRot() {
        return 25;
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (this.getParent() != null && this.getParent() instanceof SplitPea pea && pea.getTarget() != target)
            super.setTarget(target);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(FWItems.SPLIT_PEA_SEED_PACKET.get());
    }

    public boolean hurt(@NotNull DamageSource source, float amount) {
        return this.getParent() != null ? !this.isInvulnerableTo(source) && this.getParent().hurt(source, amount) : super.hurt(source, amount);
    }

    @Override
    public boolean isTamable() {
        return false;
    }

    public static class SplitPeaHeadBodyControl extends BodyRotationControl {

        public SplitPeaHeadBodyControl(Mob pMob) {
            super(pMob);
        }

        @Override
        public void clientTick() {
        }
    }
}