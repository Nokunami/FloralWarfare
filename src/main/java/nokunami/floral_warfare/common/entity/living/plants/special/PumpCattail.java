package nokunami.floral_warfare.common.entity.living.plants.special;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.PumpkinBombProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class PumpCattail extends AbstractPlant implements IRangedAttacker {
    protected static final EntityDataAccessor<Boolean> MODE = SynchedEntityData.defineId(PumpCattail.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Integer> SHOOTING_INTERVAL = SynchedEntityData.defineId(PumpCattail.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> BOMB_AMOUNT = SynchedEntityData.defineId(PumpCattail.class, EntityDataSerializers.INT);
    private int animationDelay = 0;

    public PumpCattail(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(10);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.removeAllGoals(g -> g instanceof PlantDefendAttackGoal);
        this.goalSelector.addGoal(1, new PlantDefendAttackGoal(this, false));
        this.goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, 40, 40, false, 90, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 35)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(MODE, false);
        this.entityData.define(SHOOTING_INTERVAL, 5);
        this.entityData.define(BOMB_AMOUNT, 1);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("AttackMode", this.getMode());
        tag.putInt("ShootingInterval", this.getShootingInterval());
        tag.putInt("BombAmount", this.getShotAmount());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setMode(tag.getBoolean("AttackMode"));
        if (tag.contains("ShootingInterval"))
            this.setPeashootingInterval(tag.getInt("ShootingInterval"));
        if (tag.contains("BombAmount"))
            this.setShotAmount(tag.getInt("BombAmount"));
    }

    public boolean getMode() {
        return this.entityData.get(MODE);
    }

    public void setMode(boolean mode) {
        this.entityData.set(MODE, mode);
    }

    @Override
    public int getAnimationDelay() {
        return 10;
    }

    @Override
    public int getShootingInterval() {
        return this.entityData.get(SHOOTING_INTERVAL);
    }

    public void setPeashootingInterval(int interval) {
        this.entityData.set(SHOOTING_INTERVAL, interval);
    }

    @Override
    public int getShotAmount() {
        return this.entityData.get(BOMB_AMOUNT);
    }

    @Override
    public void setShotAmount(int amount) {
        this.entityData.set(BOMB_AMOUNT, amount);
    }

    @Override
    public int getDefaultShotAmount() {
        return 1;
    }

    @Override
    public void performRangedAttack() {
        PumpkinBombProjectile bomb = new PumpkinBombProjectile(FWEntityTypes.PUMPKIN_BOMB.get(), this, this.level());
        boolean targetHasAggro = this.getTarget() != null && this.getTarget() instanceof Mob mob && mob.getTarget() != null;

        bomb.setKnockback(0);
        bomb.setPierceLevel((byte) 0);

        double distance = 1;
        float speed = 0.036F;

        if (this.getTarget() != null) distance = this.distanceTo(this.getTarget());
//        if (distance > 17) speed = 0.04F;

        bomb.setWeight(Math.min(0.015 + (0.001 * distance), 0.05));
        /*if (targetHasAggro) bomb.shootStraightProjectile(this, 0.5F, 1);
        else*/ bomb.lobProjectile(this, 0.225F + speed * (float) (distance + distance/8), this.getAttributeValue(Attributes.ATTACK_DAMAGE), distance);
        this.level().addFreshEntity(bomb);
        this.playSound(FWSounds.THROW.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public void tick() {
        super.tick();
        if (animationDelay > 0) {
            --animationDelay;
            this.shouldPerformActions(false);
        }
        if (animationDelay == 1) this.shouldPerformActions(true);
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (!this.isPlantSleeping() && player.getItemInHand(hand).isEmpty() && this.animationDelay <= 0) {
            this.setMode(!this.getMode());
//            this.startActionAnim3Event(true);
            this.sendAnimEvent(3);
            this.animationDelay = 20;
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}
