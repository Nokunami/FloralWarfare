package nokunami.floral_warfare.common.entity.living.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class PeaSprout extends Sprout {

    public PeaSprout(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.PEASHOOTER.get(),
                FWEntityTypes.SNOWPEA.get(),
                FWEntityTypes.REPEATER.get(),
                FWEntityTypes.THREEPEATER.get(),
                FWEntityTypes.FIRE_PEA.get(),
                FWEntityTypes.ELECTRO_PEA.get()
        );
    }
}
