package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.function.BiPredicate;

import static nokunami.floral_warfare.api.util.MobUtil.isEntityValid;

public class DefaultActionPredicates {
//    public static Predicate<Mob> attackingPlant = living -> living instanceof AbstractPlant plant
////                    && !plant.isSleeping()
//                    && plant.canPerformActions()
//                    && plant.getTarget() != null
//                    && plant.getTarget().isAlive()
//                    && plant.isPlantAlive()
//                    && plant.level().getDifficulty() != Difficulty.PEACEFUL;
//
//    public static Predicate<Mob> sunProducingPlant = living ->
//            living instanceof AbstractPlant plant && plant instanceof ISunProducer sp
////                    && (plant.canPerformActions() || sp.getSunTarget() != null && sp.getBank().hasSun())
////                    && !sp.pauseSunProduction()
////                    && !plant.isPlantBaby()
//                    && (plant.canPerformActions() || sp.getSunTarget() != null && sp.getBank().hasSun())
//                    && !plant.isPlantBaby()
//            ;
//
//    public static Predicate<Mob> chomper = living ->
//            living instanceof AbstractPlant plant && plant instanceof IChomper iChomper
//                    && plant.getTarget() != null
//                    && plant.getTarget().isAlive()
//                    && plant.canPerformActions()
//                    && iChomper.getChompState() < 2;
//
//    public static Predicate<Mob> supportPlant = living -> {
//        if (living instanceof AbstractPlant plant && plant instanceof ISupportPlant support) {
//            if (support.getSupportTarget() instanceof AbstractPlant ap && !ap.isPlantAlive()) {
//                if (ap.getSwoonTime() < 2400) return support.getBank().lessThan(5);
//                else return support.getBank().hasSun();
//            }
//            return support.getBank().hasSun() && support.getSupportState() && support.getSupportTarget() != null;
//        }
//        return false;
//    };

    public static BiPredicate<Mob, AbstractActionGoal<?>> attackingPlant = (mob, goal) -> mob instanceof AbstractPlant plant && plant.canPerformActions() && isEntityValid(plant.getTarget());

    public static BiPredicate<Mob, AbstractActionGoal<?>> sunProducingPlant = (mob, goal) ->
            mob instanceof AbstractPlant plant && plant instanceof ISunProducer sp
                    && (plant.canPerformActions() || plant.getAllyTarget() != null && sp.getBank().hasSun()) && !plant.isPlantBaby()
            ;

    public static BiPredicate<Mob, AbstractActionGoal<?>> chomper = (mob, goal) ->
            mob instanceof AbstractPlant plant && plant instanceof IChomper iChomper
                    && plant.canPerformActions()
                    && isEntityValid(plant.getTarget())
                    && iChomper.getChompState() < 2
            ;

    public static BiPredicate<Mob, AbstractActionGoal<?>> supportPlant = (mob, goal) -> {
        if (mob instanceof AbstractPlant plant && plant instanceof ISupportPlant support) {
            if (plant.getAllyTarget() instanceof AbstractPlant ap && !ap.isPlantAlive()) {
                if (ap.getSwoonTime() < 2400) return support.getBank().lessThan(5);
                else return support.getBank().hasSun();
            }
            return support.getBank().hasSun() && support.getSupportState() && plant.getAllyTarget() != null;
        }
        return false;
    };
}