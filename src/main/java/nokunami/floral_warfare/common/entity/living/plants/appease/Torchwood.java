package nokunami.floral_warfare.common.entity.living.plants.appease;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;

import java.util.List;

public class Torchwood extends AbstractPlant {
    private IntOpenHashSet piercingIgnoreEntityIds;

    public Torchwood(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.torchwood);
    }

    @Override
    public void tick() {
        super.tick();
        List<Projectile> list = level().getEntitiesOfClass(Projectile.class, this.getBoundingBox().inflate(10, 5, 10), c -> c instanceof PeaProjectile);
        if (!list.isEmpty()) {
            for (Entity entity : list) {
                entity.setRemainingFireTicks(10);
            }
        }
    }
}
