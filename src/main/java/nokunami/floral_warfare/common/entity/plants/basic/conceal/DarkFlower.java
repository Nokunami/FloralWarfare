package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;

public class DarkFlower extends AbstractSunProducer implements IRangedAttacker {
//    public static final EntityDataAccessor<Integer> CHAMBER_AMOUNT = SynchedEntityData.defineId(DarkFlower.class, EntityDataSerializers.INT);
    public int defaultChamberAmount = 1;
//    private PlantNearestTargetGoal goal;

    public DarkFlower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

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
    protected void sunGoals() {
//        super.sunGoals();
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(getFollowRange())));
    }

    @Override
    public void targetingGoals() {
        if (isTamed()) {
            targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this));
        } else {
            targetSelector.addGoal(4, new HurtByTargetGoal(this, Raider.class) {
                @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
            });
            targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
                    .setSelectorPredicate(e -> isAngryAt(e) || e instanceof Player || e instanceof AbstractVillager || e instanceof IronGolem)
                    )
            );
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
//        entityData.define(CHAMBER_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putInt("ChamberAmount", getAmmoAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        setAmmoAmount(tag.getInt("ChamberAmount"));
    }

    @Override public void tamedAttributes(boolean tamed) { MobUtil.tamedHealthStat(this, 24); }

    @Override
    protected void reassessTameGoals() {
        super.reassessTameGoals();
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.darkFlower, PacketCooldown.darkFlower);
    }

//    @Override public int getAmmoAmount() { return this.entityData.get(CHAMBER_AMOUNT); }
//    @Override public void setAmmoAmount(int amount) { this.entityData.set(CHAMBER_AMOUNT, amount); }

//    @Override public int getDefaultAmmoAmount() { return defaultChamberAmount; }
//    @Override public void setDefaultAmmoAmount(int defaultAmount) { defaultChamberAmount = defaultAmount; }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
                .action(80, 10, 20)
                .actionPredicate(plant -> (canPerformActions() || getTarget() != null) && !isPlantBaby())
                ;
    }
}
