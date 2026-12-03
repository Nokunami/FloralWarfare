package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPose;

import java.util.List;

public class HideGoal<T extends BasePlant & IHidablePlant> extends Goal {
    T plant;
    double dist;
    boolean sync;

    public HideGoal(T hidingPlant) { this(hidingPlant, 2.5); }

    public HideGoal(T hidingPlant, double distance) {
        plant = hidingPlant;
        dist = distance;
    }

    @Override public boolean canUse() {
        List<LivingEntity> list = plant.level().getEntitiesOfClass(LivingEntity.class, new AABB(plant.blockPosition()).inflate(dist), e -> e instanceof Enemy || TargetUtil.isSeenAsEnemyByPlant(plant, e));
        return !list.isEmpty() && plant.canPerformActions();
    }

    @Override
    public void start() { sync = false; }

    @Override public void stop() {
        plant.getHidingCap().shouldHide(false);
        plant.setPlantPose(PlantPose.UNHIDE, plant.plantInfo().hideAnimDuration());
    }

    @Override
    public void tick() {
        List<LivingEntity> list = plant.level().getEntitiesOfClass(LivingEntity.class, new AABB(plant.blockPosition()).inflate(dist), e -> e instanceof Enemy || TargetUtil.isSeenAsEnemyByPlant(plant, e));
        var hiding = PlantHiding.instance(plant);
        if (!list.isEmpty() && !hiding.isHiding()) {
            hiding.shouldHide(true);
            plant.setPlantPose(PlantPose.HIDING);
        }
        if (hiding.isHiding()) plant.setTarget(null);
    }
}
