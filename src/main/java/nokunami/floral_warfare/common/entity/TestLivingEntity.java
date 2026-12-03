package nokunami.floral_warfare.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

public class TestLivingEntity extends AbstractPlant {
    public Vec3 wantedPos;

    public TestLivingEntity(EntityType<? extends TestLivingEntity> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MoveToGoal(this));
    }

    @Override
    protected @NotNull PathNavigation createNavigation(Level level) {
        return super.createNavigation(level);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }

    public static class MoveToGoal extends Goal {
        private final TestLivingEntity entity;

        public MoveToGoal(TestLivingEntity livingEntity) { entity = livingEntity; }

        @Override public boolean canUse() { return entity.wantedPos != null && entity.distanceToSqr(entity.wantedPos) > 0; }

        @Override
        public void tick() {
            entity.getNavigation().moveTo(entity.wantedPos.x, entity.wantedPos.y, entity.wantedPos.z, 1);
        }
    }
}