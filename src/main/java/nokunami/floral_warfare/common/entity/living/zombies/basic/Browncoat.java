package nokunami.floral_warfare.common.entity.living.zombies.basic;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.BrainMuncherAttackGoal;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrownCoat;

public class Browncoat extends AbstractBrownCoat {

    public Browncoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new BrainMuncherAttackGoal(this, 1, true));
    }
}
