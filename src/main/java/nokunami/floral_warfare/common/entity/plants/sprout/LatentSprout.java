package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.List;

public class LatentSprout extends AbstractSprout {

    public LatentSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
                FWEntityTypes.SPROUT.get(),
                FWEntityTypes.PEA_SPROUT.get(),
                FWEntityTypes.SUN_SPROUT.get(),
                FWEntityTypes.SNOW_PEA.get(),
                FWEntityTypes.PLANTERN.get(),
                FWEntityTypes.CATTAIL.get(),
                FWEntityTypes.EXPLODE_O_NUT.get(),
                FWEntityTypes.FIRE_PEA.get(),
                FWEntityTypes.ELECTRO_PEA.get(),
                FWEntityTypes.SCATTER_TAIL.get(),
                FWEntityTypes.CURENDULA.get(),
                FWEntityTypes.FROST_PEA.get(),
                FWEntityTypes.AMPLIFLOWER.get(),
                FWEntityTypes.SOLAR_PEA.get()
                );
    }
}
