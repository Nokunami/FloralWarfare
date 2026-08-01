package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractLobbingPlant;
import nokunami.floral_warfare.common.entity.projectile.lobbed.KernelProjectile;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class KernelPult extends AbstractLobbingPlant {
    private static final EntityDataAccessor<Integer> BUTTER_AMOUNT = SynchedEntityData.defineId(KernelPult.class, EntityDataSerializers.INT);

    public KernelPult(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(BUTTER_AMOUNT, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ButterAmount", getButterAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setButterAmount(tag.getInt("ButterAmount"));
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.kernelPult, PacketCooldown.kernelPult)
                .setWithConfig(plantPropertiesConfig().kernelPult)
                ;
    }

    public int getButterAmount() { return this.entityData.get(BUTTER_AMOUNT); }
    public void setButterAmount(int type) { this.entityData.set(BUTTER_AMOUNT, type); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(40, 7, 30)
//                .animDelay(7)
                ;
    }

    @Override
    public void preAction() {
        super.preAction();
        boolean butterChance = random.nextIntBetweenInclusive(1, 5) == 5;
        if (butterChance) setButterAmount(1);
        else setButterAmount(0);
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
//        KernelProjectile kernel = new KernelProjectile(FWEntityTypes.KERNEL_PROJECTILE.get(), this, level());
        KernelProjectile kernel = KernelProjectile.instance(this, level());
        double distance = getTarget() != null ? distanceTo(getTarget()) : 10;

        kernel.setWeight(0.05);
        kernel.setButterAmount(getButterAmount());
        kernel.shouldDespawnWhenDistant(true, getFollowRange() * 2);
        kernel.lobProjectile(this, 1, getButterAmount(), damage, distance);
        level().addFreshEntity(kernel);
        setButterAmount(0);
    }
}
