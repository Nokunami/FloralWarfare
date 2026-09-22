package nokunami.floral_warfare.common.entity.zombies.entity.basic;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.zombieTypes.IZombotany;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrowncoat;

public abstract class AbstractZombotanyBrowncoat extends AbstractBrowncoat implements IZombotany {

    public AbstractZombotanyBrowncoat(EntityType<? extends AbstractZombotanyBrowncoat> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override public boolean canBeFlagHolder() { return true; }
}
