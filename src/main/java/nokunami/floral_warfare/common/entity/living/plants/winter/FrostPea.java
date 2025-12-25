package nokunami.floral_warfare.common.entity.living.plants.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;

public class FrostPea extends Snowpea {

    public FrostPea(EntityType<? extends Snowpea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.frostPea);
        setFrostWalker(5);
        setPeaType(-2);
    }

    @Override
    public void performRangedAttack(double damage) {
        super.performRangedAttack(damage);
    }
}