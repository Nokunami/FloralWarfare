package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import com.github.sculkhorde.core.ModMobEffects;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class Plantern extends BasePlant {
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR1 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR2 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR3 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR4 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);

    public Plantern(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.plantern);

        // copied form crops and corpses WallNut
        lookControl = new LookControl(this) {
            @Override
            public void tick() {
                if (resetXRotOnTick()) mob.setXRot(0);

                if (lookAtCooldown > 0) {
                    lookAtCooldown--;
                    getYRotD().ifPresent(p_287447_ -> mob.yHeadRot = rotateTowards(mob.yHeadRot, p_287447_, yMaxRotSpeed));
                    getXRotD().ifPresent(p_352768_ -> mob.setXRot(rotateTowards(mob.getXRot(), p_352768_, xMaxRotAngle)));
                }
            }

            @Override
            protected boolean resetXRotOnTick() { return false; }
        };
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new BodyRotationControl(this) {
            @Override
            public void clientTick() { }
        };
    }

//    @Override
//    protected void registerGoals() {
//        if (isPlantAlive()) {
//            if (!isSleeping()) {
//                goalSelector.addGoal(1, new FloatGoal(this));
//            }
//            targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
//        }
////        goalSelector.addGoal(0, new PlantSleepGoal(this, false));
//        goalSelector.addGoal(1, new PlantSitGoal(this));
////        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3, false));
//        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
////        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
//        targetingGoals();
//        personalityGoals();
//    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CURSOR1, Optional.empty());
        entityData.define(CURSOR2, Optional.empty());
        entityData.define(CURSOR3, Optional.empty());
        entityData.define(CURSOR4, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ModCheck.SculkHorde) {
            if (getCursor1UUID() != null) tag.putUUID("Cursor1UUID", getCursor1UUID());
            if (getCursor2UUID() != null) tag.putUUID("Cursor2UUID", getCursor2UUID());
            if (getCursor3UUID() != null) tag.putUUID("Cursor3UUID", getCursor3UUID());
            if (getCursor4UUID() != null) tag.putUUID("Cursor4UUID", getCursor4UUID());
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (ModCheck.SculkHorde) {
            UUID cursor1UUID;
            UUID cursor2UUID;
            UUID cursor3UUID;
            UUID cursor4UUID;
            if (tag.hasUUID("Cursor1UUID")) cursor1UUID = tag.getUUID("Cursor1UUID");
            else {
                String s = tag.getString("Cursor1UUID");
                cursor1UUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
            }
            if (tag.hasUUID("Cursor2UUID")) cursor2UUID = tag.getUUID("Cursor2UUID");
            else {
                String s = tag.getString("Cursor2UUID");
                cursor2UUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
            }
            if (tag.hasUUID("Cursor3UUID")) cursor3UUID = tag.getUUID("Cursor3UUID");
            else {
                String s = tag.getString("Cursor3UUID");
                cursor3UUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
            }
            if (tag.hasUUID("Cursor4UUID")) cursor4UUID = tag.getUUID("Cursor4UUID");
            else {
                String s = tag.getString("Cursor4UUID");
                cursor4UUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
            }
            if (cursor1UUID != null) setCursor1UUID(cursor1UUID);
            if (cursor2UUID != null) setCursor2UUID(cursor2UUID);
            if (cursor3UUID != null) setCursor3UUID(cursor3UUID);
            if (cursor4UUID != null) setCursor4UUID(cursor4UUID);
        }
    }

    @Override
    public void tick() {
        super.tick();

        List<LivingEntity> list = this.level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(16));
        for (LivingEntity mob : list) {
            if (mob.isInvisible() && !MobUtil.isGardenerOrOwner(this, mob))
                mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, true, false));
            if (!MobUtil.isGardenerOrOwnerAttacked(this, mob)) {
                if (mob.hasEffect(MobEffects.BLINDNESS))
                    mob.removeEffect(MobEffects.BLINDNESS);
                if (mob.hasEffect(MobEffects.DARKNESS))
                    mob.removeEffect(MobEffects.DARKNESS);
            }
            if (ModCheck.SculkHorde) {
                if (mob.hasEffect(ModMobEffects.SCULK_INFECTION.get()))
                    mob.removeEffect(ModMobEffects.SCULK_INFECTION.get());
                if (mob.hasEffect(ModMobEffects.SCULK_LURE.get()))
                    mob.removeEffect(ModMobEffects.SCULK_LURE.get());
                if (mob.hasEffect(ModMobEffects.DISEASED_CYSTS.get()))
                    mob.removeEffect(ModMobEffects.DISEASED_CYSTS.get());
                if (mob.hasEffect(ModMobEffects.NEUROTOXIN_STAGE1.get()))
                    mob.removeEffect(ModMobEffects.NEUROTOXIN_STAGE1.get());
                if (mob.hasEffect(ModMobEffects.NEUROTOXIN_STAGE2.get()))
                    mob.removeEffect(ModMobEffects.NEUROTOXIN_STAGE2.get());
                if (mob.hasEffect(ModMobEffects.NEUROTOXIN_STAGE3.get()))
                    mob.removeEffect(ModMobEffects.NEUROTOXIN_STAGE3.get());
            }
        }

        if (ModCheck.SculkHorde) {
            FWSculkHordeCompat.sculkHordePurifierFunctions(this, level(), blockPosition(), getCursor1(), getCursor2(), getCursor3(), getCursor4());
        } else {
            setCursor1UUID(null);
        }
    }

    @Override
    public void baseTick() {
        // copied form crops and corpses WallNut
        if (firstTick) {
            setYRot(Math.round(getYRot()/90) * 90);
            setYHeadRot(Math.round(getYRot()/90) * 90);
            setYBodyRot(Math.round(getYRot()/90) * 90);
        }
        super.baseTick();
    }

    @Override
    public boolean isAbleToMove() { return false; }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.getItemInHand(hand).is(FWItems.SUN.get()) && getAge() <= 0) {
            setAge(9000);
            getRadiantSun(player, hand, this);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    static <T extends BasePlant> void getRadiantSun(Player player, InteractionHand hand, T plant) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == FWItems.SUN.get() && plant.isPlantAlive()) {
            plant.playSound(FWSounds.COLLECT_SUN.get(), 0.5F, 1);
            ItemStack itemStack = new ItemStack(FWItems.RADIANT_SUN.get());
            ItemStack filledResult = ItemUtils.createFilledResult(itemstack, player, itemStack, false);
            player.setItemInHand(hand, filledResult);
            Level level = plant.level();
//            if (!level.isClientSide) {
//                FWCriteriaTriggers.PACKET_PLANT.trigger((ServerPlayer) player, itemStack);
//            }

        }
    }

    @Nullable public UUID getCursor1UUID() { return entityData.get(CURSOR1).orElse(null); }
    public void setCursor1UUID(@Nullable UUID uuid) { entityData.set(CURSOR1, Optional.ofNullable(uuid)); }

    public Entity getCursor1() {
        if (getCursor1UUID() != null && !level().isClientSide) return ((ServerLevel) level()).getEntity(getCursor1UUID());
        return null;
    }
    public void setCursor1(Entity entity) { setCursor1UUID(entity.getUUID()); }

    @Nullable public UUID getCursor2UUID() { return entityData.get(CURSOR2).orElse(null); }
    public void setCursor2UUID(@Nullable UUID uuid) { entityData.set(CURSOR2, Optional.ofNullable(uuid)); }

    public Entity getCursor2() {
        if (getCursor2UUID() != null && !level().isClientSide) return ((ServerLevel) level()).getEntity(getCursor2UUID());
        return null;
    }
    public void setCursor2(Entity entity) { setCursor1UUID(entity.getUUID()); }

    @Nullable public UUID getCursor3UUID() { return entityData.get(CURSOR3).orElse(null); }
    public void setCursor3UUID(@Nullable UUID uuid) { entityData.set(CURSOR3, Optional.ofNullable(uuid)); }

    public Entity getCursor3() {
        if (getCursor3UUID() != null && !level().isClientSide) return ((ServerLevel) level()).getEntity(getCursor3UUID());
        return null;
    }
    public void setCursor3(Entity entity) { setCursor1UUID(entity.getUUID()); }

    @Nullable public UUID getCursor4UUID() { return entityData.get(CURSOR4).orElse(null); }
    public void setCursor4UUID(@Nullable UUID uuid) { entityData.set(CURSOR4, Optional.ofNullable(uuid)); }

    public Entity getCursor4() {
        if (getCursor4UUID() != null && !level().isClientSide) return ((ServerLevel) level()).getEntity(getCursor4UUID());
        return null;
    }
    public void setCursor4(Entity entity) { setCursor1UUID(entity.getUUID()); }
}