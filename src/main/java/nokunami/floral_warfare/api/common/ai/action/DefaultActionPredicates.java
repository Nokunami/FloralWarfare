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

    public static BiPredicate<Mob, AbstractActionGoal<?>> attackingPlant = (mob, goal) -> mob instanceof AbstractPlant plant
        && plant.canPerformActions()
        && isEntityValid(plant.getTarget());

    public static BiPredicate<Mob, AbstractActionGoal<?>> sunProducingPlant = (mob, goal) -> mob instanceof AbstractPlant plant && plant instanceof ISunProducer sp
//            && (plant.canPerformActions() || plant.getAllyTarget() != null && sp.getBank().hasSun()) && !plant.isPlantBaby();
            && (plant.canPerformActions() || plant.getAllyTarget() != null && !sp.pauseSunProduction()) && !plant.isPlantBaby();

    public static BiPredicate<Mob, AbstractActionGoal<?>> chomper = (mob, goal) -> mob instanceof AbstractPlant plant
            && plant instanceof IChomper iChomper
            && plant.canPerformActions()
            && isEntityValid(plant.getTarget())
            && iChomper.getChompState() < 2;

//    public static BiPredicate<Mob, AbstractActionGoal<?>> supportPlant = (mob, goal) -> {
////        if (mob instanceof AbstractPlant plant && plant instanceof ISupportPlant support) {
////            if (plant.getAllyTarget() instanceof AbstractPlant ap && !ap.isPlantAlive()) {
////                if (ap.getSwoonTime() < 2400) return support.getBank().lessThan(5);
////                else return support.getBank().hasSun();
////            }
////            return support.getBank().hasSun() && support.getSupportState() && plant.getAllyTarget() != null;
////        }
////        return false;
//        return mob instanceof AbstractPlant plant && plant instanceof ISupportPlant support
//                && (
//                        plant.getAllyTarget() instanceof AbstractPlant ap && !ap.isPlantAlive() ? (
//                                ap.getSwoonTime() < 2400 ? support.getBank().lessThan(5) : support.getBank().hasSun()
//                                )
//                                : support.getBank().hasSun() && support.getSupportState() && plant.getAllyTarget() != null
//                );
//    };

    public static BiPredicate<Mob, AbstractActionGoal<?>> supportPlant =
//        (mob, goal) -> mob instanceof AbstractPlant plant && plant instanceof ISupportPlant support
//        && (plant.getAllyTarget() instanceof AbstractPlant ap && !ap.isPlantAlive() ?
//        ap.getSwoonTime() < 1200 ? support.getBank().lessThan(5) : support.getBank().hasSun()
//        : support.getBank().hasSun() && support.getSupportState() && plant.getAllyTarget() != null
//    );
        ((mob, goal) -> {
            if (mob instanceof AbstractPlant plant && plant instanceof ISupportPlant support) {
                var ally = plant.getAllyTarget();
                var bank = support.getBank();
                if (ally instanceof AbstractPlant ap) {
                    if (!ap.isPlantAlive()) {
                        return bank.moreOrEqual(5);
                    } else return bank.hasSun();
                }
                return bank.hasSun() && support.getSupportState() && ally != null;
            }
           return false;
        });
}