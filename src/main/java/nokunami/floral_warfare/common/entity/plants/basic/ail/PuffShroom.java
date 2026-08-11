package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class PuffShroom extends AbstractRangedShroom {
//    private int minSpeed;
//    private int maxSpeed;

    public PuffShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

//    @Override
//    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        if (isPlantBaby()) return EntityDimensions.scalable(0.4F, 0.45F);
//        return super.getDimensions(pose);
//    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 8)
                ;
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.45F;
    }

//    @Override
//    public void tick() {
//        super.tick();
//        minSpeed = getPuffBoost(20, 0.4F);
//        maxSpeed = getPuffBoost(32, 0.4F);
//    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(mob -> {
                    int interval = getPuffBoost(32, 0.4F);
                    return new ActionInterval(interval, 2, 8);
                })
                ;
    }

    public int getPuffBoost(int value, float limit) {
        List<AbstractPlant> plants = getNearbyPlants(3).stream().filter(p -> p instanceof PuffShroom).toList();
        return plants.size() > 1 ? Math.max(value - (value/10 * plants.size() - 1), (int) (value * limit)) : value;
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().puffShroom)
                .babyBb(EntityDimensions.scalable(0.4F, 0.45F))
                ;
    }
}
