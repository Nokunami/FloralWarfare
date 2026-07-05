package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.PuffSporeProjectile;
import org.jetbrains.annotations.NotNull;

public class ScaredyShroom extends AbstractRangedShroom implements IHidablePlant {

    public ScaredyShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28)
                ;
    }

    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) { return super.getDimensions(pose); }

    @Override public void attackingGoals() { if (!getHidingCap().isHiding()) super.attackingGoals(); }
    @Override public void targetingGoals() { if (!getHidingCap().isHiding()) super.targetingGoals(); }

    @Override public PlantHiding getHidingCap() { return PlantHiding.instance(this); }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.scaredyShroom, PacketCooldown.scaredyShroom);
    }

    @Override
    public void performAction(double damage) {
        if (!getHidingCap().isHiding()) {
            PuffSporeProjectile spore = PuffSporeProjectile.instance(this, level(), true);
            spore.setKnockback(0);
            spore.setPierceLevel((byte) 0);
            spore.shootSpore(this, 1F, getSporeType(), damage, -0.15);
            level().addFreshEntity(spore);
        }
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .predicate(plant -> super.actConfig().goalPredicate().test(plant) && !getHidingCap().isHiding())
                .action(27, 8, 7)
                ;
    }

//    @Override public boolean canUseActionGoal(Entity target) { return !getHidingCap().isHiding() && super.canUseActionGoal(target); }

//    @Override
//    public double getAttackDamage() {
//        double distDamageBonus = 0;
//        if (getTarget() != null) distDamageBonus = Mth.clamp(getTarget().distanceTo(this) / 8, 0, 10);
//        return super.getAttackDamage() + distDamageBonus;
//    }
}