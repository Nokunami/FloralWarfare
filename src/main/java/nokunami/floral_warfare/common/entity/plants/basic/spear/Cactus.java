package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.straight.NeedleProjectile;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Cactus extends AbstractRangedPlant {

    public Cactus(EntityType<? extends Cactus> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
    }

    @Override
    public void performAction(double damage) {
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
                .setWithConfig(plantInfoConfig().cactus)
                .eyeHeight(0.64)
                ;
    }

//    @Override
//    public void playAttackSound() {
//        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
//    }
}
