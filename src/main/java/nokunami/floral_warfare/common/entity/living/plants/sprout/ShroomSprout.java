package nokunami.floral_warfare.common.entity.living.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class ShroomSprout extends Sprout {

    public ShroomSprout(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.PUFF_SHROOM.get(),
                FWEntityTypes.SUN_SHROOM.get(),
                FWEntityTypes.FUME_SHROOM.get(),
                FWEntityTypes.SCAREDY_SHROOM.get(),
                FWEntityTypes.ICE_SHROOM.get(),
                FWEntityTypes.DOOM_SHROOM.get()
        );
    }
}
