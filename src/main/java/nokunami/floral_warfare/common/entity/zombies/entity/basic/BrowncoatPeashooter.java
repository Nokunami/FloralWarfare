package nokunami.floral_warfare.common.entity.zombies.entity.basic;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrowncoat;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class BrowncoatPeashooter extends AbstractZombotanyBrowncoat {

    public BrowncoatPeashooter(EntityType<? extends AbstractZombotanyBrowncoat> type, Level level) {
        super(type, level);
    }

    @Override public boolean canBeFlagHolder() { return true; }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    @Override public EntityType<?> getPlantType() { return FWEntityTypes.Plants.PEASHOOTER.get(); }
}
