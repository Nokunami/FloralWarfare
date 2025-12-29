package nokunami.floral_warfare.common.entity.living.plants.sprout;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.minecraft.world.entity.AgeableMob.getSpeedUpSecondsWhenFeeding;

public class Sprout extends AbstractPlant {
    protected static final EntityDataAccessor<Boolean> GROWTH_STAGE = SynchedEntityData.defineId(Sprout.class, EntityDataSerializers.BOOLEAN);
    public AnimationState idleAnim = new AnimationState(),
            sit = new AnimationState(),
            unSit = new AnimationState(),
            dyingAnim = new AnimationState(),
            reviveAnim = new AnimationState(),
            actionAnim1 = new AnimationState(), // Primary Action
            actionAnim2 = new AnimationState(), // Misc
            actionAnim3 = new AnimationState(), // Misc
            actionAnim4 = new AnimationState(), // Happy Animation State/Misc
            actionAnim5 = new AnimationState(), // Watering Animation State/Misc
            sleepingStartAnim = new AnimationState(),
            sleepingStopAnim = new AnimationState(),
            sleepingIdleAnim = new AnimationState();

    public Sprout(EntityType<? extends Sprout> type, Level level) {
        super(type, level);
        setAge(6000);
    }

    @Override
    public @NotNull SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setAge(6000);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(GROWTH_STAGE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("GrowthStage", getGrowthStage());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setGrowthStage(tag.getBoolean("GrowthStage"));
    }

    public boolean getGrowthStage() { return entityData.get(GROWTH_STAGE); }
    public void setGrowthStage(boolean stage) { entityData.set(GROWTH_STAGE, stage); }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pPose) {
        return EntityDimensions.fixed(0.3F, 0.5F);
    }

    @Override
    public void tick() {
        super.tick();
        if (getAge() == 0) {
            if (!level().isClientSide) {
                convertGrowth();
            }
            playSound(FWSounds.GROWTH.get());
        } else if (getAge() < 3000) {
            if (!getGrowthStage()) playSound(FWSounds.GROWTH.get());
            setGrowthStage(true);
        }
        if (level().isClientSide) animationTick();
    }

    public void convertGrowth() {
        convertPlant(getRandomPlant().get(Mth.clamp(random.nextIntBetweenInclusive(0, getRandomPlant().size() - 1), 0 , getRandomPlant().size() - 1)), true);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
            FWEntityTypes.SUNFLOWER.get(),
            FWEntityTypes.PEASHOOTER.get(),
            FWEntityTypes.CHERRY_BOMB.get(),
            FWEntityTypes.WALL_NUT.get(),
            FWEntityTypes.POTATO_MINE.get(),
            FWEntityTypes.SNOWPEA.get(),
            FWEntityTypes.CHOMPER.get(),
            FWEntityTypes.REPEATER.get()
        );
    }

    public void animationTick() {
        idleAnim.animateWhen(true, tickCount);
        actionAnim1.animateWhen(!getGrowthStage(), tickCount);
        actionAnim2.animateWhen(getGrowthStage(), tickCount);
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.getItemInHand(hand).is(FWItems.SUN.get())) {
            sproutAgeUp(getSpeedUpSecondsWhenFeeding(getAge()));
            if (!player.getAbilities().instabuild)
                player.getItemInHand(hand).shrink(1);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    public void sproutAgeUp(int pAmount) {
        int i = getAge();
        i -= pAmount * 20;
        if (i < 0) {
            i = 0;
        }
        setAge(i);
    }
}
