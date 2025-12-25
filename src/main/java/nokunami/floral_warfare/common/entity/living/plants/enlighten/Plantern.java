package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Plantern extends BasePlant {
    protected static final EntityDataAccessor<Optional<UUID>> CURSOR = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Boolean> CURSOR_SPAWN_BOOLEAN = SynchedEntityData.defineId(Plantern.class, EntityDataSerializers.BOOLEAN);

    public Plantern(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.plantern);
        setYBodyRot(0);
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new PlanternBodyRotationControl(this);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CURSOR, Optional.empty());
        entityData.define(CURSOR_SPAWN_BOOLEAN, false);
    }

    @Override
    public void tick() {
        super.tick();

        List<LivingEntity> list = this.level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8));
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
            CursorSurfacePurifierEntity purifierEntity = new CursorSurfacePurifierEntity(level());
            setCursorUUID(purifierEntity.getUUID());
            FWSculkHordeCompat.tellServerToSpawnCursors(this, level(), blockPosition(), purifierEntity);
        } else {
            setCursorSpawned(false);
            setCursorUUID(null);
        }
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.getItemInHand(hand).is(FWItems.SUN.get())) {
            getRadiantSun(player, hand, this);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    static <T extends BasePlant> Optional<InteractionResult> getRadiantSun(Player player, InteractionHand hand, T plant) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == FWItems.SUN.get() && plant.isPlantAlive()) {
            plant.playSound(FWSounds.COLLECT_SUN.get(), 0.5F, 1);
            ItemStack itemStack = new ItemStack(FWItems.RADIANT_SUN.get());
//            plant.saveToPacketTag(itemStack);
            ItemStack filledResult = ItemUtils.createFilledResult(itemstack, player, itemStack, false);
            player.setItemInHand(hand, filledResult);
            Level level = plant.level();
//            if (!level.isClientSide) {
//                FWCriteriaTriggers.PACKET_PLANT.trigger((ServerPlayer) player, itemStack);
//            }

            return Optional.of(InteractionResult.sidedSuccess(level.isClientSide));
        } else {
            return Optional.empty();
        }
    }

    @Nullable
    public UUID getCursorUUID() {
        return this.entityData.get(CURSOR).orElse(null);
    }
    public void setCursorUUID(@Nullable UUID uuid) {
        this.entityData.set(CURSOR, Optional.ofNullable(uuid));
    }

    public Entity getCursor() {
        UUID uuid = this.getCursorUUID();
        if (uuid != null && !this.level().isClientSide) {
            return ((ServerLevel) this.level()).getEntity(uuid);
        }
        return null;
    }
    public void setCursor(Entity entity) {
        this.setCursorUUID(entity.getUUID());
    }

    public boolean isCursorSpawned() {
        return entityData.get(CURSOR_SPAWN_BOOLEAN);
    }
    public void setCursorSpawned(boolean spawned) {
        entityData.set(CURSOR_SPAWN_BOOLEAN, spawned);
    }

    static class PlanternBodyRotationControl extends BodyRotationControl {
        public PlanternBodyRotationControl(Mob pMob) {
            super(pMob);
        }

        public void clientTick() {
        }
    }
}
