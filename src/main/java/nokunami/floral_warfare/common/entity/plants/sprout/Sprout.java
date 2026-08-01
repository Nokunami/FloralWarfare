package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class Sprout extends AbstractSprout {

    public Sprout(EntityType<? extends Sprout> type, Level level) { super(type, level); }

    @Override public Optional<EntityType<?>> getRandomPlant() { return SproutPoolList.getRandomNormal(getRandom()); }
}