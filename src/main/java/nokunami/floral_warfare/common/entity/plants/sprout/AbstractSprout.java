package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class AbstractSprout extends AbstractPlant {
    private static final EntityDataAccessor<String> PLANT_TYPE_ID = SynchedEntityData.defineId(AbstractSprout.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> POT_TICK = SynchedEntityData.defineId(AbstractSprout.class, EntityDataSerializers.INT);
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

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PLANT_TYPE_ID, "null");
        entityData.define(POT_TICK, 5);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("PlantTypeId", getPlantTypeId());
        tag.putInt("PotTick", getPotTick());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPlantTypeId(tag.getString("PlantTypeId"));
        setPotTick(tag.getInt("PotTick"));
    }

    public String getPlantTypeId() { return entityData.get(PLANT_TYPE_ID); }
    public void setPlantTypeId(String set) { entityData.set(PLANT_TYPE_ID, set); }

    public int getPotTick() { return entityData.get(POT_TICK); }
    public void setPotTick(int i) { entityData.set(POT_TICK, i); }

    public @Nullable EntityType<?> getEmbeddedPlant() {
        List<EntityType<?>> list = new ArrayList<>();
        var id = RegistryManager.ACTIVE.getRegistry(ForgeRegistries.Keys.ENTITY_TYPES).getEntries();
        id.forEach(p -> {
            if (p.getKey().toString().equals(getPlantTypeId()))
                list.add(p.getValue());
        });
        return list.isEmpty() ? null : list.stream().findFirst().get();
//        var optEntity = id.stream().filter(e -> e.getKey().toString().equals(getPlantTypeId()));
//        if (optEntity.findFirst().isPresent()) return optEntity
    }

    @Override public PlantProperties plantProperties() { return new PlantProperties(); }

//    @Override
//    public void aiStep() {
//        super.aiStep();
//
//        if (!checkPotExist()) {
//            if (getPickedResult(null) != null)
//                spawnAtLocation(getPickedResult(null));
//            level().broadcastEntityEvent(this, (byte) 60);
//            discard();
//        }
//    }

    @Override
    public void pottedTick() {
        super.pottedTick();
        if (!checkPotExist()) {
            setPotTick(getPotTick() - 1);
            if (getPotTick() <= 0) {
                AbstractPotBlock.setOccupied(this, level(), false);
                level().broadcastEntityEvent(this, (byte) 60);
                if (getPickedResult(null) != null)
                    spawnAtLocation(getPickedResult(null));
                discard();
            }
        } else {
            if (getPotTick() < 5) setPotTick(5);
        }
    }

    @Override
    public void ageTick() {
        if (!level().isClientSide) {
            if (getAge() == 0 && getGrowthStage() == 3) convertGrowth();
        }
        super.ageTick();
    }

    @Override
    protected void growUp() {
        if (getAge() == getAgeLimit(0) && (getGrowthStage() == 0 || getGrowthStage() == 1 || getGrowthStage() == 2)) {
            if (tickCount % 30 == 0) {
                double d0 = random.nextGaussian() * 0.02, d1 = random.nextGaussian() * 0.02, d2 = random.nextGaussian() * 0.02;
                level().addParticle(getGrowthNotificationParticle(), getRandomX(0.25), getRandomY(), getRandomZ(0.25), d0, d1, d2);
            }
        }
//        if (getAge() >= getAgeLimit(-1) - 1 && (getGrowthStage() == 1 || getGrowthStage() == 2 || getGrowthStage() == 3)) {
//            playSound(FWSounds.GROWTH.get());
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
//        }
    }

    @Override
    public int getAgeLimit(int offset) {
        return switch (getGrowthStage() + offset) {
            case 0 -> AGE_LIMIT_1;
            case 1 -> AGE_LIMIT_2;
            default -> 0;
        };
    }

    public void convertGrowth() {
//        /*if (getEmbeddedPlant() != null) {
//            convertPlant(getEmbeddedPlant(), true);
//        } else */if (getRandomPlant() != null) {
//            convertPlant(getRandomPlant().get(Mth.clamp(random.nextIntBetweenInclusive(0, getRandomPlant().size() - 1), 0, getRandomPlant().size() - 1)), true);
//        } else {
//            discard();
//        }


        getRandomPlant().ifPresentOrElse(plant -> convertPlant(plant, true), this::failed);
    }

    private void failed() {
        AbstractPotBlock.setOccupied(this, level(), false);
        discard();
    }

    abstract Optional<EntityType<?>> getRandomPlant();

    public void animationTick() {
        idleAnim.animateWhen(true, tickCount);
        actionAnim1.animateWhen(getGrowthStage() < 1, tickCount);
        actionAnim2.animateWhen(getGrowthStage() > 0, tickCount);
        actionAnim3.animateWhen(getGrowthStage() > 1, tickCount);
    }

//    @Override
//    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
//        ItemStack itemStack = player.getItemInHand(hand);
//        if (getFoodForStage(itemStack) && getAge() == getAgeLimit() && getGrowthStage() > 0) {
//            setGrowthStage(getGrowthStage() + 1);
//            return InteractionResult.sidedSuccess(level().isClientSide);
//        }
//        return super.mobInteract(player, hand);
//    }

//    @Override public boolean isReadyToBeWatered() { return getAge() == AGE_LIMIT_1 || getAge() == AGE_LIMIT_2; }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        type.setAge(6000);
        type.setGrowthStage(0);
        type.setPlantBaby(true);
        return super.extraData(type);
    }
}