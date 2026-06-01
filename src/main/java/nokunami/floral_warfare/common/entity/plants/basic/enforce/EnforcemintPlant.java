package nokunami.floral_warfare.common.entity.plants.basic.enforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.abstracts.ActionPerformingPlant;

public abstract class EnforcemintPlant extends ActionPerformingPlant {

    public EnforcemintPlant(EntityType<? extends EnforcemintPlant> type, Level level) { super(type, level); }
}
