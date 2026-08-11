package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class SunProducerGoal<T extends AbstractPlant & ISunProducer> extends AbstractActionGoal<T> {
    public LivingEntity target;

    public SunProducerGoal(T actionPlant) { super(actionPlant); }

    @Override
    public void tick() {
        super.tick();
//        target = entity.getSunTarget();
        target = entity.getAllyTarget();
        if (target != null) {
            setLookAtEntity(target);
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return entity.getActTick() <= entity.getStartAnimDelay(); }

    @Override
    protected void performAction() {
        if (level().isNight()) entity.getBank().addSolarBank(-1);
        super.performAction();
    }

    @Override public boolean defaultTickAction() { return !entity.pauseSunProduction() || isActionPerformed; }

    public void setLookAtEntity(LivingEntity entity) { this.entity.getLookControl().setLookAt(entity); }
    public Level level() { return entity.level(); }
}