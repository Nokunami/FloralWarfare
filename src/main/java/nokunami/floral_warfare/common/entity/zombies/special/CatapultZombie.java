package nokunami.floral_warfare.common.entity.zombies.special;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.AbstractSpecialZombie;

public class CatapultZombie extends AbstractSpecialZombie {

    public CatapultZombie(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

}
