package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.StrafeFromDangerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractPeashooter extends AbstractRangedPlant {
    public int peaType = 0;

    public AbstractPeashooter(EntityType<? extends AbstractPeashooter> type, Level level) {
        super(type, level);
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
        goalSelector.addGoal(1, new StrafeFromDangerGoal(this, 8));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 2, 3);
    }

    @Override public void syncedActions() { blink(5); }

    @Override
    public void playAttackSound() {
        SoundEvent shoot = FWSounds.THROW.get();
        if (getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
        if (getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
        playSound(shoot, 2.0F, (random.nextFloat() - random.nextFloat()) * 0.2F + 1);
    }

    @Override
    public void performAttack(double damage) {
        sendSyncedActionsEvent();
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), 1F, damage);
        level().addFreshEntity(pea);
    }

    @Override
    public void postAttack() {

    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(5);
    }

    public int getPeaType() { return peaType;}
    public void setPeaType(int peaType) { this.peaType = peaType; }
}