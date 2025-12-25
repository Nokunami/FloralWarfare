package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.List;

public class DistractEnemyGoal extends Goal {
    BasePlant plant;
    double scale;

    public DistractEnemyGoal(BasePlant plant, double scale) {
        this.plant = plant;
        this.scale = scale;
    }

    public DistractEnemyGoal(BasePlant plant) {
        this(plant, 2);
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions();
    }

    @Override
    public void tick() {
        super.tick();

        List<LivingEntity> list = plant.level().getEntitiesOfClass(LivingEntity.class, new AABB(plant.blockPosition()).inflate(scale), MobUtil::isTargetingFriendly);
        for (LivingEntity entity : list) {
            if (entity instanceof Mob mob) {
                LivingEntity target = mob.getTarget();
                if (target != null /*&& (target.getType().is(FWTags.WALL_NUT_PRIORITY_1) && MobUtil.percentHP(target, 0.25F)) && !target.getType().is(FWTags.WALL_NUT_PRIORITY_0)*/) {
                    mob.setTarget(plant);
                }
            }
        }
    }
}
