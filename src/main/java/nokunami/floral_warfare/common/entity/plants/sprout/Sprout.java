package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import java.util.ArrayList;
import java.util.List;

public class Sprout extends AbstractSprout {

    public Sprout(EntityType<? extends Sprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
//        return List.of(
//            FWEntityTypes.Plants.SUNFLOWER.get(),
//            FWEntityTypes.Plants.PEASHOOTER.get(),
//            FWEntityTypes.Plants.CHERRY_BOMB.get(),
//            FWEntityTypes.Plants.WALL_NUT.get(),
//            FWEntityTypes.Plants.POTATO_MINE.get(),
//            FWEntityTypes.Plants.SNOW_PEA.get(),
//            FWEntityTypes.Plants.CHOMPER.get(),
//            FWEntityTypes.Plants.REPEATER.get()
//        );
        List<EntityType<?>> list = new ArrayList<>();
        var id = RegistryManager.ACTIVE.getRegistry(ForgeRegistries.Keys.ENTITY_TYPES).getEntries();
        id.forEach(e -> { if (e.getValue().is(FWEntityTypeTags.NORMAL_SPROUT_POOL)) list.add(e.getValue()); });
        return list;
    }
}