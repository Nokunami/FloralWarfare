package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;
import java.util.List;

public class ChompActionGoal<T extends AbstractPlant & IChomper> extends AbstractActionGoal<T> {

    public ChompActionGoal(T actionPlant) {
        super(actionPlant);
        setAggressive(true);
//        setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return super.canUse();
    }

    @Override public boolean requiresUpdateEveryTick() { return plant.isAggressive() || isActionPerformed || isAnimStarted; }

    @Override
    public void tick() {
        super.tick();
        if (getTarget() != null)
            plant.getLookControl().setLookAt(getTarget(), 30, 30);
    }

    @Override public boolean shouldTickAction() {
        return (getTarget() != null && isFoodWithinDistance(getTarget(), plant.getPerceivedTargetDistanceSquareForMeleeAttack(getTarget()))) || isActionPerformed;
    }

    public LivingEntity getTarget() { return plant.getTarget(); }

    public boolean isFoodWithinDistance(LivingEntity food, double distance) { return distance <= getAttackReachSqr(food) * 1.5; }
    public double getAttackReachSqr(LivingEntity target) { return plant.getBbWidth() * 2 * plant.getBbWidth() * 2 + target.getBbWidth(); }
}