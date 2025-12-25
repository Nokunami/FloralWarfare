package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.IHidablePlant;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.List;

public class HideGoal<T extends BasePlant & IHidablePlant> extends Goal {
    T plant;
    double dist;

    public HideGoal(T hidingPlant, double distance) {
        plant = hidingPlant;
        dist = distance;
    }

    @Override
    public boolean canUse() {
        return plant.isAlive() && !plant.isPlantSleeping();
    }

    @Override
    public void stop() {
        plant.shouldHide(false);
    }

    @Override
    public void tick() {
        List<LivingEntity> list = plant.level().getEntitiesOfClass(LivingEntity.class, new AABB(plant.blockPosition()).inflate(dist), e -> e instanceof Enemy || MobUtil.isSeenAsEnemy(plant, e));
        plant.shouldHide(!list.isEmpty());
        if (plant.isHiding()) {
            plant.setTarget(null);
        }
    }
}
