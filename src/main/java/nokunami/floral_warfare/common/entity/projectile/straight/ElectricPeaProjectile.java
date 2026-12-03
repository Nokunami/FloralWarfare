package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.client.IArcInfo;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.client.render.entity.layers.ElectricArcLayer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

import static nokunami.floral_warfare.common.entity.misc.ChainInstance.chainLightning;

public class ElectricPeaProjectile extends AbstractPlantProjectile implements IArcInfo {
    private static final EntityDataAccessor<Integer> POWER = SynchedEntityData.defineId(ElectricPeaProjectile.class, EntityDataSerializers.INT);

    public ElectricPeaProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static void defaultPea(AbstractPlant plant, Level level, double damage) {
        var pea = new ElectricPeaProjectile(FWEntityTypes.Projectiles.ELECTRIC_PEA_PROJECTILE.get(), level);
        pea.setup(plant, damage, plant.getEyePosition());
        pea.shootStraightProjectile(plant, 0.25F, 0);
        pea.addProjectileToLevel();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(POWER, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", getElectricPower());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setElectricPower(tag.getInt("PeaType"));
    }

    public int getElectricPower() { return entityData.get(POWER); }
    public void setElectricPower(int type) { entityData.set(POWER, type); }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        setPierceLevel(500);
        if (owner instanceof ElectroPea pea) {
            setElectricPower(Math.round(((float) pea.getExp() / pea.getMaxLevel()) * 2));
        }
        setBonusDamage(getElectricPower());
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDrag(1)
                .setWaterInertia(1)
                .setDamageType(FWDamageTypes.PLANT_ELECTRIC)
                ;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        double f = 8;

        if (tickCount >= 3)
            level().addParticle(getImpactParticle(),
                        getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        if (tickCount % 10 == 0) {
            chainLightning(this, level(), position())
                    .setDamage(getFinalDamage())
                    .setRadius(6)
                    .setChainLimit(6)
                    .setBranchLimit(6)
                    .setDamageType(getDamageType())
                    .setFilter(e -> TargetUtil.isSeenAsEnemyByPlant(getOwner(), e))
                    .spawn();
        }
        super.tick();
    }

    @Override protected ParticleOptions getImpactParticle() { return ParticleTypes.ELECTRIC_SPARK; }

    @Override protected void onHitBlock(@NotNull BlockHitResult result) { }

    @Override
    public ElectricArcLayer.ArcInfo arcInfo() {
        return new ElectricArcLayer.ArcInfo(POVHitResult(2.5).getLocation())
                .shouldRender(level().getBlockState(POVHitResult(2.5).getBlockPos()).isSolid());
    }

    public BlockHitResult POVHitResult(double range) {
        float f = 90;
        float f1 = 0;
        Vec3 vec3 = position();
        float f2 = Mth.cos(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f3 = Mth.sin(-f1 * ((float)Math.PI / 180F) - (float)Math.PI);
        float f4 = -Mth.cos(-f * ((float)Math.PI / 180F));
        float f5 = Mth.sin(-f * ((float)Math.PI / 180F));
        float f6 = f3 * f4;
        float f7 = f2 * f4;
        Vec3 vec31 = vec3.add((double) f6 * range, (double) f5 * range, (double) f7 * range);
        return level().clip(new ClipContext(vec3, vec31, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, this));
    }
}