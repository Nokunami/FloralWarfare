package nokunami.floral_warfare.api;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public interface IPowerMint {

    TagKey<EntityType<?>> getPlantFamily();
}
