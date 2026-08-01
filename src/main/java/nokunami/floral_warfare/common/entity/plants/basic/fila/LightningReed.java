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
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.positionWithEyeOffset;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.common.entity.misc.ChainInstance.chainLightning;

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
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .setWithConfig(plantPropertiesConfig().lightningReed)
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
            MobUtil.customHurt(target, FWDamageTypes.FILA, this, (float) damage);
            var particle = new ElectricChainParticleOption(new Vec3(target.getX(), target.getEyeY(), target.getZ()), random.nextInt(8), 2, 15);
            if (level() instanceof ServerLevel level) {
                level.sendParticles(particle, getX(), getEyeY(), getZ(), 0, 0, 0, 0, 1);
                level.sendParticles(FWParticles.ELECTRIC_SPARK.get(), target.getX(), target.getEyeY(), target.getZ(), 0, 0, 0, 0, 1);
            }
            chainLightning(this, level(), positionWithEyeOffset(target))
                    .firstTarget(target)
                    .setDamage(damage / 2)
                    .setRadius(3.5)
                    .setChainLimit(3)
                    .setBranchLimit(2)
                    .spawn();
        }
    }
}