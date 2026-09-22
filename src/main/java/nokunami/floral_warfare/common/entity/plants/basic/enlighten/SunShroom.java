package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.api.common.SunSpawner.produceSun;
import static nokunami.floral_warfare.api.util.AttributeUtil.attributeUtil;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class SunShroom extends AbstractSunProducer {
    public AnimationState shrinkAnim = new AnimationState(), growAnim = new AnimationState();

    public SunShroom(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        if (!isBaby()) {
            setGrowthStage(-1);
            setAge(-2400);
        }
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 16)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        var dim = super.getDimensions(pose);
        if (getGrowthStage() != 0 && !isPlantBaby()) dim = EntityDimensions.scalable(0.5F, 0.6875F);
        return dim;
    }

    @Override
    public void ageTick() {
        if ((getGrowthStage() == -1 || getAge() < 0) && canPerformActions()) {
            if (getAge() > -30 && getGrowthStage() == -1) {
                setGrowthStage(0);
                refreshDimensions();
                attributeUtil(this, FWAttributes.SOLAR_BANK).modify(48);
                playSound(FWSounds.GROWTH.get());
            }
            if (getAge() <= 0) setAge(getAge() + (getAge() < 0 ? 1 : -1));
        }
        super.ageTick();
    }

    @Override
    public void growUp() {
        if (getAge() <= 0 && getGrowthStage() == finalGrowthStage()) {
            setGrowthStage(-1);
            setAge(-2400);
            setPlantBaby(false);
            refreshDimensions();
        }
    }

    @Override
    public void growthInteraction(ItemStack stack) {
        if (getGrowthStage() <= 2) super.growthInteraction(stack);
        else {
            setGrowthStage(-1);
            setAge(-2400);
        }
    }

    @Override public boolean playIdleAnim() { return (getAge() <= -35 || getAge() >= 0) && super.playIdleAnim(); }

    @Override
    public void animationTick() {
        super.animationTick();
        boolean isGrown = getGrowthStage() == 0;
        shrinkAnim.animateWhen(!isGrown, tickCount);
        growAnim.animateWhen(isGrown, tickCount);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().sunShroom)
                .babyBb(EntityDimensions.scalable(0.4375F, 0.5F))
                ;
    }

    @Override public boolean pauseSunProduction() { return super.pauseSunProduction() && (getAge() <= -35 || getAge() <= 0); }

    @Override
    public <T extends AbstractPlant> T extraData(T transformingInto) {
        if (transformingInto instanceof SunShroom sunShroom) {
            sunShroom.setGrowthStage(-1);
            sunShroom.setAge(-2400);
        }
        return super.extraData(transformingInto);
    }

    @Override
    public void sun() {
        int sunCount = (getGrowthStage() == 0 && !isPlantBaby() ? 2 : 1) * (isDoubleSun() ? 2 : 1);
        produceSun(this, sunCount);
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .action(400, 20, 15)
                ;
    }
}