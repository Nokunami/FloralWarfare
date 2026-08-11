package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class AbstractSpecialZombie extends AbstractBrainMuncher {

    public AbstractSpecialZombie(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) {
    }

    @Override
    public SoundEvent getCelebrateSound() {
        return null;
    }
}
