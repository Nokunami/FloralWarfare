package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import com.google.common.collect.Sets;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.gardenOps.GardenInvasions;
import nokunami.floral_warfare.common.entity.gardenOps.GardenOpsEvent;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class PathfindToGardenRaidGoal <T extends AbstractBrainMuncher> extends Goal {
    private static final int RECRUITMENT_SEARCH_TICK_DELAY = 20;
    private static final float SPEED_MODIFIER = 1.0F;
    private final T mob;
    private int recruitmentTick;

    public PathfindToGardenRaidGoal(T pMob) {
        this.mob = pMob;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        return this.mob.getTarget() == null && !this.mob.isVehicle() && this.mob.hasActiveRaid() && !this.mob.getCurrentRaid().isOver() && !((ServerLevel)this.mob.level()).isVillage(this.mob.blockPosition());
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean canContinueToUse() {
        return this.mob.hasActiveRaid() && !this.mob.getCurrentRaid().isOver() && this.mob.level() instanceof ServerLevel && !((ServerLevel)this.mob.level()).isVillage(this.mob.blockPosition());
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (this.mob.hasActiveRaid()) {
            GardenOpsEvent raid = this.mob.getCurrentRaid();
            if (this.mob.tickCount > this.recruitmentTick) {
                this.recruitmentTick = this.mob.tickCount + 20;
                this.recruitNearby(raid);
            }

            if (!this.mob.isPathFinding()) {
                Vec3 vec3 = DefaultRandomPos.getPosTowards(this.mob, 15, 4, Vec3.atBottomCenterOf(raid.getCenter()), (float)Math.PI / 2F);
                if (vec3 != null) {
                    this.mob.getNavigation().moveTo(vec3.x, vec3.y, vec3.z, SPEED_MODIFIER);
                }
            }
        }

    }

    private void recruitNearby(GardenOpsEvent pRaid) {
        if (pRaid.isActive()) {
            Set<AbstractBrainMuncher> set = Sets.newHashSet();
            List<AbstractBrainMuncher> list = this.mob.level().getEntitiesOfClass(AbstractBrainMuncher.class, this.mob.getBoundingBox().inflate(16.0D), (p_25712_)
                    -> !p_25712_.hasActiveRaid() && GardenInvasions.canJoinRaid(p_25712_, pRaid));
            set.addAll(list);

            for(AbstractBrainMuncher raider : set) {
                pRaid.joinRaid(pRaid.getGroupsSpawned(), raider, null, true);
            }
        }

    }
}