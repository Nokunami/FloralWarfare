package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class LatentSprout extends AbstractSprout {

    public LatentSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    public Optional<EntityType<?>> getRandomPlant() {
//        return List.of(
//                FWEntityTypes.Plants.SPROUT.get(),
//                FWEntityTypes.Plants.PEA_SPROUT.get(),
//                FWEntityTypes.Plants.SUN_SPROUT.get(),
//                FWEntityTypes.Plants.SNOW_PEA.get(),
//                FWEntityTypes.Plants.PLANTERN.get(),
//                FWEntityTypes.Plants.CATTAIL.get(),
//                FWEntityTypes.Plants.EXPLODE_O_NUT.get(),
//                FWEntityTypes.Plants.FIRE_PEA.get(),
//                FWEntityTypes.Plants.ELECTRO_PEA.get(),
//                FWEntityTypes.Plants.SCATTER_TAIL.get(),
//                FWEntityTypes.Plants.CURENDULA.get(),
//                FWEntityTypes.Plants.FROST_PEA.get(),
//                FWEntityTypes.Plants.AMPLIFLOWER.get(),
//                FWEntityTypes.Plants.SOLAR_PEA.get()
//                );
        return Optional.empty();
    }
}
