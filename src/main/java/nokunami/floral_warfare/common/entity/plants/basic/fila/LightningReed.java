package nokunami.floral_warfare.common.entity.plants.basic.fila;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.common.entity.misc.ChainInstance.chainLightning;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class LightningReed extends AbstractRangedPlant {

    public LightningReed(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 0.5)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                ;
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().lightningReed)
                ;
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(25, 5, 15);
    }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        var target = getTarget();
        if (target != null) {
            MobUtil.customHurt(target, FWDamageTypes.PLANT_ELECTRIC, this, (float) damage);
            var particle = new ElectricChainParticleOption(new Vec3(target.getX(), target.getEyeY(), target.getZ()), random.nextInt(8), 2, 15);
            if (level() instanceof ServerLevel level) {
                level.sendParticles(particle, getX(), getEyeY(), getZ(), 0, 0, 0, 0, 1);
                level.sendParticles(FWParticles.ELECTRIC_SPARK.get(), target.getX(), target.getEyeY(), target.getZ(), 0, 0, 0, 0, 1);
            }
            chainLightning(this, level(), target.getEyePosition())
                    .firstTarget(target)
                    .setDamage(damage / 2)
                    .setRadius(3.5)
                    .setChainLimit(3)
                    .setBranchLimit(2)
                    .spawn();
        }
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.ZAP.get(), 2, (float) ((random.nextFloat() - random.nextFloat()) * 0.2F + getActionSpeed()));
    }
}