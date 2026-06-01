package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import com.google.common.collect.Sets;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class MoveToGardenRaidGoal<T extends AbstractBrainMuncher> extends Goal {
    private static final int RECRUITMENT_SEARCH_TICK_DELAY = 20;
    private static final float SPEED_MODIFIER = 1.0F;
    private final T zombie;
    private int recruitmentTick;

    public MoveToGardenRaidGoal(T mob) {
        zombie = mob;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        return zombie.getTarget() == null && !zombie.isVehicle() && zombie.hasActiveRaid() && !zombie.getCurrentRaid().isOver() &&
//                !((ServerLevel)zombie.level()).isVillage(zombie.blockPosition());
//                !((FWServerLevelAccessor) zombie.level()).FW$isGarden(zombie.blockPosition());
                !GRUtil((ServerLevel) zombie.level()).isGarden(zombie.blockPosition());
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean canContinueToUse() {
        return zombie.hasActiveRaid() && !zombie.getCurrentRaid().isOver() && zombie.level() instanceof ServerLevel &&
//                !((FWServerLevelAccessor)zombie.level()).FW$isGarden(zombie.blockPosition());
                !GRUtil((ServerLevel) zombie.level()).isGarden(zombie.blockPosition());
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (zombie.hasActiveRaid()) {
            GardenRaid raid = zombie.getCurrentRaid();
            if (zombie.tickCount > recruitmentTick) {
                recruitmentTick = zombie.tickCount + RECRUITMENT_SEARCH_TICK_DELAY;
                recruitNearby(raid);
            }

            if (!zombie.isPathFinding()) {
                Vec3 vec3 = DefaultRandomPos.getPosTowards(zombie, 15, 4, Vec3.atBottomCenterOf(raid.getCenter()), (float)Math.PI / 2F);
                if (vec3 != null) {
                    zombie.setSprinting(zombie.distanceToSqr(vec3) > Mth.square(8));
                    zombie.getNavigation().moveTo(vec3.x, vec3.y, vec3.z, SPEED_MODIFIER);
                }
            }
        }

    }

    private void recruitNearby(GardenRaid pRaid) {
        if (pRaid.isActive()) {
            Set<AbstractBrainMuncher> set = Sets.newHashSet();
            List<AbstractBrainMuncher> list = zombie.level().getEntitiesOfClass(AbstractBrainMuncher.class, zombie.getBoundingBox().inflate(16.0D), (p_25712_)
                    -> !p_25712_.hasActiveRaid() && GardenRaidSavedData.canJoinRaid(p_25712_, pRaid));
            set.addAll(list);

            for(AbstractBrainMuncher raider : set) {
                pRaid.joinRaid(pRaid.getWaveManagement().getCurrentWaveCount(), raider, null, true);
            }
        }

    }
}