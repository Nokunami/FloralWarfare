package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class SunRequestGoal<T extends AbstractPlant & ISolarPower> extends Goal {
    T plant;
    boolean type;

    public SunRequestGoal(T abstractPlant, boolean receiver) {
        plant = abstractPlant;
        type = receiver;
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions() && (type ? plant.requestForSun() : plant.getSolarBank() > 0);
    }
}
