package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.SunProducerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.api.common.SunSpawner.produceSun;
import static nokunami.floral_warfare.api.util.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.api.util.MobUtil.positionWithEyeOffset;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultSunPlant;

public abstract class AbstractSunProducer extends BasePlant implements ISunProducer {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DOUBLE_SUN = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.BOOLEAN);
    @Nullable public LivingEntity sunTarget;

    public AbstractSunProducer(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        sunGoals();
    }

    @Override public void targetingGoals() {
//        targetSelector.addGoal(0, new NearestSunTargetGoal<>(this, defaultSunPlant(this)));
        targetSelector.addGoal(0, new newPlantNearestTargetGoal<>(this, newdefaultSunPlant(this)));
    }

    // ----- [ SUN PRODUCER LOGIC ]

//    @Override public @Nullable LivingEntity getSunTarget() { return sunTarget; }
//    @Override public void setSunTarget(@Nullable LivingEntity target) { sunTarget = target; }

    protected void sunGoals() {
        goalSelector.addGoal(5, new SunProducerGoal<>(this));
        goalSelector.addGoal(6, new AccumulateSolarBankGoal<>(this));
    }

    @Override public boolean pauseSolarGeneration() { return level().isNight() || !isPlantAlive() || !getBank().shouldAccumulate(); }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override public boolean pauseSunProduction() {
        boolean pause = getBank().capReached() && !isProducingSun() && getAllyTarget() == null;
        if (getAllyTarget() != null && getAllyTarget() instanceof ISolarPower sp) {
            return !(sp.requestForSun() || isEntityHurt(getAllyTarget()));
        } else {
            return level().isNight() && !isProducingSun() || pause || getAllyTarget() == null && getBank().capReached();
        }
    }

    @Override public ActionConfig actConfig() {
        return new ActionConfig()
                .actStatus(isProducingSun() || getAllyTarget() != null)
                .action(400, 20, 20)
                .actionPredicate(DefaultActionPredicates.sunProducingPlant)
                ;
    }

    @Override
    public void preAction() {
        if (isAct()) super.preAction();
        if (getMaxLevel() > 0) {
            boolean chanceToSpawn2 = Mth.randomBetweenInclusive(random, 0, 50 - (Mth.clamp((getExp() / getMaxLevel()), 0, 1) * 45)) == 0 && getExp() > 0;
            if (chanceToSpawn2) setDoubleSun(true);
        }
        broadcastSyncedActionsEvent();
    }

    @Override
    public void performAction(double damage) {
        gainExp(random.nextIntBetweenInclusive(0, 2));
        sun();
    }

    public void sun() { produceSun(this, isDoubleSun() ? 4 : 2); }

    @Override public void resetAction() { setDoubleSun(false); }

    // ----- [ DATA ]

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PRODUCE_SUN, true);
        entityData.define(DOUBLE_SUN, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsAbleToProduceSun", isProducingSun());
        tag.putBoolean("DoubleSun", isDoubleSun());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        shouldProduceSun(tag.getBoolean("IsAbleToProduceSun"));
        setDoubleSun(tag.getBoolean("DoubleSun"));
    }

    @Override public boolean isProducingSun() { return entityData.get(PRODUCE_SUN); }
    public void shouldProduceSun(boolean produce) { entityData.set(PRODUCE_SUN, produce); }

    public boolean isDoubleSun() { return entityData.get(DOUBLE_SUN); }
    public void setDoubleSun(boolean doubleSun) { entityData.set(DOUBLE_SUN, doubleSun); }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, tag, isTamed, isBaby);
        SolarBank.saveToPacket(this, tag, isTamed, isBaby);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        SolarBank.loadFromPacket(this, tag);
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .maxLevel(100);
    }

    // ----- [ ENTITY LOGIC ]

    @Override public void syncedActions(int id) {
        if (getSyncedActId() == 10) {
//            level().addParticle(FWParticles.ACCUMULATE_SUN.get(), getX(), getEyeY(), getZ(), 0, 0, 0);
            particleUtil(level(), FWParticles.PRODUCE_SUN.get(), positionWithEyeOffset(this)).addParticle();
            boolean producingSun = getActTick() <= getStartAnimDelay() && isAct();
            if (!producingSun) blink(true, getStartAnimDelay());
        } else super.syncedActions(id);
    }

    @Override public boolean sleepingConditions() { return getType().is(FWEntityTypeTags.SOLAR_SLEEPER) ? !getBank().hasSun() && super.sleepingConditions() : super.sleepingConditions(); }

    @Override
    public void onSleepStart() {
        super.onSleepStart();
        setActTick(getDefaultDelay());
    }

//    @Override
//    public void displayInfo(Player player, List<AlmanacText> almanacTexts) {
//        super.displayInfo(player, almanacTexts);
//        if (getSunTarget() != null)
//            almanacTexts.add(AlmanacText.component(getSunTarget().getName())
//                    .setAdminOnly(true));
//    }

    // ----- [ INTERACTION ]

    @Override public boolean secondaryInteract(Player player, ItemStack stack) { return player.isSecondaryUseActive(); }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        shouldProduceSun(!isProducingSun());
        setAllyTarget(null);
        return InteractionResult.SUCCESS;
    }

    // ----- [ CLIENT ]

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
        setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
    }

//    @Override
//    public void blinkTick() {
//        if (getActionState().is(ActionState.PRE_ACTION)) blink = true;
//        else super.blinkTick();
//    }

    //    @Override
//    public void idleTick() {
//        ageIdleTick++;
//        idleTickO = idleTick;
//        float f1 = isAct() && isProducingSun() && getActTick() > getPreAnimDelay() || walkAnimation.isMoving() || isPlantSleeping() ? 1 : -1;
//        idleTick = Mth.clamp(idleTick + (f1 * 0.1F), 0, 1);
//    }

    @Override public void playAttackSound() { playSound(FWSounds.PRODUCE_SUN.get(), isAct() ? 1 : 0.15F, (float) getActionSpeed()); }

    //    @Override public boolean playIdleAnim() { return !(brightnessLayer > 0) && super.playIdleAnim(); }
    @Override public boolean playIdleAnim() { return !(getBrightness() > 0) && super.playIdleAnim(); }
}