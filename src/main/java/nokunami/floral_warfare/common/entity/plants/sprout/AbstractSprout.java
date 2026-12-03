package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.item.SproutItem;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public abstract class AbstractSprout extends AbstractPlant {
    private static final EntityDataAccessor<String> PLANT_TYPE_ID = SynchedEntityData.defineId(AbstractSprout.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> POT_TICK = SynchedEntityData.defineId(AbstractSprout.class, EntityDataSerializers.INT);
    private CompoundTag plantDataTag = null;

    public static final int AGE_LIMIT_0 = 3600;
    public static final int AGE_LIMIT_1 = 2400;
    public static final int AGE_LIMIT_2 = 1200;

    public AnimationState growAnim = new AnimationState(), sproutPetalsAnim = new AnimationState(), swallowAnim = new AnimationState();

    public AbstractSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
        setAge(AGE_LIMIT_0);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setAge(AGE_LIMIT_0);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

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
        if (getEmbeddedPlantData() != null)
            tag.put("EmbeddedPlantData", getEmbeddedPlantData());
        tag.putInt("PotTick", getPotTick());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPlantTypeId(tag.getString("PlantTypeId"));
        if (tag.contains("EmbeddedPlantData"))
            setEmbeddedPlantData(tag.getCompound("EmbeddedPlantData"));
        setPotTick(tag.getInt("PotTick"));
    }

    public String getPlantTypeId() { return entityData.get(PLANT_TYPE_ID); }
    public void setPlantTypeId(String set) { entityData.set(PLANT_TYPE_ID, set); }

    public int getPotTick() { return entityData.get(POT_TICK); }
    public void setPotTick(int i) { entityData.set(POT_TICK, i); }

    public CompoundTag getEmbeddedPlantData() { return plantDataTag; }
    public void setEmbeddedPlantData(CompoundTag tag) { plantDataTag = tag; }

    public @Nullable EntityType<?> getEmbeddedPlant() {
        var s = ResourceLocation.parse(getPlantTypeId());
        var type = ForgeRegistries.ENTITY_TYPES.getValue(s);
        if (type != null) {
            var entity = type.create(level());
            if (entity instanceof AbstractPlant) return type;
        }
        return null;
    }

    @Override public PlantInfo plantInfo() {
        return new PlantInfo()
                .defaultMaxAge(AGE_LIMIT_0)
                .finalGrowthStage(3)
                ;
    }

    @Override
    public void pottedTick() {
        super.pottedTick();
        int potTick = 10;
        if (!checkPotExist()) {
            setPotTick(getPotTick() - 1);
            if (checkPotExist(blockPosition()) && !AbstractPotBlock.isOccupied(this, level()) && isPottableOn(AbstractPotBlock.getPotType(this, level()))) {
                setPotPos(blockPosition());
                if (getPotPos().isPresent()) setPosToPot(getPotPos().get());
            } else if (getPotTick() <= 0) {
                AbstractPotBlock.setOccupied(this, level(), false);
                level().broadcastEntityEvent(this, (byte) 60);
//                if (getPickedResult(null) != null) {
//                    var sproutStack = getPickedResult(null);
//                    if (getEmbeddedPlantData() != null)
//                        SproutItem.setDataToSprout(this, sproutStack);
//                    spawnAtLocation(sproutStack);
//                }
                discard();
            }
        } else {
            if (getPotTick() < potTick) setPotTick(potTick);
        }
    }

    @Override
    public void swoonTick() {
        if (!isPlantAlive()) {
            super.setRawHealth(0);
        }
    }

    @Override
    protected void preRemove() {
        if (!hasSproutDropped()) {
            if (getPickedResult(null) != null) {
                var sproutStack = getPickedResult(null);
                if (getEmbeddedPlantData() != null)
                    SproutItem.setDataToSprout(this, sproutStack);
                spawnAtLocation(sproutStack);
            }
            setSproutDrop(true);
        }
        if (isShoveled())
            broadcastPlantingParticles();
    }

    // ----- [ ENTITY LOGIC / AGE ]

    @Override
    public void ageTick() {
        if (!level().isClientSide) {
            if (getAge() == 0 && getGrowthStage() == 3) convertGrowth();
        }
        super.ageTick();
    }

    @Override
    public int getAgeLimit(int offset) {
        return switch (getGrowthStage() + offset) {
            case 1 -> AGE_LIMIT_2;
            case 0 -> AGE_LIMIT_1;
            default -> 0;
        };
    }

    @Override
    public ParticleOptions getGrowthNotificationParticle() {
        return switch (getGrowthStage()) {
            case 2 -> FWParticles.FERTILIZER.get();
            case 1 -> FWParticles.BONE_MEAL.get();
            default -> FWParticles.WATER_DROPLET.get();
        };
    }

    public boolean getFoodForStage(ItemStack stack) {
        return switch (getGrowthStage()) {
            case 2 -> stack.is(FWItems.FERTILIZER.get());
            case 1 -> stack.is(Items.BONE_MEAL);
            default -> stack.is(Items.BARRIER);
        } && getAge() == getAgeLimit(0);
    }

    @Override public boolean canPerformActions() { return true; }

    public void convertGrowth() {
        if (getEmbeddedPlant() != null) {
            var plant = convertPlant(getEmbeddedPlant(), true);
            if (plant != null) {
                if (getEmbeddedPlantData() != null)
                    plant.loadFromPacketTag(getEmbeddedPlantData());
            }
        } else getRandomPlant().ifPresentOrElse(plant -> convertPlant(plant, true), this::failed);
    }

    private void failed() {
        AbstractPotBlock.setOccupied(this, level(), false);
        setSproutDrop(true);
        discard();
    }

    @Override
    public boolean isReadyToBeWatered() {
        return getAge() == getAgeLimit(0) && getGrowthStage() < 1 && !isAgeLocked();
    }

//    @Override
//    public void watered() {
//        if (getAge() == getAgeLimit(0) && getGrowthStage() < 3 && !isAgeLocked()) {
//            setGrowthStage(getGrowthStage() + 1);
//            particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(true, this, UniformInt.of(3, 5));
//        }
//    }

    @Override
    public InteractionResult shoveled(Player player) {
//        ItemStack itemStack = getPickedResult(null);
//        saveToPacketTag(itemStack, itemStack.getOrCreateTag(), isTamed(), isPlantBaby());
//        if (!playerInstaBuild(player) || getEmbeddedPlantData() != null) spawnAtLocation(itemStack);
        setSproutDrop(playerInstaBuild(player));
        discard();
        return InteractionResult.SUCCESS;
    }

    @Override public boolean canPerformMitosis() { return false; }

    abstract Optional<EntityType<?>> getRandomPlant();

    public void animationTick() {
        idleAnim.animateWhen(true, tickCount);
        actionAnim.animateWhen(getGrowthStage() < 1, tickCount);
        growAnim.animateWhen(getGrowthStage() > 0, tickCount);
        sproutPetalsAnim.animateWhen(getGrowthStage() > 1, tickCount);
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        type.setAge(6000);
        type.setGrowthStage(0);
        type.setPlantBaby(true);
        return super.extraData(type);
    }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        if (hasCustomName()) stack.setHoverName(getCustomName());
        boolean modified = getEmbeddedPlantData() != null;
        boolean hasPlantId = getEmbeddedPlant() != null;
        if (hasPlantId || modified)
            tag.putBoolean("ModifiedPacket", true);
        if (modified) {
            tag.put("EmbeddedPlantData", getEmbeddedPlantData());
        }
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        var data = (CompoundTag) tag.get("EmbeddedPlantData");
        if (data != null) {
            var plantId = data.getString("PlantId");
            setPlantTypeId(plantId);
            setEmbeddedPlantData(data);
        }
    }
}