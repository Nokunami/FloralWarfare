package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantCombatMovementGoal;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.item.PlantCosmeticType;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractPeashooter extends AbstractRangedPlant {
    public static float bbWidth = 0.75F, bbHeight = 0.95F;
    public int peaType = 0;

    public AbstractPeashooter(EntityType<? extends AbstractPeashooter> type, Level level) { super(type, level); }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantAttackGoal<>(this));
        goalSelector.addGoal(1, new PlantCombatMovementGoal(this, 8));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.8F;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        return super.getDimensions(pose);
        float width = bbWidth;
        float height = bbHeight;
        if (isBaby()) {
            width = 0.45F;
            height = 0.8F;
        }
        height *= isOrderedToSit() ? 0.8F : 1;
        return EntityDimensions.scalable(width, height);
    }

    // ----- [ PEASHOOTER LOGIC ]

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
        PeaProjectile pea = PeaProjectile.instance(this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), 1, damage);
        level().addFreshEntity(pea);
    }

    @Override public boolean randomDelay() { return true; }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(27, 5, 5);
    }

    // ----- [ DATA ]

    public int getPeaType() { return peaType;}
    public void setPeaType(int peaType) { this.peaType = peaType; }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties().setCosmeticType(PlantCosmeticType.PEA_HEAD);
    }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 2, 3);
    }

    @Override public void syncedActions(int id) {
        blink(5);
        super.syncedActions(id);
    }

    // ----- [ CLIENT ]

    @Override
    public void playAttackSound() {
        SoundEvent shoot = FWSounds.THROW.get();
        if (getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
        if (getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
        playSound(shoot, 2.0F, (random.nextFloat() - random.nextFloat()) * 0.2F + 1);
    }
}