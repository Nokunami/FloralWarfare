package nokunami.floral_warfare.common.entity.plants.special;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.ScatterPumpkinBombProjectile;
import nokunami.floral_warfare.common.entity.projectile.ScatterPumpkinSeedProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class ScatterTail extends AbstractRangedPlant {
    protected static final EntityDataAccessor<Boolean> MODE = SynchedEntityData.defineId(ScatterTail.class, EntityDataSerializers.BOOLEAN);
    private int animationDelay = 0;

    public ScatterTail(EntityType<? extends ScatterTail> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.scatterTail);
    }

    @Override
    public void targetingGoals() {
        super.targetingGoals();
        goalSelector.addGoal(2, new PlantDefendAttackGoal(this, false));
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, false, 90, true, getFollowRange(), getFollowRange()));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 48)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MODE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("AttackMode", getMode());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMode(tag.getBoolean("AttackMode"));
    }

    public boolean getMode() {
        return entityData.get(MODE);
    }

    public void setMode(boolean mode) {
        entityData.set(MODE, mode);
    }

    @Override
    public ActionProperties actConfig() {
//        return new ActionProperties(new ActionProperties.builder().animDelay(20).actionDelay(40));
        return new ActionProperties().animDelay(20).actionDelay(40);
    }

    @Override
    public void performAttack(double damage) {
        ScatterPumpkinBombProjectile bomb = new ScatterPumpkinBombProjectile(FWEntityTypes.SCATTER_PUMPKIN_BOMB.get(), this, level());
        boolean targetHasAggro = getTarget() != null && getTarget() instanceof Mob mob && mob.getTarget() != null;

        bomb.setKnockback(0);
        bomb.setPierceLevel((byte) 0);

        double distance = 1;
        float speed = 0.036F;

        if (getTarget() != null) distance = distanceTo(getTarget());
//        if (distance > 17) speed = 0.04F;

//        bomb.setWeight(Math.min(0.015 + (0.001 * distance), 0.05));
        /*if (targetHasAggro) bomb.shootStraightProjectile(this, 0.5F, 1);
        else*/
//        bomb.lobProjectile(this, 0.225F + speed * (float) (distance + distance/8), getAttributeValue(Attributes.ATTACK_DAMAGE), distance);
        bomb.shootStraightProjectile(this, 0.25F, 1);
        level().addFreshEntity(bomb);
    }

    @Override
    public void postAttack() {

    }

    public void shotPumpKatSeeds(ScatterPumpkinBombProjectile bomb, float velocity, double xOffset, double yOffset) {
        ScatterPumpkinSeedProjectile seed = new ScatterPumpkinSeedProjectile(FWEntityTypes.SCATTER_PUMPKAT_SEED.get(), this, level());
        Vec3 eyePos = bomb.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation((float) (bomb.getXRot() + xOffset), (float) (bomb.getYRot() + yOffset)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);
        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.5));
        seed.setSplashRadius(0.25);
        seed.setWeight(0.05);
        seed.projectileSetup(getAttackDamage() * 4);

        float pX = (float) (bomb.getViewXRot(tickCount) + xOffset);
        float pY = (float) (bomb.getViewYRot(tickCount) + yOffset);
        float pZ = 0;
        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        seed.shoot(f, f1, f2, velocity, 1);
        Vec3 vec3 = seed.getDeltaMovement();
        seed.setDeltaMovement(seed.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        seed.setPos(pos.x(), pos.y(), pos.z());
        seed.setXRot(pX);
        seed.setYRot(pY);
        level().addFreshEntity(seed);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public void tick() {
        super.tick();
//        if (animationDelay > 0) {
//            --animationDelay;
//            shouldPerformActions(false);
//        }
//        if (animationDelay == 1) shouldPerformActions(true);
    }

    @Override
    public boolean canPerformActions() {
        return animationDelay <= 0 && super.canPerformActions();
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (!isSleeping() && player.getItemInHand(hand).isEmpty() && animationDelay <= 0 && player.isSecondaryUseActive()) {
            setMode(!getMode());
            sendAnimEvent(3);
            animationDelay = 20;
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}