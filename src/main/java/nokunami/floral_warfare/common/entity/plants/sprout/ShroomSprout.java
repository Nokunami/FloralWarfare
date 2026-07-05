package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import java.util.ArrayList;
import java.util.List;

public class ShroomSprout extends AbstractSprout {

    public ShroomSprout(EntityType<? extends AbstractSprout> type, Level level) {
        super(type, level);
    }

    public List<EntityType<?>> getRandomPlant() {
//        return List.of(
//                FWEntityTypes.Plants.PUFF_SHROOM.get(),
//                FWEntityTypes.Plants.SUN_SHROOM.get(),
//                FWEntityTypes.Plants.FUME_SHROOM.get(),
//                FWEntityTypes.Plants.SCAREDY_SHROOM.get(),
//                FWEntityTypes.Plants.ICE_SHROOM.get(),
//                FWEntityTypes.Plants.DOOM_SHROOM.get()
//        );
        List<EntityType<?>> list = new ArrayList<>();
        var id = RegistryManager.ACTIVE.getRegistry(ForgeRegistries.Keys.ENTITY_TYPES).getEntries();
        id.forEach(e -> { if (e.getValue().is(FWEntityTypeTags.SHROOM_SPROUT_POOL)) list.add(e.getValue()); });
        return list;
    }
}
