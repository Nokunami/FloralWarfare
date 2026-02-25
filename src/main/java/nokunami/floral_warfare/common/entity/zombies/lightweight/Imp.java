package nokunami.floral_warfare.common.entity.zombies.lightweight;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.AbstractImp;

public class Imp extends AbstractImp {

    public Imp(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }
}
