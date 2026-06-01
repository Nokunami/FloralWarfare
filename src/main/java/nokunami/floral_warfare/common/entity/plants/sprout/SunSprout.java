package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class SunSprout extends AbstractSprout {

    public SunSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.Plants.SUNFLOWER.get(),
                FWEntityTypes.Plants.SUN_SHROOM.get()
        );
    }
}
