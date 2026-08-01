package nokunami.floral_warfare.common.entity.ai.goal;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class FWMobLookGoal extends Goal {
    public static final float DEFAULT_PROBABILITY = 0.02F;
    protected final Mob mob;
    @Nullable
    protected Entity lookAt;
    protected final float lookDistance;
    private int lookTime;
    protected final float probability;
    private final boolean onlyHorizontal;
    protected final Class<? extends LivingEntity> lookAtType;
    protected final TargetingConditions lookAtContext;
    private double relX;
    private double relZ;
    
    public FWMobLookGoal(Mob lookingMob, Class<? extends LivingEntity> type, float distance, float chance, boolean horizontalOnly) {
        mob = lookingMob;
        lookAtType = type;
        lookDistance = distance;
        probability = chance;
        onlyHorizontal = horizontalOnly;
        lookAtContext = TargetingConditions.forNonCombat().range(distance);
        
        setFlags(EnumSet.of(Flag.LOOK));
    }
    
    @Override
    public boolean canUse() {
        return false;
    }

    @Override
    public void start() {
        double d0 = (Math.PI * 2D) * mob.getRandom().nextDouble();
        relX = Math.cos(d0);
        relZ = Math.sin(d0);
        lookTime = 20 + mob.getRandom().nextInt(20);
    }

    public void tick() {
        --lookTime;
        mob.getLookControl().setLookAt(mob.getX() + relX, mob.getEyeY(), mob.getZ() + relZ);
    }
}
