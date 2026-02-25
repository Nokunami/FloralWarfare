package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class PuffShroom extends AbstractRangedShroom {
    private int minSpeed;
    private int maxSpeed;

    public PuffShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.puffShroom);
    }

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

    @Override
    public void tick() {
        super.tick();
        minSpeed = getPuffBoost(20, 0.4F);
        maxSpeed = getPuffBoost(32, 0.4F);
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().actionDelay(maxSpeed, minSpeed, maxSpeed);
    }

    public int getPuffBoost(int value, float limit) {
        List<AbstractPlant> plants = getNearbyPlants(3).stream().filter(p -> p instanceof PuffShroom).toList();
        return plants.size() > 1 ? Math.max(value - (value/10 * plants.size() - 1), (int) (value * limit)) : value;
    }

    @Override
    public void postAttack() {

    }
}
