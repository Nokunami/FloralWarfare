package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;

public class TallNut extends AbstractWallPlant {

    public TallNut(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.tallNut);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 200)
                ;
    }
}
