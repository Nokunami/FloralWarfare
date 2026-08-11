package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.UseShieldGoal;

public class AbstractBrowncoat extends AbstractBrainMuncher {

    public AbstractBrowncoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void attackingGoals() {
        super.attackingGoals();
        goalSelector.addGoal(1, new UseShieldGoal<>(this));
    }
}