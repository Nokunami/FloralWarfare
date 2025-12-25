package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;
import nokunami.floral_warfare.api.plantTypes.IChomper;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;

public class ChomperChompGoal<T extends BasePlant & IChomper> extends Goal {
    public T mob;
    public boolean anim;
    public int timeToStartAnim;
    public int cooldownBetweenChomps;

    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private Path path;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private double[] pathedTarget = new double[]{0, 0, 0};
    private int ticksUntilNextPathRecalculation;
    private long lastCanUseCheck;
    private static final long COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;
    private int failedPathFindingPenalty = 0;
    private boolean canPenalize = false;

    public ChomperChompGoal(T plant, double speed, boolean mustSee) {
        this.mob = plant;
        speedModifier = speed;
        followingTargetEvenIfNotSeen = mustSee;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (mob.isChewing()) return false;
        if (mob.isTame() && !mob.isRooted() && mob.canPerformActions()) {
            long i = mob.level().getGameTime();
            if (i - lastCanUseCheck < COOLDOWN_BETWEEN_CAN_USE_CHECKS) {
                return false;
            } else {
                lastCanUseCheck = i;
                LivingEntity livingentity = mob.getTarget();
                if (livingentity == null || !livingentity.isAlive()) {
                    return false;
                } else {
                    if (canPenalize) {
                        if (--ticksUntilNextPathRecalculation <= 0) {
                            path = mob.getNavigation().createPath(livingentity, 0);
                            ticksUntilNextPathRecalculation = 4 + mob.getRandom().nextInt(7);
                            return path != null;
                        } else {
                            return true;
                        }
                    }
                    path = mob.getNavigation().createPath(livingentity, 0);
                    if (this.path != null) {
                        return true;
                    } else {
                        return getAttackReachSqr(livingentity) >= mob.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ());
                    }
                }
            }
        } else return mob.canPerformActions();
    }

    @Override
    public boolean canContinueToUse() {
        if (!mob.isChewing()) {
            LivingEntity livingentity = this.mob.getTarget();
//            if (livingentity == null) {
//                return false;
//            } else if (!livingentity.isAlive()) {
//                return false;
//            } else if (!this.followingTargetEvenIfNotSeen) {
//                return !this.mob.getNavigation().isDone();
//            } else if (!this.mob.isWithinRestriction(livingentity.blockPosition())) {
//                return false;
//            } else {
//                return !(livingentity instanceof Player) || !livingentity.isSpectator() && !((Player)livingentity).isCreative();
//            }
            if (livingentity == null || !livingentity.isAlive() || !mob.isWithinRestriction(livingentity.blockPosition())) {
                return false;
            } else if (!followingTargetEvenIfNotSeen) {
                return !mob.getNavigation().isDone();
            } else {
                return !(livingentity instanceof Player) || !livingentity.isSpectator() && !((Player)livingentity).isCreative();
            }
        } else return false;
    }

    @Override
    public void start() {
        cooldownBetweenChomps = 20;
        timeToStartAnim = 5;
        anim = false;
        mob.setAggressive(true);

        if (mob.isTame() && !mob.isRooted()) {
            mob.getNavigation().moveTo(path, speedModifier);
            ticksUntilNextPathRecalculation = 0;
        }
    }

    @Override
    public void stop() {
        cooldownBetweenChomps = 20;
        mob.setChomp(false);
        LivingEntity livingentity = mob.getTarget();
        if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity)) {
            mob.setTarget(null);
        }

        mob.setAggressive(false);
        if (mob.isTame() && !mob.isRooted()) {
            mob.getNavigation().stop();
        }
    }


    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    protected void checkAndPerformAttack(@NotNull LivingEntity food, double distance) {
        if (isFoodWithinDistance(food, distance)) {
            if (isTimeToStartChompAnimation()) {
                mob.setChomp(true);
//                mob.setAnimEvent(1);
                mob.sendAnimEvent(1, false);
                anim = true;
            }
            if (isTimeToChomp()) {
                mob.playAttackSound();
                mob.chomp(food);
                resetChompCooldown();
            }
        } else {
            resetChompCooldown();
            mob.setChomp(false);
        }
    }

    boolean isFoodWithinDistance(LivingEntity food, double distance) {
        return distance <= getAttackReachSqr(food) * 1.5;
    }

    protected void resetChompCooldown() {
        this.cooldownBetweenChomps = adjustedTickDelay(20);
        anim = false;
    }

    public boolean isTimeToStartChompAnimation() {
        return cooldownBetweenChomps <= 5 && timeToStartAnim == cooldownBetweenChomps && !anim;
    }

    public boolean isTimeToChomp() {
        return cooldownBetweenChomps <= 0;
    }

    @Override
    public void tick() {
        LivingEntity livingentity = mob.getTarget();
        if (livingentity != null) {
            mob.getLookControl().setLookAt(livingentity, 30.0F, 30.0F);
            double d0 = mob.getPerceivedTargetDistanceSquareForMeleeAttack(livingentity);
            if (mob.isTame() && !mob.isRooted()) {
                ticksUntilNextPathRecalculation = Math.max(ticksUntilNextPathRecalculation - 1, 0);
                if ((followingTargetEvenIfNotSeen || mob.getSensing().hasLineOfSight(livingentity)) && ticksUntilNextPathRecalculation <= 0 && (pathedTargetX == 0.0D && pathedTargetY == 0.0D && pathedTargetZ == 0.0D || livingentity.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1.0D || mob.getRandom().nextFloat() < 0.05F)) {
                    pathedTargetX = livingentity.getX();
                    pathedTargetY = livingentity.getY();
                    pathedTargetZ = livingentity.getZ();
                    ticksUntilNextPathRecalculation = 4 + mob.getRandom().nextInt(7);
                    if (canPenalize) {
                        ticksUntilNextPathRecalculation += failedPathFindingPenalty;
                        if (mob.getNavigation().getPath() != null) {
                            net.minecraft.world.level.pathfinder.Node finalPathPoint = mob.getNavigation().getPath().getEndNode();
                            if (finalPathPoint != null && livingentity.distanceToSqr(finalPathPoint.x, finalPathPoint.y, finalPathPoint.z) < 1)
                                failedPathFindingPenalty = 0;
                            else
                                failedPathFindingPenalty += 10;
                        } else {
                            failedPathFindingPenalty += 10;
                        }
                    }
                    if (d0 > 1024.0D) {
                        ticksUntilNextPathRecalculation += 10;
                    } else if (d0 > 256.0D) {
                        ticksUntilNextPathRecalculation += 5;
                    }

                    if (!mob.getNavigation().moveTo(livingentity, speedModifier)) {
                        ticksUntilNextPathRecalculation += 15;
                    }

                    ticksUntilNextPathRecalculation = adjustedTickDelay(ticksUntilNextPathRecalculation);
                }
            }

            cooldownBetweenChomps = Math.max(cooldownBetweenChomps - 1, 0);
            checkAndPerformAttack(livingentity, d0);
        }
    }

    protected double getAttackReachSqr(LivingEntity target) {
        return mob.getBbWidth() * 2.0F * mob.getBbWidth() * 2.0F + target.getBbWidth();
    }
}
