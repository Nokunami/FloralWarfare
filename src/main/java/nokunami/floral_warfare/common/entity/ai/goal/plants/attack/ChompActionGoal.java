package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class ChompActionGoal<T extends AbstractPlant & IChomper> extends AbstractActionGoal<T> {

    public ChompActionGoal(T actionPlant) {
        super(actionPlant);
        setAggressive(true);
    }

    @Override public boolean requiresUpdateEveryTick() { return entity.isAggressive() || isActionPerformed || isAnimStarted; }

    @Override
    public void tick() {
        super.tick();
        if (getTarget() != null)
            entity.getLookControl().setLookAt(getTarget(), 30, 30);
    }

//    @Override public boolean shouldTickAction() {
//        return (getTarget() != null && isFoodWithinDistance(getTarget(), entity.getPerceivedTargetDistanceSquareForMeleeAttack(getTarget()))) || isActionPerformed;
//    }
    @Override
    public boolean defaultTickAction() {
        return (getTarget() != null && isFoodWithinDistance(getTarget(), entity.getPerceivedTargetDistanceSquareForMeleeAttack(getTarget()))) || isActionPerformed;
    }

    public LivingEntity getTarget() { return entity.getTarget(); }

    public boolean isFoodWithinDistance(LivingEntity food, double distance) { return distance <= getAttackReachSqr(food) * 1.5; }
    public double getAttackReachSqr(LivingEntity target) { return entity.getBbWidth() * 2 * entity.getBbWidth() * 2 + target.getBbWidth(); }
}