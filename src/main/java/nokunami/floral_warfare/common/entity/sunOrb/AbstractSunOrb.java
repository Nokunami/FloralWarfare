package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Predicate;

public class AbstractSunOrb extends Entity {
    protected static final int LIFETIME = 200;
    protected static final int ENTITY_SCAN_PERIOD = 20;
    protected static final int MAX_FOLLOW_DIST = 16;
    protected int age;
    protected int health = 5;
    public int value;
    protected int count = 1;
    protected LivingEntity followingEntity;

    public AbstractSunOrb(EntityType<? extends AbstractSunOrb> type, Level level) {
        super(type, level);
    }

    @Override
    protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

    @Override
    protected void defineSynchedData() { }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        tag.putShort("Health", (short) health);
        tag.putShort("Age", (short) age);
        tag.putShort("Value", (short) value);
        tag.putInt("Count", count);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        health = tag.getShort("Health");
        age = tag.getShort("Age");
        value = tag.getShort("Value");
        count = Math.max(tag.getInt("Count"), 1);
    }

    @Override
    public void tick() {
        super.tick();
        movementPhysics();

        if (tickCount % ENTITY_SCAN_PERIOD == 1) scanForEntities();
        if (followingEntity != null && (followingEntity.isSpectator() || followingEntity.isDeadOrDying())) followingEntity = null;

        despawnTick();
    }

    protected void movementPhysics() {
        xo = getX();
        yo = getY();
        zo = getZ();
        setDeltaMovement(getDeltaMovement().add(0.0D, -0.03D, 0.0D));

        if (!level().noCollision(getBoundingBox())) {
            moveTowardsClosestSpace(getX(), (getBoundingBox().minY + getBoundingBox().maxY) / 2.0D, getZ());
        }

        if (followingEntity != null) {
            Vec3 vec3 = new Vec3(followingEntity.getX() - getX(), followingEntity.getY() + (double)followingEntity.getEyeHeight() / 2.0D - getY(), followingEntity.getZ() - getZ());
            double d0 = vec3.lengthSqr();
            if (d0 < 64.0D) {
                double d1 = 1.0D - Math.sqrt(d0) / MAX_FOLLOW_DIST;
                setDeltaMovement(getDeltaMovement().add(vec3.normalize().scale(d1 * d1 * 0.1D)));
            }
        }

        move(MoverType.SELF, getDeltaMovement());
        float f = 0.99F;
        if (onGround()) {
            BlockPos pos = getBlockPosBelowThatAffectsMyMovement();
            f = level().getBlockState(pos).getFriction(level(), pos, this) * /*0.98F*/ 0.25F;
        }

        setDeltaMovement(getDeltaMovement().multiply(f, 0.99D, f));
        if (onGround()) setDeltaMovement(getDeltaMovement().multiply(1.0D, -0.95D, 1.0D));
    }

    protected void despawnTick() {
        ++age;
        if (age >= LIFETIME) discard();
    }

    protected @NotNull BlockPos getBlockPosBelowThatAffectsMyMovement() {
        return getOnPos(/*0.999999F*/ 0.5F);
    }

    protected void scanForEntities() { }

    public BasePlant getNearestPlant(Entity entity, double dist) {
        List<BasePlant> plantList = level().getEntitiesOfClass(BasePlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST));
        BasePlant plant = null;
        double d0 = -1.0D;
        Predicate<LivingEntity> predicate = MobUtil::isEntityHurt;
        for(BasePlant abstractPlant : plantList) {
            if (predicate.test(abstractPlant)) {
                double d1 = abstractPlant.distanceToSqr(entity.getX(), entity.getY(), entity.getZ());
                if ((dist < 0.0D || d1 < dist * dist) && (d0 == -1.0D || d1 < d0)) {
                    d0 = d1;
                    plant = abstractPlant;
                }
            }
        }
        return plant;
    }

    @Override protected void doWaterSplashEffect() { }

    @Override public boolean hurt(@NotNull DamageSource source, float pAmount) { return false; }

    public void plantTouch(@NotNull BasePlant plant) { }

    public int getValue() { return value; }

    @Override public boolean isAttackable() { return false; }

    @Override public @NotNull SoundSource getSoundSource() { return SoundSource.AMBIENT; }

    public boolean shouldGravitateTowardsPlants() { return false; }
}
