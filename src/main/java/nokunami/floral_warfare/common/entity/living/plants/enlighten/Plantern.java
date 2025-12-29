package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import com.github.sculkhorde.util.EntityAlgorithms;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.TickTask;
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
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSitGoal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.TimeUnit;

public class Plantern extends BasePlant {
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);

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

    @Override
    protected void registerGoals() {
        if (isPlantAlive()) {
            if (!isSleeping()) {
                goalSelector.addGoal(1, new FloatGoal(this));
            }
            targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
        }
//        goalSelector.addGoal(0, new PlantSleepGoal(this, false));
        goalSelector.addGoal(1, new PlantSitGoal(this));
//        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3, false));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
//        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CURSOR, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ModCheck.SculkHorde) {
            if (getCursorUUID() != null) tag.putUUID("CursorUUID", getCursorUUID());
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (ModCheck.SculkHorde) {
            UUID cursorUUID;
            if (tag.hasUUID("CursorUUID")) cursorUUID = tag.getUUID("CursorUUID");
            else {
                String s = tag.getString("CursorUUID");
                cursorUUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
            }
            if (cursorUUID != null) setCursorUUID(cursorUUID);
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
        }

        if (ModCheck.SculkHorde) {
            FWSculkHordeCompat.sculkHordePurifierFunctions(this, level(), blockPosition(), getCursor());
        } else {
            setCursorUUID(null);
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

    @Nullable public UUID getCursorUUID() { return entityData.get(CURSOR).orElse(null); }
    public void setCursorUUID(@Nullable UUID uuid) { entityData.set(CURSOR, Optional.ofNullable(uuid)); }

    public Entity getCursor() {
        UUID uuid = getCursorUUID();
        if (uuid != null && !level().isClientSide) {
            return ((ServerLevel) level()).getEntity(uuid);
        }
        return null;
    }
    public void setCursor(Entity entity) { setCursorUUID(entity.getUUID()); }
}