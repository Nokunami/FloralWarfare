package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import java.util.List;

public class FumeProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(FumeProjectile.class, EntityDataSerializers.INT);

    public FumeProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected FumeProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public FumeProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void sprayFume(AbstractPlant shooter, float velocity, double damage, int type) {
        this.setBaseDamage(damage);
        this.setPierceLevel(5);
        this.setup(type);
        this.shootStraightProjectile(shooter, velocity, 0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SPORE_TYPE, 0);
    }

    public void setup(int type) {
        this.setSporeType(type);
        this.setDamageSource(FWDamageTypes.FUME);
        if (this.getSporeType() >= 1) {
            this.setDamageSource(FWDamageTypes.AIL);
        }
    }

    public int getSporeType() {
        return this.entityData.get(SPORE_TYPE);
    }

    public void setSporeType(int type) {
        this.entityData.set(SPORE_TYPE, type);
    }


    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();
        double f0 = 8;
        double f1 = 16;

        if (this.tickCount >= 3) {
            for (int i = 0; i < 4; i++) {
                this.level().addParticle(FWParticles.SPORE_FUME.get(), this.getX() + -vec3.x / f0, this.getY() + -vec3.y / f0, this.getZ() + -vec3.z / f0, 0, 0, 0);
            }
            this.level().addParticle(FWParticles.SPORE_TRAIL_0.get(), this.getX() + -vec3.x / f1, this.getY() + -vec3.y / f1, this.getZ() + -vec3.z / f1, 0, 0, 0);
            this.level().addParticle(FWParticles.SPORE_TRAIL_1.get(), this.getX() + -vec3.x / f1, this.getY() + -vec3.y / f1, this.getZ() + -vec3.z / f1, 0, 0, 0);
        }

        setPos(position().add(getDeltaMovement().scale(0.75)));


        List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(1), c -> MobUtil.isSeenAsEnemy(this, c));
        for (Mob target : list) {
            if (tickCount % 10 == 0) {
                if (!ignoredEntities.contains(target.getId())) {
                    target.hurt(this.damageSources().source(FWDamageTypes.FILA, this), (float) (this.getBaseDamage() / 2));
                    target.invulnerableTime = 0;
                }
//                this.level().broadcastEntityEvent(this, (byte) 3);
            }
        }

        if (this.getOwner() != null && this.distanceTo(this.getOwner()) > 8)
            this.setHitTrigger(true);

        super.tick();
    }
}