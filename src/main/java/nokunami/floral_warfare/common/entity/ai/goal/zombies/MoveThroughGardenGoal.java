package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import com.google.common.collect.Lists;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MoveThroughGardenGoal extends Goal {
    private final AbstractBrainMuncher zombie;
    private final double speedModifier;
    private BlockPos poiPos;
    private final List<BlockPos> visited = Lists.newArrayList();
    private final int distanceToPoi;
    private boolean stuck;

    public MoveThroughGardenGoal(AbstractBrainMuncher mob, double speedModifier, int distanceToPoi) {
        this.zombie = mob;
        this.speedModifier = speedModifier;
        this.distanceToPoi = distanceToPoi;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        this.updateVisited();
        return this.isValidRaid() && this.hasSuitablePoi() && this.zombie.getTarget() == null;
    }

    private boolean isValidRaid() {
        return this.zombie.hasActiveRaid() && !this.zombie.getCurrentRaid().isOver();
    }

    private boolean hasSuitablePoi() {
        ServerLevel serverlevel = (ServerLevel) zombie.level();
        BlockPos blockpos = zombie.blockPosition();
        Optional<BlockPos> optional = serverlevel.getPoiManager().getRandom(
                poiType -> poiType.is(PoiTypes.HOME), this::hasNotVisited, PoiManager.Occupancy.ANY, blockpos, 48, zombie.getRandom());
        if (optional.isEmpty()) {
            return false;
        } else {
            poiPos = optional.get().immutable();
            return true;
        }
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean canContinueToUse() {
        if (zombie.getNavigation().isDone()) {
            return false;
        } else {
            return zombie.getTarget() == null && !poiPos.closerToCenterThan(zombie.position(), (zombie.getBbWidth() + (float) distanceToPoi)) && !stuck;
        }
    }

    /**
     * Reset the task's internal state. Called when this task is interrupted by another one
     */
    public void stop() {
        if (poiPos.closerToCenterThan(zombie.position(), distanceToPoi)) {
            visited.add(poiPos);
        }

    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        zombie.setNoActionTime(0);
        zombie.getNavigation().moveTo(poiPos.getX(), poiPos.getY(), poiPos.getZ(), speedModifier);
        stuck = false;
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (zombie.getNavigation().isDone()) {
            Vec3 vec3 = Vec3.atBottomCenterOf(poiPos);
            Vec3 vec31 = DefaultRandomPos.getPosTowards(zombie, 16, 7, vec3, (float)Math.PI / 10F);
            if (vec31 == null) {
                vec31 = DefaultRandomPos.getPosTowards(zombie, 8, 7, vec3, (float)Math.PI / 2F);
            }

            if (vec31 == null) {
                stuck = true;
                return;
            }

            zombie.getNavigation().moveTo(vec31.x, vec31.y, vec31.z, speedModifier);
        }

    }

    private boolean hasNotVisited(BlockPos pos) {
        for(BlockPos blockpos : visited) {
            if (Objects.equals(pos, blockpos)) {
                return false;
            }
        }
        return true;
    }

    private void updateVisited() {
        if (visited.size() > 2) {
            visited.remove(0);
        }
    }
}
