package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.EnumSet;

public class PlantOwnerHurtByGoal extends TargetGoal {
    private final BasePlant plant;
    private LivingEntity ownerLastHurtBy;
    private boolean shouldStand;
    private int timestamp;

    public PlantOwnerHurtByGoal(BasePlant abstractPlant) {
        this(abstractPlant, true);
    }

    public PlantOwnerHurtByGoal(BasePlant abstractPlant, boolean shouldStand) {
        super(abstractPlant, false);
        plant = abstractPlant;
        this.shouldStand = shouldStand;
        setFlags(EnumSet.of(Goal.Flag.TARGET));
    }

    public boolean canUse() {
        if (plant.isTamed() && !plant.isPlantSleeping()) {
            LivingEntity livingentity = plant.getOwner();
            if (livingentity == null) {
                return false;
            } else {
                ownerLastHurtBy = livingentity.getLastHurtByMob();
                int i = livingentity.getLastHurtByMobTimestamp();
                return i != timestamp && canAttack(ownerLastHurtBy, TargetingConditions.DEFAULT) && plant.wantsToAttack(ownerLastHurtBy, livingentity);
            }
        } else {
            return false;
        }
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        mob.setTarget(ownerLastHurtBy);
        LivingEntity livingentity = plant.getOwner();
        if (livingentity != null) {
            plant.setOrderedToSit(shouldStand);
            plant.setRooted(!shouldStand);
            timestamp = livingentity.getLastHurtByMobTimestamp();
        }
        super.start();
    }
}