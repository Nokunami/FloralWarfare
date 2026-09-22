package nokunami.floral_warfare.common.entity.projectile.special;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import javax.annotation.Nullable;
import java.util.function.Consumer;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SolarPeaProjectile extends AbstractPlantProjectile {

    public SolarPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

//    public static SolarPeaProjectile instance(LivingEntity pShooter, Level level) {
//        SolarPeaProjectile projectile = new SolarPeaProjectile(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), level);
//        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
//        projectile.setOwner(pShooter);
////        projectile.setDamageType(FWDamageTypes.PLANT_SMITE);
//        return projectile;
//    }

//    public void shootPea(BasePlant pShooter, boolean lobbingMode, float velocity, double damage, double dist, LivingEntity target) {
//        setBaseDamage(damage * (lobbingMode ? 0.85 : 1));
//        setNoGravity(!lobbingMode);
////        if (lobbingMode) lobProjectile(pShooter, velocity, damage, dist, target);
////        else shootStraightProjectile(pShooter, velocity, -0.2);
//    }

//    public static void defaultPea(SolarPea plant, Level level, double damage, boolean lobbing, double dist) {
//        defaultPea(plant, level, damage, lobbing, dist, plant.getTarget());
//    }
//    public static void defaultPea(SolarPea plant, Level level, double damage, boolean lobbing, double dist, LivingEntity target) {
//        SolarPeaProjectile pea = SolarPeaProjectile.instance(plant, level);
//        pea.shootPea(plant, lobbing, 1, damage, dist, target);
//        pea.addProjectileToLevel();
//    }

    public static void defaultPea(AbstractPlant plant, Level level, double damage) {
        defaultPea(plant, level, damage, plant.getTarget());
    }
    public static void defaultPea(AbstractPlant plant, Level level, double damage, LivingEntity target) {
        var pea = new SolarPeaProjectile(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), level);
        pea.setup(plant, damage, plant.getEyePosition());
        boolean lob = false;
        if (plant instanceof SolarPea solarPea)
            lob  = solarPea.isLobbingMode();
        if (!lob) pea.shootStraightProjectile(plant, 1, 0);
        else pea.lobProjectile(plant, 1, target);
        pea.addProjectileToLevel();
    }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        if (owner instanceof SolarPea pea) {
            setBaseDamage(damage * (pea.isLobbingMode() ? 0.85 : 1));
            setNoGravity(!pea.isLobbingMode());
        }
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(FWDamageTypes.PLANT_SMITE)
                ;
    }

    @Override protected ParticleOptions getImpactParticle() { return FWParticles.PRODUCE_SUN.get(); }
}