package nokunami.floral_warfare.common.entity.plants.sprout;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.data.sprout.SproutPool;
import nokunami.floral_warfare.data.sprout.SproutPoolLoader;

import java.util.Optional;

public class SproutPoolList {

    public static ResourceLocation NORMAL_SPROUT_POOL = FloralWarfare.fwId("normal_sprout_pool");
    public static ResourceLocation PEA_SPROUT_POOL = FloralWarfare.fwId("pea_sprout_pool");
    public static ResourceLocation SHROOM_SPROUT_POOL = FloralWarfare.fwId("shroom_sprout_pool");

    public static Optional<EntityType<?>> getRandomNormal(RandomSource random) { return getRandomPlant(NORMAL_SPROUT_POOL, random); }
    public static Optional<EntityType<?>> getRandomPea(RandomSource random) { return getRandomPlant(PEA_SPROUT_POOL, random); }
    public static Optional<EntityType<?>> getRandomShroom(RandomSource random) { return getRandomPlant(SHROOM_SPROUT_POOL, random); }

    public static Optional<EntityType<?>> getRandomPlant(ResourceLocation file, RandomSource random) {
//        SimpleWeightedRandomList.Builder<EntityType<?>> builder = SimpleWeightedRandomList.builder();
//
//        for (SproutPool pool : SproutPoolLoader.getPools()) {
//            if (!pool.getFile().equals(file)) continue;
//
//            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(pool.getId());
//
//            if (type == null) {
//                if (pool.isRequired()) {
//                    FloralWarfare.LOGGER.error(
//                            "Sprout pool file {} references required entity type {} which does not exist!",
//                            file, pool.getId()
//                    );
//                }
//                continue;
//            }
//
//            builder.add(type, (int) (pool.getWeight() * 100));
//        }
//
//        return builder.build().getRandomValue(random);
        SimpleWeightedRandomList.Builder<EntityType<?>> builder = SimpleWeightedRandomList.builder();

        for (SproutPool pool : SproutPoolLoader.getPools()) {
            if (!pool.getFile().equals(file)) continue;

            int scaledWeight = (int) (pool.getWeight() * 100);

            pool.getId().ifLeft(entityId -> {
                EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(entityId);
                if (type == null) {
                    if (pool.isRequired())
                        FloralWarfare.LOGGER.error("Sprout pool file {} references required entity type {} which does not exist!", file, entityId);
                    return;
                }
                builder.add(type, scaledWeight);
            }).ifRight(tagKey -> {
                var tag = ForgeRegistries.ENTITY_TYPES.tags().getTag(tagKey);
                if (tag.isEmpty()) {
                    if (pool.isRequired())
                        FloralWarfare.LOGGER.error("Sprout pool file {} references required tag {} which has no entries!", file, tagKey.location());
                    return;
                }
                for (EntityType<?> type : tag) {
                    builder.add(type, scaledWeight);
                }
            });
        }

        return builder.build().getRandomValue(random);
    }
}