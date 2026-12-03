package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class SunProducerGoal<T extends AbstractPlant & ISunProducer> extends AbstractActionGoal<T> {

    public SunProducerGoal(T actionPlant) { super(actionPlant); }

    @Override public boolean requiresUpdateEveryTick() { return entity.getActTick() <= entity.getStartAnimDelay(); }

    @Override public boolean defaultTickAction() { return !entity.pauseSunProduction() || isActionPerformed; }

    public Level level() { return entity.level(); }
}