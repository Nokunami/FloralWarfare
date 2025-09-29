package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.projectile.straight.PuffSporeProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractShootingShroom extends AbstractShroom implements IRangedAttacker {
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(AbstractShootingShroom.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> SPORE_AMOUNT = SynchedEntityData.defineId(AbstractShootingShroom.class, EntityDataSerializers.INT);
    public int defaultSporeAmount = 1;
    public int sporeType = 0;

    public AbstractShootingShroom(EntityType<? extends AbstractShroom> type, Level level) {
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
    public int getMaxHeadYRot() {
        return super.getMaxHeadYRot();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SHOOTING_INTERVAL, 5);
        this.entityData.define(SPORE_AMOUNT, 1);
    }

    @Override
    public int getDefaultShotAmount() {
        return this.defaultSporeAmount;
    }

    @Override
    public void performRangedAttack() {
        PuffSporeProjectile pea = new PuffSporeProjectile(FWEntityTypes.SPORE.get(), this, this.level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootSpore(this, 1F, 0, this.getAttributeValue(Attributes.ATTACK_DAMAGE), -0.25);
        this.level().addFreshEntity(pea);
        this.playSound(FWSounds.PUFF_SHOOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    public int getSporeType() {
        return sporeType;
    }

    public void setSporeType(int sporeType) {
        this.sporeType = sporeType;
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
        return this.entityData.get(SPORE_AMOUNT);
    }

    @Override
    public void setShotAmount(int amount) {
        this.entityData.set(SPORE_AMOUNT, amount);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ShootingInterval", this.getShootingInterval());
        tag.putInt("SporeAmount", this.getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ShootingInterval"))
            this.setShootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("SporeAmount"/*, 99*/))
            this.setShotAmount(tag.getInt("SporeAmount"));
    }
}
