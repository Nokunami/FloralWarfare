package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class PeaSprout extends AbstractSprout {

    public PeaSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    @Override
    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.PEASHOOTER.get(),
                FWEntityTypes.SNOW_PEA.get(),
                FWEntityTypes.REPEATER.get()
        );
    }
}
