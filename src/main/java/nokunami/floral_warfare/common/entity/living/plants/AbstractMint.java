package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IPowerMint;

public class AbstractMint extends BasePlant implements IPowerMint {

    public AbstractMint(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

    @Override
    public TagKey<EntityType<?>> getPlantFamily() {
        return null;
    }
}