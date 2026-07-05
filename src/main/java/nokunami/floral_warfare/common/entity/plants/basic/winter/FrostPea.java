package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.projectile.straight.FrozenPeaProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;

import static nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile.defaultPea;

public class FrostPea extends SnowPea {

    public FrostPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setFrostWalker(5);
        setPeaType(-2);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.frostPea, PacketCooldown.frostPea);
    }
}