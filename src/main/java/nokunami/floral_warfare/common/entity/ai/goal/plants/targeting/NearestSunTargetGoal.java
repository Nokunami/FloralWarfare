package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

//public class NearestSunTargetGoal<T extends LivingEntity, M extends BasePlant & ISunProducer> extends PlantNearestTargetGoal<T, M> {
//    private final M plant;
//
//    public NearestSunTargetGoal(M basePlant) {
//        this(basePlant, (TargetGoalConfig<T>) TargetGoalConfig.defaultAttackPlant(basePlant));
//    }
//    public NearestSunTargetGoal(M basePlant, TargetGoalConfig<T> properties) {
//        super(basePlant, properties);
//        plant = basePlant;
//        targetConditions = TargetingConditions
//                .forNonCombat()
//                .range(properties.getHorizontalRange())
//                .selector(properties.getSelectorPredicate());
//    }
//
////    @Override protected LivingEntity getTarget() { return plant.getSunTarget(); }
//
//    @Override
//    protected void setTarget(LivingEntity entity) {
////        plant.setSunTarget(entity);
//        cachedTarget = entity;
//    }
//
//    @Override public void tick() {
//        if (getTarget() != null)
//            plant.getLookControl().setLookAt(getTarget(), 30, 30);
//    }
//}