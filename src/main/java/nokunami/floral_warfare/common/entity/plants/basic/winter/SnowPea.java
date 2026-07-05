package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.straight.FrozenPeaProjectile;

public class SnowPea extends AbstractPeashooter {

    public SnowPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setFrostWalker(2);
        setPeaType(-1);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.snowPea, PacketCooldown.snowPea)
                .visuallyShake(false);
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
        FrozenPeaProjectile.defaultPea(this, level(), damage);
    }
}
