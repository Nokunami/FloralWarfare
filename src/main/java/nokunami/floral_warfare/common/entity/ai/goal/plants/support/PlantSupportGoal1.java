package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.entity.ai.goal.plants.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class PlantSupportGoal1<T extends AbstractPlant & ISupportPlant> extends AbstractActionGoal<T> {
    public LivingEntity target;

    public PlantSupportGoal1(T actionPlant) { super(actionPlant); }

    @Override
    public void tick() {
        super.tick();
        target = plant.getSupportTarget();
        if (target != null) {
            setLookAtEntity(target);
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return plant.getSupportTarget() != null; }

//    @Override
//    protected void performAction() {
//        super.performAction();
//    }

    @Override public boolean shouldTickAction() { return isActionPerformed || super.shouldTickAction(); }

    public void setLookAtEntity(LivingEntity entity) { plant.getLookControl().setLookAt(entity); }
    public Level level() { return plant.level(); }
}