package nokunami.floral_warfare.api.common.ai.raid;

import com.google.common.collect.Sets;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.raid.IFWRaider;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaidData;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;

public class MoveToRaidObjective<T extends PathfinderMob & IFWRaider> extends Goal {
    protected static final int RECRUITMENT_SEARCH_TICK_DELAY = 20;
    protected static final float SPEED_MODIFIER = 1.0F;
    protected final T raider;
    protected int recruitmentTick;
    protected RaidObjective raidObjective;

    public MoveToRaidObjective(T fwRaider) {
        raider = fwRaider;
        raidObjective = raider.getRaidObjective();
    }

    @Nullable public FWRaid raid() { return raider.getCurrentRaid(); }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        return raider.getTarget() == null && !raider.isVehicle() && raider.getCurrentRaid() != null
                && raidObjective != null && raidObjective.getPos() != null;
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean canContinueToUse() {
        return raider.hasActiveRaid() && raid() != null && raid().isOver();
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (raider.hasActiveRaid() && raidObjective != null && raidObjective.getPos() != null) {
            FWRaid raid = raider.getCurrentRaid();
            if (raider.tickCount > recruitmentTick) {
                recruitmentTick = raider.tickCount + RECRUITMENT_SEARCH_TICK_DELAY;
                recruitNearby(raid);
            }

            if (!raider.isPathFinding()) {
                Vec3 vec3 = DefaultRandomPos.getPosTowards(raider, 15, 4, Vec3.atBottomCenterOf(raidObjective.getPos()), Mth.HALF_PI);
                if (vec3 != null) {
                    raider.setSprinting(raider.distanceToSqr(vec3) > Mth.square(8));
                    raider.getNavigation().moveTo(vec3.x, vec3.y, vec3.z, SPEED_MODIFIER);
                }
            }
        }

    }

    private void recruitNearby(FWRaid raid) {
        if (raid.isActive()) {
            Set<LivingEntity> set = Sets.newHashSet();
            List<LivingEntity> list = raider.level().getEntitiesOfClass(LivingEntity.class, raider.getBoundingBox().inflate(16),
                    e -> e instanceof PathfinderMob && e instanceof IFWRaider ifwr && ifwr.hasActiveRaid() && FWRaidData.canJoinRaid((T) e, raid));
            set.addAll(list);

            for(LivingEntity raider : set) {
                raid.joinRaid((T) raider, null, true);
            }
        }

    }
}
