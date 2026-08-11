package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.EnumSet;
import java.util.List;

public class GardenScoutPetrolGoal <T extends AbstractBrainMuncher> extends Goal {
    private static final int NAVIGATION_FAILED_COOLDOWN = 200;
    private final T zombie;
    private final double speedModifier;
    private final double leaderSpeedModifier;
    private long cooldownUntil;

    public GardenScoutPetrolGoal(T mob, double pSpeedModifier, double pLeaderSpeedModifier) {
        zombie = mob;
        speedModifier = pSpeedModifier;
        leaderSpeedModifier = pLeaderSpeedModifier;
        cooldownUntil = -1L;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        boolean flag = zombie.level().getGameTime() < cooldownUntil;
        return zombie.isPatrolling() && zombie.getTarget() == null && !zombie.isVehicle() && zombie.hasPatrolTarget() && !flag;
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        boolean flag = zombie.isPatrolLeader();
        PathNavigation pathnavigation = zombie.getNavigation();
        if (pathnavigation.isDone()) {
            List<PatrollingMonster> list = findPatrolCompanions();
            if (zombie.isPatrolling() && list.isEmpty()) {
                zombie.setPatrolling(false);
            } else if (flag && zombie.getPatrolTarget().closerToCenterThan(zombie.position(), 10.0D)) {
                zombie.findPatrolTarget();
            } else {
                Vec3 vec3 = Vec3.atBottomCenterOf(zombie.getPatrolTarget());
                Vec3 vec31 = zombie.position();
                Vec3 vec32 = vec31.subtract(vec3);
                vec3 = vec32.yRot(90.0F).scale(0.4D).add(vec3);
                Vec3 vec33 = vec3.subtract(vec31).normalize().scale(10.0D).add(vec31);
                BlockPos blockpos = BlockPos.containing(vec33);
                blockpos = zombie.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, blockpos);
                if (!pathnavigation.moveTo(blockpos.getX(), blockpos.getY(), blockpos.getZ(), flag ? leaderSpeedModifier : speedModifier)) {
                    moveRandomly();
                    cooldownUntil = zombie.level().getGameTime() + NAVIGATION_FAILED_COOLDOWN;
                } else if (flag) {
                    for(PatrollingMonster patrollingmonster : list) {
                        patrollingmonster.setPatrolTarget(blockpos);
                    }
                }
            }
        }

    }

    private List<PatrollingMonster> findPatrolCompanions() {
        return zombie.level().getEntitiesOfClass(PatrollingMonster.class, zombie.getBoundingBox().inflate(16.0D), (p_264971_) -> p_264971_.canJoinPatrol() && !p_264971_.is(zombie));
    }

    private boolean moveRandomly() {
        RandomSource randomsource = zombie.getRandom();
        BlockPos blockpos = zombie.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, zombie.blockPosition().offset(-8 + randomsource.nextInt(16), 0, -8 + randomsource.nextInt(16)));
        return zombie.getNavigation().moveTo(blockpos.getX(), blockpos.getY(), blockpos.getZ(), speedModifier);
    }
}