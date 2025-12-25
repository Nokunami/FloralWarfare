package nokunami.floral_warfare.common.entity.living.zombies;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.gardenOps.GardenOpsEvent;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public abstract class AbstractBrainMuncher extends PatrollingMonster {
    protected static final EntityDataAccessor<Boolean> IS_CELEBRATING = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> LIMB = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> HEAD = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    private boolean decayHealth = false;
    public GardenOpsEvent raid;
    private int wave;
    private boolean canJoinRaid;
    private int ticksOutsideRaid;

    public AbstractBrainMuncher(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 27)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.ATTACK_SPEED, 2)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsDecaying", decayHealth);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        decayHealth = tag.getBoolean("IsDecaying");
    }

    @Override
    public void tick() {
        super.tick();
        if (isDecaying() && tickCount % 10 == 0) {
            DamageSource source = getLastDamageSource() != null ? getLastDamageSource() : this.damageSources().generic();
            hurt(source, 1);
        }
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return !isDecaying() && super.canAttack(target);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        entity.invulnerableTime = 0;
        return super.doHurtTarget(entity);
    }

    public boolean isDecaying() {
        return decayHealth;
    }

    public void shouldDecay(boolean decayHealth) {
        this.decayHealth = decayHealth;
    }

    public abstract void applyRaidBuffs(int pWave, boolean pUnusedFalse);

    public boolean canJoinRaid() {
        return this.canJoinRaid;
    }

    public void setCanJoinRaid(boolean pCanJoinRaid) {
        this.canJoinRaid = pCanJoinRaid;
    }

    public boolean canJoinPatrol() {
        return !this.hasActiveRaid();
    }

    public void setCurrentRaid(@Nullable GardenOpsEvent pRaid) {
        this.raid = pRaid;
    }

    @Nullable
    public GardenOpsEvent getCurrentRaid() {
        return this.raid;
    }

    public boolean hasActiveRaid() {
        return this.getCurrentRaid() != null && this.getCurrentRaid().isActive();
    }

    public void setWave(int pWave) {
        this.wave = pWave;
    }

    public int getWave() {
        return this.wave;
    }

    public boolean isCelebrating() {
        return this.entityData.get(IS_CELEBRATING);
    }

    public void setCelebrating(boolean pCelebrating) {
        this.entityData.set(IS_CELEBRATING, pCelebrating);
    }

    public boolean removeWhenFarAway(double pDistanceToClosestPlayer) {
        return this.getCurrentRaid() == null ? super.removeWhenFarAway(pDistanceToClosestPlayer) : false;
    }

    public boolean requiresCustomPersistence() {
        return super.requiresCustomPersistence() || this.getCurrentRaid() != null;
    }

    public int getTicksOutsideRaid() {
        return this.ticksOutsideRaid;
    }

    public void setTicksOutsideRaid(int pTicksOutsideRaid) {
        this.ticksOutsideRaid = pTicksOutsideRaid;
    }

//        @Override
//    public boolean hurt(@NotNull DamageSource source, float amount) {
//        ItemStack headArmor = this.getItemBySlot(EquipmentSlot.HEAD);
//        if (!headArmor.isEmpty()) {
//            if (amount < headArmor.getDamageValue())
//                headArmor.hurt((int) amount, this.getRandom(), null);
//            return false;
//        }
//        if (!headArmor.isEmpty())
//        return super.hurt(source, amount);
//    }

    @Override
    protected float getDamageAfterArmorAbsorb(@NotNull DamageSource source, float amount) {
        ItemStack headArmor = this.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chestArmor = this.getItemBySlot(EquipmentSlot.CHEST);
        if (!source.is(DamageTypeTags.BYPASSES_ARMOR)) {
            if (!headArmor.isEmpty()) {
                int damage = headArmor.getMaxDamage() - headArmor.getDamageValue();
                headArmor.hurtAndBreak((int) amount, this, i -> i.broadcastBreakEvent(EquipmentSlot.HEAD));
                amount -= damage;
            } else if (!chestArmor.isEmpty()) {
                int damage = chestArmor.getMaxDamage() - chestArmor.getDamageValue();
                chestArmor.hurtAndBreak((int) amount, this, i -> i.broadcastBreakEvent(EquipmentSlot.CHEST));
                amount -= damage;
            }
        }

        return amount;
    }
}
