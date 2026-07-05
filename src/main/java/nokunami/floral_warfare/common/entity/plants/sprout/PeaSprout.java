package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import java.util.ArrayList;
import java.util.List;

public class PeaSprout extends AbstractSprout {

    public PeaSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    @Override
    public List<EntityType<?>> getRandomPlant() {
//        return List.of(
//                FWEntityTypes.Plants.PEASHOOTER.get(),
//                FWEntityTypes.Plants.SNOW_PEA.get(),
//                FWEntityTypes.Plants.REPEATER.get()
//        );
        List<EntityType<?>> list = new ArrayList<>();
        var id = RegistryManager.ACTIVE.getRegistry(ForgeRegistries.Keys.ENTITY_TYPES).getEntries();
        id.forEach(e -> { if (e.getValue().is(FWEntityTypeTags.PEA_SPROUT_POOL)) list.add(e.getValue()); });
        return list;
    }
}
