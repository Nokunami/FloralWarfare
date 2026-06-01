package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class CoffeeBean extends BasePlant {
    public int briefExistence;

    public CoffeeBean(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        briefExistence = 80;
    }

    @Override
    public void tick() {
        super.tick();
//        if (this.canPerformActions())
//            --briefExistence;
//        if (briefExistence <= 0) {
//            List<AbstractPlant> list = this.level().getEntitiesOfClass(AbstractPlant.class, new AABB(this.blockPosition()).inflate(0, 1, 0), c -> c.canSleep && !c.isCaffeinated() && (c.getType().is(FWTags.SLEEPS_AT_DAY) || c.getType().is(FWTags.SLEEPS_AT_NIGHT)));
//            for (AbstractPlant target : list)
//                target.setCaffeinated(true);
//            this.discard();
//        }
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.coffeeBean, PacketCooldown.coffeeBean);
    }
}
