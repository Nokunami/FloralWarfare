package nokunami.floral_warfare.api;

import net.minecraft.world.entity.ai.attributes.Attributes;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public interface IPeashooter {

    int getPeaType();

    default void shootPea(AbstractPlant plant) {
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), plant, plant.level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(plant, this.getPeaType(), 1F, plant.getAttributeValue(Attributes.ATTACK_DAMAGE));
        plant.level().addFreshEntity(pea);
    }
}
