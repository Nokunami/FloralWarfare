package nokunami.floral_warfare.common.entity.plants.special;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.BombkinProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultAttackPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class ScatterTail extends AbstractRangedPlant implements IUpgradePlant {
    protected static final EntityDataAccessor<Boolean> MODE = SynchedEntityData.defineId(ScatterTail.class, EntityDataSerializers.BOOLEAN);
    private int animationDelay = 0;

    public ScatterTail(EntityType<? extends ScatterTail> type, Level level) { super(type, level); }

    @Override public void targetingGoals() {
        targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlant(this)
                .setVerticalRange(24))
        );
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 48)
                .add(ForgeMod.SWIM_SPEED.get(), 2)
                ;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(MODE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("AttackMode", getMode());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMode(tag.getBoolean("AttackMode"));
    }

    public boolean getMode() { return entityData.get(MODE); }
    public void setMode(boolean mode) { entityData.set(MODE, mode); }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(60, 15, 20)
                ;
    }

    @Override
    public void performAction(double damage) {
        BombkinProjectile bomb = BombkinProjectile.instance(this, level());
        bomb.shootPumpkin(this, 0.5F, 1, damage);
        level().addFreshEntity(bomb);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1);
    }

//    @Override
//    public void tick() {
//        super.tick();
//        if (animationDelay > 0) {
//            --animationDelay;
//            shouldPerformActions(false);
//        }
//        if (animationDelay == 1) shouldPerformActions(true);
//    }

//    @Override
//    public boolean canPerformActions() {
//        return animationDelay <= 0 && super.canPerformActions();
//    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().scatterTail)
                .eyeHeight(0.35)
                ;
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.CATTAIL.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.SCATTER_TAIL.get(); }

//    @Override
//    public boolean secondaryInteract(Player player, ItemStack stack) {
//        return !isSleeping() && stack.isEmpty() && animationDelay <= 0 && player.isSecondaryUseActive();
//    }

//    @Override
//    public InteractionResult secondaryResult(Player player, ItemStack stack) {
//        setMode(!getMode());
//        broadcastAnimEvent(3);
//        animationDelay = 20;
//        return InteractionResult.SUCCESS;
//    }
}