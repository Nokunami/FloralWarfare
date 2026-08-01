package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class PeaSprout extends AbstractSprout {

    public PeaSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    @Override public Optional<EntityType<?>> getRandomPlant() { return SproutPoolList.getRandomPea(getRandom()); }
}
