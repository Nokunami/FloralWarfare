package nokunami.floral_warfare.common.entity.zombies;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class AbstractBrowncoat extends AbstractBrainMuncher {

    public AbstractBrowncoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) {
    }

    @Override public SoundEvent getCelebrateSound() {
        return SoundEvents.FIREWORK_ROCKET_BLAST;
    }
}
