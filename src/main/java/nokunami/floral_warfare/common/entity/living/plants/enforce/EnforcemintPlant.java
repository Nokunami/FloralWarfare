package nokunami.floral_warfare.common.entity.living.plants.enforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public abstract class EnforcemintPlant extends AbstractPlant {

    public EnforcemintPlant(EntityType<? extends EnforcemintPlant> type, Level level) {
        super(type, level);
    }
}
