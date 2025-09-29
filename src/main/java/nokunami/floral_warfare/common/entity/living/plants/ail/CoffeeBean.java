package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.IWakeUpOthrPlants;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

import java.util.List;

public class CoffeeBean extends AbstractPlant implements IWakeUpOthrPlants {
    public int briefExistence;

    public CoffeeBean(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        briefExistence = 80;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.canPerformActions())
            --briefExistence;
        if (briefExistence <= 0) {
            List<AbstractPlant> list = this.level().getEntitiesOfClass(AbstractPlant.class, new AABB(this.blockPosition()).inflate(0, 1, 0), c -> c.canSleep && !c.isCaffeinated() && (c.getType().is(FWTags.SLEEPS_AT_DAY) || c.getType().is(FWTags.SLEEPS_AT_NIGHT)));
            for (AbstractPlant target : list)
                target.setCaffeinated(true);
            this.discard();
        }
    }
}
