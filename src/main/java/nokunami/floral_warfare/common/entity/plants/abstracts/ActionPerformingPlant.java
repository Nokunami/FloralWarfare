package nokunami.floral_warfare.common.entity.plants.abstracts;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public abstract class ActionPerformingPlant extends BasePlant implements IPlantAction {

    public ActionPerformingPlant(EntityType<? extends ActionPerformingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public void preAction() { broadcastAnimEvent(1, false); }

    @Override
    public void performAction(double damage) {

    }

    @Override
    public void postActionTick() {

    }

    @Override
    public void invalidateAction() {

    }

    @Override
    public void startAction() {
        double baseValue = getActionSpeed();
        float randomValue = Mth.randomBetweenInclusive(random, getStartAnimDelay(), getDefaultDelay());
//        setActTick((int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(getRandom().nextInt()), getMinActionDelay(), getMaxActionDelay())/baseValue, 2));
        setActTick(Mth.clamp(randomValue, getStartAnimDelay(), getDefaultDelay()));
    }
}