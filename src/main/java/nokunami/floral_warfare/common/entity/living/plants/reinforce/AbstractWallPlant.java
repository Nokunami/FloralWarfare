package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class AbstractWallPlant extends AbstractPlant {

    public AbstractWallPlant(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new DistractEnemyGoal(this));
    }
}
