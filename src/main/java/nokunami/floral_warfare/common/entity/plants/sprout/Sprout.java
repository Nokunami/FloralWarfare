package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class Sprout extends AbstractSprout {

    public Sprout(EntityType<? extends Sprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
            FWEntityTypes.SUNFLOWER.get(),
            FWEntityTypes.PEASHOOTER.get(),
            FWEntityTypes.CHERRY_BOMB.get(),
            FWEntityTypes.WALL_NUT.get(),
            FWEntityTypes.POTATO_MINE.get(),
            FWEntityTypes.SNOW_PEA.get(),
            FWEntityTypes.CHOMPER.get(),
            FWEntityTypes.REPEATER.get()
        );
    }
}
