package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IHidablePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.PuffSporeProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

public class ScaredyShroom extends AbstractRangedShroom implements IHidablePlant {
    private static final EntityDataAccessor<Boolean> HIDING = SynchedEntityData.defineId(ScaredyShroom.class, EntityDataSerializers.BOOLEAN);

    public ScaredyShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.scaredyShroom);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this, 2.5));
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

    @Override
    public EntityDimensions getDimensions(Pose pPose) {
        return super.getDimensions(pPose);
    }

    @Override
    public void attackingGoals() {
        if (!isHiding()) super.attackingGoals();
    }

    @Override
    public void targetingGoals() {
        if (!isHiding()) super.targetingGoals();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HIDING, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Hiding", isHiding());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        shouldHide(tag.getBoolean("Hiding"));
    }

    @Override
    public boolean canPerformActions() {
        return super.canPerformActions() && !isHiding();
    }

    @Override
    public void animationTick() {
        super.animationTick();
        actionAnim2.animateWhen(isHiding() && isPlantAlive(), tickCount);
        actionAnim3.animateWhen(!isHiding() && isPlantAlive(), tickCount);
    }

    @Override
    public void performAttack(double damage) {
        if (!isHiding()) {
            PuffSporeProjectile spore = new PuffSporeProjectile(FWEntityTypes.SPORE.get(), this, level());
            spore.setKnockback(0);
            spore.setPierceLevel((byte) 0);
            spore.shootSpore(this, 1F, getSporeType(), damage, -0.15);
            level().addFreshEntity(spore);
        }
    }

    @Override
    public void postAttack() {

    }

    @Override
    public ActionProperties actConfig() {
        return super.actConfig().animDelay(1);
    }

    @Override
    public double getAttackDamage() {
        double distDamageBonus = 0;
        if (getTarget() != null) distDamageBonus = Mth.clamp(getTarget().distanceTo(this) / 8, 0, 10);
        return super.getAttackDamage() + distDamageBonus;
    }

    @Override
    public void playAttackSound() {
        if (!isHiding()) super.playAttackSound();
    }

    @Override
    public boolean isHiding() {
        return entityData.get(HIDING);
    }

    @Override
    public void shouldHide(boolean hide) {
        entityData.set(HIDING, hide);
    }
}