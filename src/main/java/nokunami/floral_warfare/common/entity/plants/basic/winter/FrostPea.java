package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class FrostPea extends SnowPea {

    public FrostPea(EntityType<? extends SnowPea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.frostPea);
        setFrostWalker(5);
        setPeaType(-2);
    }

    @Override
    public void performAttack(double damage) {
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), 1F, damage);
        level().addFreshEntity(pea);
    }
}