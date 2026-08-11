package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.straight.FlamedPeaProjectile;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class FirePea extends AbstractPeashooter {

    public FirePea(EntityType<? extends FirePea> type, Level level) {
        super(type, level);
        setWateringAnim();
        setPeaType(2);
    }

//    @Override
//    public void tick() {
//        super.tick();
//        brightnessLayerO = brightnessLayer;

//        if (isPlantAlive() && !isWet() && brightnessLayer != 1) {
//            brightnessLayer = 1;
//        } else if (!isPlantAlive()) {
//            float f = isPlantAlive() ? 1 : -1;
//            brightnessLayer = Mth.clamp(brightnessLayer + (f / 20), 0, 1);
//        } else if (isWet() && brightnessLayer != 0) {
//            brightnessLayer = 0;
//        }
//    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        if (isPlantAlive() && !isWet() && getBrightness() != 1) {
            setBrightness(1);
        } else if (!isPlantAlive()) {
            float f = isPlantAlive() ? 1 : -1;
            setBrightness(Mth.clamp(getBrightness() + (f / 20), 0, 1));
        } else if (isWet() && getBrightness() != 0) {
            setBrightness(0);
        }
    }

    @Override
    public void playHydrateSound() {
        setPeaType(1);
//        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.CAMPFIRE_COSY_SMOKE, this, UniformInt.of(5, 20), 0, 1.2);
        particleUtil(level(), ParticleTypes.CAMPFIRE_COSY_SMOKE, position()).spread(false, this, UniformInt.of(3, 10), 0, 1.2);
        playSound(SoundEvents.FIRE_EXTINGUISH);
    }

    @Override
    public void playDehydrateSound() {
        setPeaType(2);
//        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(5, 5), 0.55, 1);
        particleUtil(level(), ParticleTypes.FLAME, position()).spread(false, this, UniformInt.of(3, 5), 0.55, 1);
        playSound(SoundEvents.FIRECHARGE_USE);
    }

    @Override
    public PlantInfo plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantInfoConfig().firePea)
//                .packet(PlantSunCost.firePea, PacketCooldown.firePea)
                ;
    }

    @Override
    public void performAction(double damage) {
        broadcastSyncedActionsEvent();
//        if (isWet() && getPeaType() == 2) setPeaType(1);
//        setPeaType(isWet() ? 1 : 2);
        FlamedPeaProjectile.defaultPea(this, level(), damage);
    }
}
