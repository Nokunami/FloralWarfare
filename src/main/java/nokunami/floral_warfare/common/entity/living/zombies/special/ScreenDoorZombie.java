package nokunami.floral_warfare.common.entity.living.zombies.special;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractSpecialZombie;

public class ScreenDoorZombie extends AbstractSpecialZombie {

    public ScreenDoorZombie(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) {
    }
}
