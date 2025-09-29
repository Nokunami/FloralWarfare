package nokunami.floral_warfare.common.entity.living.plants.ail;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractShootingShroom;
import nokunami.floral_warfare.common.entity.living.plants.AbstractShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.FumeProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

public class FumeShroom extends AbstractShootingShroom {

    public FumeShroom(EntityType<? extends AbstractShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.fumeShroom);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(g -> g instanceof PlantRangedAttackGoal<?>);
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
    }

    @Override
    public void performRangedAttack() {
        FumeProjectile fume = new FumeProjectile(FWEntityTypes.FUME.get(), this, this.level());
        fume.setKnockback(0);
        fume.setPierceLevel((byte) 0);
        fume.sprayFume(this, 1F, this.getAttributeValue(Attributes.ATTACK_DAMAGE), 0);
        this.level().addFreshEntity(fume);
        this.playSound(FWSounds.FUME_SHOOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}