package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;

public class PlantOwnerHurtGoal extends TargetGoal {
    private final AbstractPlant plant;
    private LivingEntity ownerLastHurt;
    private final boolean shouldStand;
    private boolean lastShouldStand;
    private int timestamp;

    public PlantOwnerHurtGoal(AbstractPlant abstractPlant) { this(abstractPlant, false); }

    public PlantOwnerHurtGoal(AbstractPlant abstractPlant, boolean shouldSitWhenTriggered) {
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
                ownerLastHurt = livingentity.getLastHurtMob();
                int i = livingentity.getLastHurtMobTimestamp();
                return i != timestamp && canAttack(ownerLastHurt, TargetingConditions.DEFAULT) && plant.wantsToAttack(ownerLastHurt, livingentity);
            }
        } else return false;
    }
    
    public void start() {
        lastShouldStand = plant.isOrderedToSit();
        mob.setTarget(ownerLastHurt);
        LivingEntity livingentity = plant.getOwner();
        if (livingentity != null) {
//            setSitRooted(shouldStand);
            timestamp = livingentity.getLastHurtMobTimestamp();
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