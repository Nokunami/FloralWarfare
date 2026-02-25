package nokunami.floral_warfare.common.entity.zombies.basic;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.BrainMuncherAttackGoal;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrowncoat;

public class Browncoat extends AbstractBrowncoat {

    public Browncoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public boolean canBeFlagHolder() {
        return true;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new BrainMuncherAttackGoal(this, 1, true));
    }
}
