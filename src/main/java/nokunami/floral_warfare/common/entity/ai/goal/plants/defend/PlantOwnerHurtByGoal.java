package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class PlantOwnerHurtByGoal extends TargetGoal {
    private final BasePlant plant;
    private LivingEntity ownerLastHurtBy;
    private final boolean shouldStand;
    private boolean lastShouldStand;
    private int timestamp;

    public PlantOwnerHurtByGoal(BasePlant abstractPlant) { this(abstractPlant, false); }

    public PlantOwnerHurtByGoal(BasePlant abstractPlant, boolean shouldSitWhenTriggered) {
        super(abstractPlant, false);
        plant = abstractPlant;
        shouldStand = shouldSitWhenTriggered;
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
        } else return false;
    }

    public void start() {
        lastShouldStand = plant.isOrderedToSit();
        mob.setTarget(ownerLastHurtBy);
        LivingEntity livingentity = plant.getOwner();
        if (livingentity != null) {
//            setSitRooted(shouldStand);
            timestamp = livingentity.getLastHurtByMobTimestamp();
        }
        super.start();
    }

    @Override
    public void stop() {
//        setSitRooted(lastShouldStand);
        super.stop();
    }

    void setSitRooted(boolean set) {
        if (plant.isTamed()) {
            plant.setOrderedToSit(set);
            plant.setRooted(set);
        }
    }
}