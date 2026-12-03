package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static nokunami.floral_warfare.api.util.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Plantern extends BasePlant {
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR1 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR2 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR3 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR4 = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final List<EntityDataAccessor<Optional<UUID>>> CURSORS = List.of(CURSOR1, CURSOR2, CURSOR3, CURSOR4);

    public Plantern(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override protected LookControl createLookControl() { return new AbstractWallPlant.WallLookControl(this); }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new BodyRotationControl(this) { @Override public void clientTick() { } };
    }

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
        if (ModCheck.sculkhorde) {
            FWSculkHordeCompat.writeData(tag, entityData, CURSORS);
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (ModCheck.sculkhorde) {
            FWSculkHordeCompat.readData(tag, entityData, CURSORS);
        }
    }

    @Override
    public void tick() {
        List<LivingEntity> list = this.level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(16));
        for (LivingEntity mob : list) {
            if (mob.isInvisible() && !MobUtil.isGardenerOrOwner(this, mob))
                mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, true, false));
            if (!TargetUtil.isAlliedAttacked(this, mob)) {
                if (mob.hasEffect(MobEffects.BLINDNESS))
                    mob.removeEffect(MobEffects.BLINDNESS);
                if (mob.hasEffect(MobEffects.DARKNESS))
                    mob.removeEffect(MobEffects.DARKNESS);
            }
            if (ModCheck.sculkhorde) FWSculkHordeCompat.planternAura(mob);
        }

        if (ModCheck.sculkhorde)
            FWSculkHordeCompat.sculkHordePurifierFunctions(this, level(), blockPosition(), CURSORS);
        super.tick();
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
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().plantern)
                ;
    }

    @Override
    public boolean secondaryInteract(Player player, ItemStack stack) {
        return !isEntityHurt(this) && stack.is(FWItems.SUN.get()) && !isBaby();
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        if (stack.getCount() < 64 && !playerInstaBuild(player)) {
            player.displayClientMessage(Component.translatable(InteractionIds.planternInteractFailed.id(), 64), true);
            playSound(FWSounds.BUZZER.get());
        } else {
            if (!playerInstaBuild(player)) stack.shrink(64);
            playSound(FWSounds.COLLECT_SUN.get(), 0.5F, 1);
            ItemStack itemStack = new ItemStack(FWItems.RADIANT_SUN.get());
            spawnAtLocation(itemStack);
        }
        return InteractionResult.SUCCESS;
    }
}