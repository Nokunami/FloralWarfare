package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class AbstractSprout extends AbstractPlant {
    public static final int AGE_LIMIT_0 = 3600;
    public static final int AGE_LIMIT_1 = 2400;
    public static final int AGE_LIMIT_2 = 1200;

    public AbstractSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
        setAge(AGE_LIMIT_0);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setAge(AGE_LIMIT_0);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pPose) { return EntityDimensions.fixed(0.3F, 0.5F); }

    @Override public @NotNull Vec3 getDeltaMovement() { return Vec3.ZERO; }

    @Override public void setDeltaMovement(@NotNull Vec3 vec3) { }

    @Override public PlantProperties plantProperties() { return new PlantProperties(); }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide) {
            if (getAge() == 0 && getGrowthStage() == 3) convertGrowth();
        }
    }

    @Override
    protected void growUp() {
        if (getAge() == AGE_LIMIT_1 && getGrowthStage() == 0 || getAge() == AGE_LIMIT_2 && getGrowthStage() == 1 || getAge() == 0 && getGrowthStage() == 2) {
            if (tickCount % 30 == 0) {
                double d0 = random.nextGaussian() * 0.02, d1 = random.nextGaussian() * 0.02, d2 = random.nextGaussian() * 0.02;
//                level().addParticle(FWParticles.WATER_DROPLET.get(), getRandomX(0.25), getRandomY(), getRandomZ(0.25), d0, d1, d2);
                level().addParticle(getParticle(), getRandomX(0.25), getRandomY(), getRandomZ(0.25), d0, d1, d2);
            }
        }
        if (getAge() >= AGE_LIMIT_1 - 1 && getGrowthStage() == 1 || getAge() >= AGE_LIMIT_2 - 1 && getGrowthStage() == 2 || getAge() >= -1 && getGrowthStage() == 3) {
            playSound(FWSounds.GROWTH.get());
        }
    }

    @Override
    public int getAgeLimit() {
        return switch (getGrowthStage()) {
            case 0 -> AGE_LIMIT_1;
            case 1 -> AGE_LIMIT_2;
            default -> 0;
        };
    }

    public void convertGrowth() {
        convertPlant(getRandomPlant().get(Mth.clamp(random.nextIntBetweenInclusive(0, getRandomPlant().size() - 1), 0 , getRandomPlant().size() - 1)), true);
    }

    abstract List<EntityType<?>> getRandomPlant();

    public void animationTick() {
        idleAnim.animateWhen(true, tickCount);
        actionAnim1.animateWhen(getGrowthStage() < 1, tickCount);
        actionAnim2.animateWhen(getGrowthStage() > 0, tickCount);
        actionAnim3.animateWhen(getGrowthStage() > 1, tickCount);
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (getFoodForStage(itemStack) && getAge() == getAgeLimit() && getGrowthStage() > 0) {
            setGrowthStage(getGrowthStage() + 1);
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override public boolean isReadyToBeWatered() { return getAge() == AGE_LIMIT_1 || getAge() == AGE_LIMIT_2; }
    @Override public void watered() { if (getGrowthStage() < 1) setGrowthStage(getGrowthStage() + 1); }

    public boolean getFoodForStage(ItemStack stack) {
        return switch (getGrowthStage()) {
//            case 1 -> stack.is(Items.BONE_MEAL);
            case 2 -> stack.is(FWItems.FERTILIZER.get());
            default -> stack.is(FWItems.WATERING_CAN.get());
        };
    }

    public ParticleOptions getParticle() {
        return switch (getGrowthStage()) {
//            case 1 -> FWParticles.WATER_DROPLET.get();
            case 2 -> FWParticles.FERTILIZER.get();
            default -> FWParticles.WATER_DROPLET.get();
        };
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        type.setAge(6000);
        type.setPlantBaby(true);
        return super.extraData(type);
    }
}