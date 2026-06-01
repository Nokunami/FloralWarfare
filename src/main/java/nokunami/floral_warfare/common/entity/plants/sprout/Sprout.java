package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.ArrayList;
import java.util.List;

public class Sprout extends AbstractSprout {
    private final List<EntityType<?>> list = new ArrayList<>();

    public Sprout(EntityType<? extends Sprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
        return List.of(
            FWEntityTypes.Plants.SUNFLOWER.get(),
            FWEntityTypes.Plants.PEASHOOTER.get(),
            FWEntityTypes.Plants.CHERRY_BOMB.get(),
            FWEntityTypes.Plants.WALL_NUT.get(),
            FWEntityTypes.Plants.POTATO_MINE.get(),
            FWEntityTypes.Plants.SNOW_PEA.get(),
            FWEntityTypes.Plants.CHOMPER.get(),
            FWEntityTypes.Plants.REPEATER.get()
        );

//        var id = RegistryManager.ACTIVE.getRegistry(ForgeRegistries.Keys.ENTITY_TYPES).getEntries();
//        var stream1 = id.stream().filter(i -> i.getValue().is(FWEntityTypeTags.NORMAL_SPROUT_POOL)).findAny();
////        stream1.ifPresent(resourceKeyEntityTypeEntry -> list.add(resourceKeyEntityTypeEntry.getValue()));
//        stream1.stream().forEach(e -> list.add(e.getValue()));
//        if (list.isEmpty()) list.add(FWEntityTypes.SUNFLOWER.get());
//        return list;
    }
}