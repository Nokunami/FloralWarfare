package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

//public class NearestSupportGoal<T extends LivingEntity, M extends BasePlant & ISupportPlant> extends PlantNearestTargetGoal<T, M> {
//    private final M plant;
//
//    public NearestSupportGoal(M basePlant) {
//        this(basePlant, (TargetGoalConfig<T>) TargetGoalConfig.defaultAttackPlant(basePlant));
//    }
//    public NearestSupportGoal(M basePlant, TargetGoalConfig<T> properties) {
//        super(basePlant, properties);
//        plant = basePlant;
//        targetConditions = TargetingConditions
//                .forNonCombat()
//                .range(properties.getHorizontalRange())
//                .selector(properties.getSelectorPredicate());
//    }
//
////    @Override
////    public boolean isInvalid(LivingEntity entity) {
////        return goalConfig.getValidateTargetPredicate().test(entity);
////    }
//
////    @Override protected LivingEntity getTarget() { return plant.getSupportTarget(); }
//
////    @Override
////    protected void setTarget(LivingEntity entity) {
////        plant.setSupportTarget(entity);
////        cachedTarget = entity;
////    }
//
////    @Override public void tick() {
////        if (getTarget() != null)
////            plant.getLookControl().setLookAt(getTarget(), 30, 30);
////    }
//}