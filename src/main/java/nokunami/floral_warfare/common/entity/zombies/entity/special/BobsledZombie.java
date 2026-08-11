package nokunami.floral_warfare.common.entity.zombies.entity.special;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractSpecialZombie;

public class BobsledZombie extends AbstractSpecialZombie {

    public BobsledZombie(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

}
