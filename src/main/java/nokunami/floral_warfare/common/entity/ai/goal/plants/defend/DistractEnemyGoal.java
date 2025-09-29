package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

import java.util.List;

public class DistractEnemyGoal extends Goal {
    AbstractPlant plant;
    double scale;

    public DistractEnemyGoal(AbstractPlant plant, double scale) {
        this.plant = plant;
        this.scale = scale;
    }

    public DistractEnemyGoal(AbstractPlant plant) {
        this(plant, 2);
    }

    @Override
    public boolean canUse() {
        return plant.isPlantAlive();
    }

    @Override
    public void tick() {
        super.tick();

        List<Mob> list = plant.level().getEntitiesOfClass(Mob.class, new AABB(plant.blockPosition()).inflate(scale), c -> c.getTarget() instanceof AbstractPlant);
        for (Mob mob : list) {
            LivingEntity target = mob.getTarget();
            if (target != null && (target.getType().is(FWTags.WALL_NUT_PRIORITY_1) && MobUtil.percentHP(target, 0.25F)) && !target.getType().is(FWTags.WALL_NUT_PRIORITY_0)) {
                mob.setTarget(plant);
            }
        }
    }
}
