package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;

public class FrostPea extends SnowPea {

    public FrostPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setFrostWalker(5);
        setPeaType(-2);
    }

    @Override
    public void performAction(double damage) {
        PeaProjectile pea = PeaProjectile.instance(this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), 1F, damage);
        level().addFreshEntity(pea);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.frostPea, PacketCooldown.frostPea);
    }
}