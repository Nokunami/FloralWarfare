package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.function.Predicate;

public class DefaultActionPredicates {
    public static Predicate<Mob> attackingPlant = living -> living instanceof AbstractPlant plant
                    && !plant.isSleeping()
                    && plant.getTarget() != null
                    && plant.getTarget().isAlive()
                    && plant.isPlantAlive()
                    && plant.level().getDifficulty() != Difficulty.PEACEFUL;

    public static Predicate<Mob> sunProducingPlant = living ->
            living instanceof AbstractPlant plant && plant instanceof ISunProducer sp
//                    && (plant.canPerformActions() || sp.getSunTarget() != null && sp.getBank().hasSun())
//                    && !sp.pauseSunProduction()
//                    && !plant.isPlantBaby()
                    && (plant.canPerformActions() || sp.getSunTarget() != null && sp.getBank().hasSun())
                    && !plant.isPlantBaby()
            ;

    public static Predicate<Mob> chomper = living ->
            living instanceof AbstractPlant plant && plant instanceof IChomper iChomper
                    && plant.getTarget() != null
                    && plant.getTarget().isAlive()
                    && plant.canPerformActions()
                    && iChomper.getChompState() < 2;
}