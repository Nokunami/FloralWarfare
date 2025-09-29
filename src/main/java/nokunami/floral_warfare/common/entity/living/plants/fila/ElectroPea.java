package nokunami.floral_warfare.common.entity.living.plants.fila;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.ElectroPeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class ElectroPea extends AbstractPeashooter {

    public ElectroPea(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.electroPea);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.removeAllGoals(g -> g instanceof PlantRangedAttackGoal);
        this.goalSelector.removeGoal(new PlantRangedAttackGoal<>(this));
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, 20, 35));
    }

    @Override
    public void performRangedAttack() {
        ElectroPeaProjectile pea = new ElectroPeaProjectile(FWEntityTypes.ELECTRO_PEA_PROJECTILE.get(), this, this.level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, 0, 0.45F, this.getAttributeValue(Attributes.ATTACK_DAMAGE));
        this.level().addFreshEntity(pea);
        this.playSound(FWSounds.THROW.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}
