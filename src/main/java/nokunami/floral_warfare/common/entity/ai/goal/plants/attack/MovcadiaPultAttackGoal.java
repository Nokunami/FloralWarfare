package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.special.MovcadiaPult;

public class MovcadiaPultAttackGoal extends Goal {
    private final MovcadiaPult pult;

    public MovcadiaPultAttackGoal(MovcadiaPult pult) {
        this.pult = pult;
    }

    @Override
    public boolean canUse() {
        return pult.isPlantAlive() && !pult.isPlantSleeping();
    }

    @Override
    public boolean canContinueToUse() {
        return pult.getTotalBerries() > 0 && super.canContinueToUse();
    }

    private void lobDebuff() {
        if (pult.getDebuffBerries() > 0) {
            pult.setDebuffBerries(pult.getDebuffBerries() - 1);
        }
    }

    private void lobBuff() {
        if (pult.getBuffBerries() > 0) {
            pult.setBuffBerries(pult.getBuffBerries() - 1);
        }
    }

    private void lobNormal() {
        if (pult.getNormalBerries() > 0) {
            pult.setNormalBerries(pult.getNormalBerries() - 1);
        }
    }

    @Override
    public void tick() {
        super.tick();
    }
}
