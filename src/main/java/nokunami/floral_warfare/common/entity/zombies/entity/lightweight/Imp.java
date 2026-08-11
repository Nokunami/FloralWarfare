package nokunami.floral_warfare.common.entity.zombies.entity.lightweight;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractImp;

public class Imp extends AbstractImp {

    public Imp(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) { super(pEntityType, pLevel); }
}
