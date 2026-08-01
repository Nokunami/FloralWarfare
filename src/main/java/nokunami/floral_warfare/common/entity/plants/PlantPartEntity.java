package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraftforge.fluids.FluidType;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.api.common.IGardenGrown;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.control.PlantPartBodyRotation;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSleepGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/// Referenced from Dungeon Now Loading's FairkeeperBossPartEntity.java
public class PlantPartEntity extends BasePlant {
    protected static final EntityDataAccessor<Integer> HEAD_ID = SynchedEntityData.defineId(PlantPartEntity.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Optional<UUID>> PARENT_UUID = SynchedEntityData.defineId(PlantPartEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Integer> PARENT_ID = SynchedEntityData.defineId(PlantPartEntity.class, EntityDataSerializers.INT);

    public PlantPartEntity(EntityType<? extends PlantPartEntity> type, Level level) {
        super(type, level);
        setNoGravity(true);
        setPlantPose(PlantPose.STAND);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new PlantSleepGoal<>(this, false));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this, AbstractPlant.class) {
            @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
        }).setAlertOthers(AbstractPlant.class));
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override public @NotNull Vec3 getDeltaMovement() { return Vec3.ZERO; }

    @Override protected @NotNull BodyRotationControl createBodyControl() { return new PlantPartBodyRotation(this); }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HEAD_ID, 0);
        entityData.define(PARENT_UUID, Optional.empty());
        entityData.define(PARENT_ID, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HeadId", getHeadId());
        if (getParentUUID() != null) tag.putUUID("ParentUUID", getParentUUID());
        tag.putInt("ParentId", getParentId());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setHeadId(tag.getInt("HeadId"));
        if (tag.hasUUID("ParentUUID"))
            setParentUUID(tag.getUUID("ParentUUID"));
        setParentId(tag.getInt("ParentId"));
    }

    @Nullable public UUID getParentUUID() { return entityData.get(PARENT_UUID).orElse(null); }
    public void setParentUUID(@Nullable UUID uuid) { entityData.set(PARENT_UUID, Optional.ofNullable(uuid)); }

    public int getParentId() { return entityData.get(PARENT_ID); }
    public void setParentId(int id) { entityData.set(PARENT_ID, id); }

    @Nullable
    public Entity getParent() {
        return level() instanceof ServerLevel sl && getParentUUID() != null ? sl.getEntity(getParentUUID()) : level().getEntity(getParentId());
    }
    public void setParent(Entity entity) {
        setParentUUID(entity.getUUID());
        setParentId(entity.getId());
    }

    public int getHeadId() { return entityData.get(HEAD_ID); }
    public void setHeadId(int count) { entityData.set(HEAD_ID, count); }

    @Override public PlantProperties plantProperties() { return new PlantProperties()
            .canMove(false); }

    @Override
    public void tick() {
        super.tick();
        var parent = getParent();
        if (!level().isClientSide() && parent != null)
            if (parent.getId() != getParentId())
                setParentId(parent.getId());
        if (tickCount > 5)
            if (parent instanceof IMultiHeadedEntity multi && multi.getHeads(getHeadId()) != this)
                multi.setHeads(getHeadId(), this);
        if (getPlantPose() != PlantPose.STAND) setPlantPose(PlantPose.STAND);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        return getParent() != null ? !isInvulnerableTo(source) && getParent().hurt(source, amount) : super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity entity) {
        return getParent() != null && getParent() instanceof LivingEntity parent ? parent.doHurtTarget(entity) : super.doHurtTarget(entity);
    }

    @Override
    public void setLastHurtMob(@NotNull Entity entity) {
        if (getParent() != null && getParent() instanceof LivingEntity parent)
            parent.setLastHurtMob(entity);
        else super.setLastHurtMob(entity);
    }

    @Override
    public void setLastHurtByMob(@Nullable LivingEntity entity) {
        if (getParent() != null && getParent() instanceof LivingEntity parent)
            parent.setLastHurtByMob(entity);
        else super.setLastHurtByMob(entity);
    }

    @Override
    public void setLastHurtByPlayer(@Nullable Player player) {
        if (getParent() != null && getParent() instanceof LivingEntity parent)
            parent.setLastHurtByPlayer(player);
        else super.setLastHurtByPlayer(player);
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return target != getParent() && super.canAttack(target);
    }

    @Override protected boolean canRide(@NotNull Entity vehicle) { return false; }
    @Override public boolean isPickable() { return false; }
    @Override public boolean isInWall() { return false; }
    @Override protected void doPush(@NotNull Entity entity) { }
    @Override public void push(@NotNull Entity entity) { }
    @Override public boolean isPushable() { return false; }
    @Override public boolean isPushedByFluid(FluidType type) { return false; }
    @Override public boolean canChangeDimensions() { return false; }
    @Override protected void handleNetherPortal() {
        if (getParent() != null && getParent() instanceof IGardenGrown grown) {
            var parent = getParent();
            if (level() instanceof ServerLevel level) {
                int i = getPortalWaitTime();
                if (grown.isInPortal() || isInPortal()) {
                    MinecraftServer mcServer = level.getServer();
                    ResourceKey<Level> rk = level().dimension() == Level.NETHER ? Level.OVERWORLD : Level.NETHER;
                    ServerLevel dimLevel = mcServer.getLevel(rk);
                    if (dimLevel != null && mcServer.isNetherEnabled() && !isPassenger() && grown.getPortalTime() >= i) {
                        level().getProfiler().push("portal");
                        setPortalTime(i);
                        setPortalCooldown();
                        changeDimension(dimLevel);
                        level().getProfiler().pop();
                    }

                    setInPortal(false);
                } else {
                    if (portalTime > 0) portalTime -= 4;
                    if (portalTime < 0) portalTime = 0;
                }

                processPortalCooldown();
            }
        } else super.handleNetherPortal();
    }

    @Override
    public Entity changeDimension(@NotNull ServerLevel destination, @NotNull ITeleporter teleporter) {
        Entity parent = getParent();
        if (parent != null && !parent.isRemoved()) {
            return parent.changeDimension(destination, teleporter);
        }
        return super.changeDimension(destination, teleporter);
    }

    @Override
    public double getAttackDamage() {
        var parent = getParent();
        return parent instanceof IFWAction i ? i.getAttackDamage() : super.getAttackDamage();
    }

    @Override
    public double getActionSpeed() {
        var parent = getParent();
        return parent instanceof IFWAction i ? i.getActionSpeed() : super.getActionSpeed();
    }

    @Override
    public double getFollowRange() {
        var parent = getParent();
        return parent instanceof IFWAction i ? i.getFollowRange() : super.getFollowRange();
    }

    public void removeAfterChangingDimensionsPublic() { super.removeAfterChangingDimensions(); }
    public BlockPos getPortalEntrancePosPublic() { return portalEntrancePos; }

    @Override public void tickPoseStates() { }
    @Override public void biomeTick(Holder<Biome> biome) { }
    @Override protected void floatTick() { }
    @Override public void fallTick() { }
    @Override public void pottedTick() { }
    @Override public void swoonTick() { }
    @Override public boolean showSwoonTick() { return false; }

    public void offsetPos(double xOffset, double yOffset, double zOffset) {
        double x = getX(), y = getY(), z = getZ();
        if (this.getParent() != null) {
            x = getParent().getX();
            y = getParent().getY();
            z = getParent().getZ();
        }
        setPos(x + xOffset, y + yOffset, z + zOffset);
    }

    public CompoundTag savePartToPacket(boolean isTamed, boolean isBaby) {
        var tag = new CompoundTag();
        saveToPacketTag(null, tag, isTamed, isBaby);
        return tag;
    }

    public void loadFromTagList(CompoundTag tag) {
        var s = "Head" + getHeadId();
        var sd = tag.get(s);
        if (sd != null) {
            var list = (CompoundTag) sd;
            loadFromPacketTag(list);
        }
    }

    @Override
    public void displayInfo(Player player, List<AlmanacText> almanacTexts) {
        boolean creative = player.isCreative();
        boolean shift = player.isSecondaryUseActive();
        almanacTexts.add(AlmanacText.component(CommonComponents.SPACE));
        almanacTexts.add(AlmanacText.component(Component.empty().append(getName()).withStyle()));

        getPlantFamily().forEach(p -> p.addAlmanacText(almanacTexts));
        addToAlmanacTooltip(almanacTexts, shift);

        if (getActTick() != getDefaultDelay())
            almanacTexts.add(AlmanacText.component(Component.translatableWithFallback(FWIds.AlmanacTooltip.actDelay, "Action time: %s (%s)", Math.round(getActTick() / 20), getActTick())));

        if (getTarget() != null)
            almanacTexts.add(AlmanacText
                    .component(Component.translatableWithFallback(
                            FWIds.AlmanacTooltip.plantTarget, "%s: %s", getName(), getTarget().getName())).setAdminOnly(true));
    }
}