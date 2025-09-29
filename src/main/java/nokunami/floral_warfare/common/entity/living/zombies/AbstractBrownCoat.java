package nokunami.floral_warfare.common.entity.living.zombies;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class AbstractBrownCoat extends AbstractBrainMuncher {

    public AbstractBrownCoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) {
    }
}
