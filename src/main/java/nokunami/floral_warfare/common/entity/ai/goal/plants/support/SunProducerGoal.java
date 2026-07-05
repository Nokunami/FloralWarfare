package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.ai.goal.plants.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class SunProducerGoal<T extends AbstractPlant & ISunProducer> extends AbstractActionGoal<T> {
    public LivingEntity target;

    public SunProducerGoal(T actionPlant) { super(actionPlant); }

    @Override
    public void tick() {
        super.tick();
        target = plant.getSunTarget();
        if (target != null) {
            setLookAtEntity(target);
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return plant.getActTick() <= plant.getStartAnimDelay(); }

    @Override
    protected void performAction() {
        if (level().isNight()) plant.getBank().addSolarBank(-1);
        super.performAction();
    }

    @Override public boolean shouldTickAction() { return !plant.pauseSunProduction() || isActionPerformed; }

    public void setLookAtEntity(LivingEntity entity) { plant.getLookControl().setLookAt(entity); }
    public Level level() { return plant.level(); }
}