package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.projectile.straight.NeedleProjectile;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Cactus extends AbstractRangedPlant {

    public Cactus(EntityType<? extends Cactus> type, Level level) { super(type, level); }

//    @Override
//    protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dim) {
//        return dim.height * 0.625F;
//    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
    }

    @Override
    public void performAction(double damage) {
//        NeedleProjectile stinger = NeedleProjectile.instance(this, level());
//        stinger.setKnockback(0);
//        stinger.setPierceLevel(1);
//        stinger.setup(this, damage, getEyePosition(), app -> {
//            if (app instanceof NeedleProjectile needle)
//                needle.setHoming(false);
//        });
//        stinger.shootStinger(this, false, 1F, damage, -0.2);
//        level().addFreshEntity(stinger);
        NeedleProjectile.defaultNeedle(this, level(), damage);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(20, 10, 10);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
//                .packet(PlantSunCost.cactus, PacketCooldown.cactus)
                .setWithConfig(plantInfoConfig().cactus)
                .eyeHeight(0.625)
                ;
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}
