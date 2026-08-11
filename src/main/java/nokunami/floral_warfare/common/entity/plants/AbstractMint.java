package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;

public class AbstractMint extends BasePlant/* implements IPowerMint*/ {

    public AbstractMint(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
    }

//    @Override
//    public TagKey<EntityType<?>> getPlantFamily() {
//        return null;
//    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo();
    }
}