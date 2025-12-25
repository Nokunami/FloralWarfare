package nokunami.floral_warfare.common.entity.living.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class SunSprout extends Sprout {

    public SunSprout(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.SUNFLOWER.get(),
                FWEntityTypes.SUN_SHROOM.get()
        );
    }
}
