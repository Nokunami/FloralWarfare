package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.ITeleporter;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import static nokunami.floral_warfare.api.util.TargetUtil.isSeenAsEnemyByPlant;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Threepeater extends AbstractPeashooter implements IMultiHeadedEntity {
    protected static final EntityDataAccessor<Boolean> LEFT_HEAD_SUMMONED = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> RIGHT_HEAD_SUMMONED = SynchedEntityData.defineId(Threepeater.class, EntityDataSerializers.BOOLEAN);

    public PlantPartEntity[] heads;

    public Threepeater(EntityType<? extends AbstractPeashooter> type, Level level) {
        super(type, level);
        heads = new ThreepeaterHead[] {null, null};
    }

    @Override protected LookControl createLookControl() { return new ThreepeaterLookControl(this); }

//    @Override
//    public void movementGoals() {
//        goalSelector.addGoal(1, new AbstractMovementGoal<>(this, defaultPlant(8)
//                .canUseGoal((goal, mob) -> {
//                    boolean partTarget = false;
//                    if (mob instanceof IMultiHeadedEntity multi) {
//                        for (PlantPartEntity head : multi.getAllHeads())
//                            partTarget = head != null && head.getTarget() != null;
//                    }
//                    return (partTarget && (!(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions())) && !tooFarFromOwner(this);
//                })
//                .targetFunction(mob -> {
//                    if (mob instanceof IMultiHeadedEntity multi) {
//                        if (getTarget() == null)
//                            for (PlantPartEntity head : multi.getAllHeads())
//                                if (head != null && head.getTarget() != null) return head.getTarget();
//                    }
//                    return getTarget();
//                })
//        ));
//        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
//        goalSelector.addGoal(3, new PlantFollowOwnerGoal(this, 1, 4, 3));

//        goalSelector.addGoal(1, new PlantMovementGoal<>(this, 4, 3, defaultPlant(8)
//                .canUseGoal((goal, mob) -> {
//                    boolean partTarget = false;
//                    if (mob instanceof IMultiHeadedEntity multi) {
//                        for (PlantPartEntity head : multi.getAllHeads())
//                            partTarget = head != null && head.getTarget() != null;
//                    }
////                    return (partTarget && (!(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions()));
//                    return (partTarget && defaultCanUseGoal(goal, mob));
//                })
//                .targetFunction(mob -> {
//                    if (mob instanceof IMultiHeadedEntity multi) {
//                        if (getTarget() == null)
//                            for (PlantPartEntity head : multi.getAllHeads())
//                                if (head != null && head.getTarget() != null) return head.getTarget();
//                    }
//                    return getTarget();
//                })
//        ));
//        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
//    }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlant(this)
//                .setSelectorPredicate(e -> {
//                    boolean shouldTarget = true;
//                    for (PlantPartEntity head : getAllHeads()) {
//                        if (head != null)
//                            shouldTarget = head.getTarget() != e;
//                    }
//                    return (shouldTarget || e.distanceTo(this) < 5) && (isSeenAsEnemy(this, e) || isAngryAt(e));
//                })));
        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setSelector(e -> {
                    boolean shouldTarget = true;
                    for (PlantPartEntity head : getAllHeads()) {
                        if (head != null)
                            shouldTarget = head.getTarget() != e;
                    }
                    return (shouldTarget || e.distanceTo(this) < 5) && (isSeenAsEnemyByPlant(this, e) || isAngryAt(e));
                })));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

//    @Override
//    protected PlantMoveGoalProperties movementProperties() {
//        return super.movementProperties()
//                .setGoalProperties(
//                        defaultPlant(8)
//                                .canUseGoal((goal, mob) -> {
//                                    boolean partTarget = false;
//                                    if (mob instanceof IMultiHeadedEntity multi) {
//                                        for (PlantPartEntity head : multi.getAllHeads())
//                                            partTarget = head != null && head.getTarget() != null;
//                                    }
////                    return (partTarget && (!(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions()));
//                                    return (partTarget && defaultCanUseGoal(goal, mob));
//                                })
//                                .targetFunction(mob -> {
//                                    if (mob instanceof IMultiHeadedEntity multi) {
//                                        if (getTarget() == null)
//                                            for (PlantPartEntity head : multi.getAllHeads())
//                                                if (head != null && head.getTarget() != null) return head.getTarget();
//                                    }
//                                    return getTarget();
//                                })
//                );
//    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LEFT_HEAD_SUMMONED, false);
        entityData.define(RIGHT_HEAD_SUMMONED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("LeftHeadSummoned", getLeftHeadSummoned());
        tag.putBoolean("RightHeadSummoned", getRightHeadSummoned());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setLeftHeadSummoned(tag.getBoolean("LeftHeadSummoned"));
        setRightHeadSummoned(tag.getBoolean("RightHeadSummoned"));
    }

    public boolean getLeftHeadSummoned() { return entityData.get(LEFT_HEAD_SUMMONED); }
    public void setLeftHeadSummoned(boolean isSummoned) { entityData.set(LEFT_HEAD_SUMMONED, isSummoned); }

    public boolean getRightHeadSummoned() { return entityData.get(RIGHT_HEAD_SUMMONED); }
    public void setRightHeadSummoned(boolean isSummoned) { entityData.set(RIGHT_HEAD_SUMMONED, isSummoned); }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().threepeater)
//                .modifyMoveGoalProperties(pmgp -> pmgp.setGoalProperties(
//                        defaultPlant(8)
//                                .canUseGoal((goal, mob) -> {
//                                    boolean partTarget = false;
//                                    if (mob instanceof IMultiHeadedEntity multi) {
//                                        for (PlantPartEntity head : multi.getAllHeads())
//                                            partTarget = head != null && head.getTarget() != null;
//                                    }
////                    return (partTarget && (!(mob.isRooted() || mob.isOrderedToSit() || !mob.isAbleToMove()) && mob.canPerformActions()));
//                                    return (partTarget && defaultCanUseGoal(goal, mob));
//                                })
//                                .targetFunction(mob -> {
//                                    if (mob instanceof IMultiHeadedEntity multi) {
//                                        if (getTarget() == null)
//                                            for (PlantPartEntity head : multi.getAllHeads())
//                                                if (head != null && head.getTarget() != null) return head.getTarget();
//                                    }
//                                    return getTarget();
//                                })
//                ))
                ;
    }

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
        if (!level().isClientSide()) {
            if (!getLeftHeadSummoned()) {
                ThreepeaterHead head0 = ThreepeaterHead.instance(level(), this, 0);
                head0.loadFromTagList(getTempData());
                setHeads(0, head0);
                setLeftHeadSummoned(true);
                level().addFreshEntity(head0);
            }
            if (!getRightHeadSummoned()) {
                ThreepeaterHead head1 = ThreepeaterHead.instance(level(), this, 1);
                head1.loadFromTagList(getTempData());
                setHeads(1, head1);
                setRightHeadSummoned(true);
                level().addFreshEntity(head1);
            }
        }
    }

    @Override
    public boolean canCollideWith(@NotNull Entity entity) {
        return super.canCollideWith(entity) && !(entity instanceof ThreepeaterHead);
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        removeHeads(reason);
        super.remove(reason);
    }

    @Override
    public void die(@NotNull DamageSource source) {
        dieHeads(source);
        super.die(source);
    }

    @Nullable
    public Entity changeDimension(@NotNull ServerLevel destination, @NotNull ITeleporter teleporter) {
//        if (!ForgeHooks.onTravelToDimension(this, destination.dimension())) return null;
//        if (level() instanceof ServerLevel && !isRemoved()) {
//            level().getProfiler().push("changeDimension");
//            unRide();
//            level().getProfiler().push("reposition");
//            for (PlantPartEntity head : getAllHeads()) {
//                if (head != null && head.getPortalEntrancePosPublic() != null) {
//                    portalEntrancePos = head.getPortalEntrancePosPublic();
//                    break;
//                }
//            }
//            PortalInfo portalinfo = teleporter.getPortalInfo(this, destination, this::findDimensionEntryPoint);
//            if (portalinfo == null) {
//                return null;
//            } else {
//                EntityInteractIds transportedEntity = teleporter.placeEntity(this, (ServerLevel) level(), destination, getYRot(), spawnPortal -> { //Forge: Start vanilla logic
//                    level().getProfiler().popPush("reloading");
//                    EntityInteractIds parent = getType().create(destination);
//                    EntityInteractIds[] parts = new EntityInteractIds[] {null, null};
//                    for (PlantPartEntity head : getAllHeads()) {
//                        if (head != null)
//                            parts[head.getHeadId()] = head.getType().create(destination);
//                    }
//
//                    if (parent != null) {
//                        parent.restoreFrom(this);
//                        parent.moveTo(portalinfo.pos.x, portalinfo.pos.y, portalinfo.pos.z, portalinfo.yRot, parent.getXRot());
//                        parent.setDeltaMovement(portalinfo.speed);
//                        destination.addDuringTeleport(parent);
//                        if (spawnPortal && destination.dimension() == Level.END) ServerLevel.makeObsidianPlatform(destination);
////                        for (int i = 0; i < parts.length; i++) {
////                            if (parts[i] != null) {
////                                parts[i].restoreFrom(getHeads(i));
////                                parts[i].moveTo(portalinfo.pos.x, portalinfo.pos.y, portalinfo.pos.z, portalinfo.yRot, parts[i].getXRot());
////                                parts[i].setDeltaMovement(portalinfo.speed);
////                                destination.addDuringTeleport(parts[i]);
////                            }
////                        }
//                        restoreDuringTP(parts, portalinfo, destination);
//                    }
//                    return parent;
//                }); //Forge: End vanilla logic
//
//                removeAfterChangingDimensions();
//                level().getProfiler().pop();
//                ((ServerLevel) level()).resetEmptyTime();
//                destination.resetEmptyTime();
//                level().getProfiler().pop();
//                return transportedEntity;
//            }
//        } else {
//            return null;
//        }
        return changeDimensionsMultiHeadEntity(level(), destination, teleporter);
    }

    @Override
    protected void removeAfterChangingDimensions() {
        removeAfterChangingDimHeads();
        super.removeAfterChangingDimensions();
    }

    @Override public InteractionResult switchAttackState(Player player) { return switchHeadsAggroState(player); }

    @Override public PlantPartEntity[] getAllHeads() { return heads; }

//    @Override public PlantPartEntity getHeads(int head) { return heads[head]; }
//    @Override public void setHeads(int head, PlantPartEntity entity) { heads[head] = entity; }

//    @Override
//    public void displayInfo(Player player, List<Component> tooltip) {
//        super.displayInfo(player, tooltip);
//        for (PlantPartEntity head : getAllHeads()) {
//            if (head != null) {
//                head.displayInfo(player, tooltip);
//            }
//        }
//    }

//    @Override
//    public void seedPacketList(Player player, List<Component> textList, ItemStack stack) {
//        super.seedPacketList(player, textList, stack);
//        CompoundTag tag = stack.getOrCreateTag();
//        boolean hasShiftDown = Screen.hasShiftDown();
//
//        if (tag.getBoolean("ModifiedPacket")) {
//            for (int i = 0; i < getAllHeads().length; i++) {
//                var tagHead = (CompoundTag) tag.get("Head" + i);
//                if (tagHead != null) {
//                    textList.add(Component.literal("=== Head " + i).withStyle(ChatFormatting.BLUE));
//                    if (tag.contains("PlantExp"))
//                        textList.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.plant_exp", "Exp: %s", tagHead.getInt("PlantExp"))).withStyle(ChatFormatting.GRAY));
//                    if (tag.contains("Morale"))
//                        textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", tagHead.getInt("Morale")).withStyle(ChatFormatting.GRAY));
//                    if (tag.contains("Personality"))
//                        textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", Personality.getPersonality(tagHead.getString("Personality"))).withStyle(ChatFormatting.GRAY));
//                }
//            }
//        }
//    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actionPredicate(super.actConfig().canUseGoal().and((mob, goal) -> !(getTarget() instanceof ThreepeaterHead)))
//                .actionPredicate(super.actConfig().canUseGoal().and(mob -> !(mob.getTarget() instanceof ThreepeaterHead)))
                ;
    }

    public static class ThreepeaterLookControl extends LookControl {

        public ThreepeaterLookControl(Mob mob) { super(mob); }

        @Override
        public void tick() {
            if (resetXRotOnTick()) mob.setXRot(0);

            var xRotD = getXRotD();
            Optional<Float> headsAverage = getAverageHeadTargetYRot();
            if (headsAverage.isPresent()) {
                mob.yHeadRot = rotateTowards(mob.yHeadRot, headsAverage.get(), yMaxRotSpeed);
                xRotD.ifPresent(xRot -> mob.setXRot(rotateTowards(mob.getXRot(), xRot, xMaxRotAngle)));
            } else if (lookAtCooldown > 0) {
                --lookAtCooldown;
                getYRotD().ifPresent(yRot -> mob.yHeadRot = rotateTowards(mob.yHeadRot, yRot, yMaxRotSpeed));
                xRotD.ifPresent(xRot -> mob.setXRot(rotateTowards(mob.getXRot(), xRot, xMaxRotAngle)));
            } else if (mob.getNavigation().isDone()) {
                mob.yHeadRot = rotateTowards(mob.yHeadRot, mob.yBodyRot, 10.0F);
            }

            clampHeadRotationToBody();
        }

        /** Circular mean of the yaw angle toward each head's current target, skipping heads with no target. */
        private Optional<Float> getAverageHeadTargetYRot() {
            if (!(mob instanceof Threepeater pea)) return Optional.empty();

            double sumCos = 0;
            double sumSin = 0;
            int count = 0;

            for (PlantPartEntity head : pea.getAllHeads()) {
                if (head == null) continue;
                LivingEntity target = head.getTarget();
                if (target == null || !target.isAlive()) continue;

                double dx = target.getX() - head.getX();
                double dz = target.getZ() - head.getZ();
                if (dx * dx + dz * dz < 1.0E-4) continue; // target basically on top of the head, angle undefined

                float yaw = (float) (Mth.atan2(dz, dx) * (180D / Math.PI)) - 90F;
                double rad = Math.toRadians(yaw);
                sumCos += Math.cos(rad);
                sumSin += Math.sin(rad);
                count++;
            }

            if (count == 0) return Optional.empty();

            float avgYaw = (float) Math.toDegrees(Math.atan2(sumSin, sumCos));
            return Optional.of(avgYaw);
        }
    }
}