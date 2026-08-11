package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.BrainMuncherAttackGoal;

public class AbstractImp extends AbstractBrainMuncher {

    public AbstractImp(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.ATTACK_SPEED, 4)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new BrainMuncherAttackGoal(this, 1, true));
    }

    @Override public float popArmHealth() { return ((getMaxHealth() / 2) / 2) * 3; }
    @Override public float popHeadHealth() { return (getMaxHealth() / 2); }

    @Override
    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) {
    }

    @Override public SoundEvent getCelebrateSound() { return null; }
}