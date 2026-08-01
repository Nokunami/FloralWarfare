package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.PortalInfo;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.util.ITeleporter;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.CombatMovementGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.FollowOwnerVehicleGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantFollowOwnerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemy;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;

public class SplitPea extends AbstractPeashooter implements IMultiHeadedEntity {
    protected static final EntityDataAccessor<Boolean> SPLIT_HEAD_SUMMONED = SynchedEntityData.defineId(SplitPea.class, EntityDataSerializers.BOOLEAN);

    public SplitPeaHead[] heads;

    public SplitPea(EntityType<? extends AbstractPeashooter> type, Level level) {
        super(type, level);
        heads = new SplitPeaHead[] {null};
    }

    @Override protected LookControl createLookControl() { return new SplitPeaLookControl(this); }

    @Override
    public void movementGoals() {
        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
        goalSelector.addGoal(3, new PlantFollowOwnerGoal(this, 1, 4, 3));
        goalSelector.addGoal(1, new CombatMovementGoal<>(this, defaultPlant(8)
                .goalProperties(mob -> {
                    boolean partTarget = false;
                    if (mob instanceof IMultiHeadedEntity multi) {
                        for (PlantPartEntity head : multi.getAllHeads())
                            partTarget = head != null && head.getTarget() != null;
                    }
                    return (partTarget && (!(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions()));
                })
                .targetFunction(mob -> {
                    if (mob instanceof IMultiHeadedEntity multi) {
                        if (getTarget() == null)
                            for (PlantPartEntity head : multi.getAllHeads())
                                if (head != null && head.getTarget() != null) return head.getTarget();
                    }
                    return getTarget();
                })
        ));
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, (new HurtByTargetGoal(this) {
            @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
        }).setAlertOthers());
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setSelectorPredicate(e -> {
                    for (PlantPartEntity head : getAllHeads()) {
                        if (head != null)
                            if (e == head.getTarget())
                                return false;
                    }
                    return isSeenAsEnemy(this, e) || isAngryAt(e);
                })));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPLIT_HEAD_SUMMONED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SplitSummoned", isSplitSummoned());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSplitSummoned(tag.getBoolean("SplitSummoned"));
    }

    public boolean isSplitSummoned() { return entityData.get(SPLIT_HEAD_SUMMONED); }
    public void setSplitSummoned(boolean isSummoned) { entityData.set(SPLIT_HEAD_SUMMONED, isSummoned); }

    @Override
    public void revivePlant(float healAmount) {
        super.revivePlant(healAmount);
        reviveMultiHeads(healAmount);
    }

    @Override
    public void tame(Player player) {
        super.tame(player);
        tameMultiHeads(player);
    }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        saveMultiHeadData(tag, isTamed, isBaby);
        super.saveToPacketTag(stack, tag, isTamed, isBaby);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        loadMultiHeadData(tag);
        super.loadFromPacketTag(tag);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (!this.isSplitSummoned()) {
            SplitPeaHead head = SplitPeaHead.instance(level(), this);
            head.loadFromTagList(getTempData());
            setHeads(0, head);
            setSplitSummoned(true);
            level().addFreshEntity(head);
        }
    }

    @Override
    public boolean canCollideWith(@NotNull Entity entity) {
        return super.canCollideWith(entity) && !(entity instanceof SplitPeaHead);
    }

    @Override
    public void remove(@NotNull RemovalReason remove) {
        removeHeads(remove);
        super.remove(remove);
    }

    @Override
    public void die(@NotNull DamageSource source) {
        dieHeads(source);
        super.die(source);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().splitPea)
//                .packet(PlantSunCost.splitPea, PacketCooldown.splitPea)
                ;
    }

    @Nullable
    public Entity changeDimension(ServerLevel destination, @NotNull ITeleporter teleporter) {
        if (!ForgeHooks.onTravelToDimension(this, destination.dimension())) return null;
        if (level() instanceof ServerLevel && !isRemoved()) {
            level().getProfiler().push("changeDimension");
            unRide();
            level().getProfiler().push("reposition");
            for (PlantPartEntity head : getAllHeads()) {
                if (head != null && head.getPortalEntrancePosPublic() != null) {
                    portalEntrancePos = head.getPortalEntrancePosPublic();
                    break;
                }
            }
            PortalInfo portalinfo = teleporter.getPortalInfo(this, destination, this::findDimensionEntryPoint);
            if (portalinfo == null) {
                return null;
            } else {
                Entity transportedEntity = teleporter.placeEntity(this, (ServerLevel) level(), destination, getYRot(), spawnPortal -> { //Forge: Start vanilla logic
                    level().getProfiler().popPush("reloading");
                    Entity parent = getType().create(destination);
                    Entity[] parts = new Entity[] {null, null};
                    for (PlantPartEntity head : getAllHeads()) {
                        if (head != null)
                            parts[head.getHeadId()] = head.getType().create(destination);
                    }

                    if (parent != null) {
                        parent.restoreFrom(this);
                        parent.moveTo(portalinfo.pos.x, portalinfo.pos.y, portalinfo.pos.z, portalinfo.yRot, parent.getXRot());
                        parent.setDeltaMovement(portalinfo.speed);
                        destination.addDuringTeleport(parent);
                        if (spawnPortal && destination.dimension() == Level.END) ServerLevel.makeObsidianPlatform(destination);
                        restoreDuringTP(parts, portalinfo, destination);
                    }
                    return parent;
                }); //Forge: End vanilla logic

                removeAfterChangingDimensions();
                level().getProfiler().pop();
                ((ServerLevel) level()).resetEmptyTime();
                destination.resetEmptyTime();
                level().getProfiler().pop();
                return transportedEntity;
            }
        } else {
            return null;
        }
    }

    @Override
    protected void removeAfterChangingDimensions() {
        removeAfterChangingDimHeads();
        super.removeAfterChangingDimensions();
    }

    @Override public PlantPartEntity[] getAllHeads() { return heads; }

    @Override
    public void displayInfo(Player player, List<AlmanacText> almanacTexts) {
        super.displayInfo(player, almanacTexts);
        for (PlantPartEntity head : getAllHeads()) {
            if (head != null) head.displayInfo(player, almanacTexts);
        }
    }

    @Override
    public void seedPacketList(Player player, List<Component> textList, ItemStack stack) {
        super.seedPacketList(player, textList, stack);
        CompoundTag tag = stack.getOrCreateTag();

        if (tag.getBoolean("ModifiedPacket")) {
            for (int i = 0; i < getAllHeads().length; i++) {
                var tagHead = (CompoundTag) tag.get("Head" + i);
                if (tagHead != null) {
                    textList.add(Component.literal("=== Head " + i).withStyle(ChatFormatting.BLUE));
                    if (tag.contains("PlantExp"))
                        textList.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tagHead.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
                    if (tag.contains("Morale"))
                        textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tagHead.getInt("Morale")).withStyle(ChatFormatting.GRAY));
                    if (tag.contains("Personality"))
                        textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tagHead.getString("Personality"))).withStyle(ChatFormatting.GRAY));
                }
            }
        }
    }

    public static class SplitPeaLookControl extends LookControl {

        public SplitPeaLookControl(Mob mob) { super(mob); }

        @Override
        public void tick() {
            if (resetXRotOnTick()) mob.setXRot(0.0F);

            Optional<Float> reversedHeadYaw = mob.getTarget() == null
                    ? getReversedHeadTargetYRot()
                    : Optional.empty();

            if (reversedHeadYaw.isPresent()) {
                mob.yHeadRot = rotateTowards(mob.yHeadRot, reversedHeadYaw.get(), yMaxRotSpeed);
            } else if (lookAtCooldown > 0) {
                --lookAtCooldown;
                getYRotD().ifPresent(yRot -> mob.yHeadRot = rotateTowards(mob.yHeadRot, yRot, yMaxRotSpeed));
                getXRotD().ifPresent(xRot -> mob.setXRot(rotateTowards(mob.getXRot(), xRot, xMaxRotAngle)));
            } else if (mob.getNavigation().isDone()) {
                mob.yHeadRot = rotateTowards(mob.yHeadRot, mob.yBodyRot, 10.0F);
            }
        }

        /** Yaw pointing directly away from the rear head's current target — turning the parent this way
         *  puts the target behind it, right where the head's own backward-facing tracking expects it. */
        private Optional<Float> getReversedHeadTargetYRot() {
            if (!(mob instanceof SplitPea pea)) return Optional.empty();

            PlantPartEntity head = pea.getAllHeads()[0];
            if (head == null) return Optional.empty();

            LivingEntity target = head.getTarget();
            if (target == null || !target.isAlive()) return Optional.empty();

            double dx = target.getX() - head.getX();
            double dz = target.getZ() - head.getZ();
            if (dx * dx + dz * dz < 1.0E-4) return Optional.empty();

            float yawToTarget = (float) (Mth.atan2(dz, dx) * (180D / Math.PI)) - 90F;
            return Optional.of(Mth.wrapDegrees(yawToTarget + 180F));
        }
    }
}
