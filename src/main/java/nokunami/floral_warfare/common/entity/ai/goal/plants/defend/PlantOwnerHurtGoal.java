package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

import java.util.EnumSet;

public class PlantOwnerHurtGoal extends TargetGoal {
    private final AbstractPlant plant;
    private LivingEntity ownerLastHurt;
    private boolean shouldStand;
    private int timestamp;

    public PlantOwnerHurtGoal(AbstractPlant abstractPlant) {
        this(abstractPlant, true);
    }

    public PlantOwnerHurtGoal(AbstractPlant abstractPlant, boolean shouldStand) {
        super(abstractPlant, false);
        plant = abstractPlant;
        this.shouldStand = shouldStand;
        setFlags(EnumSet.of(Goal.Flag.TARGET));
    }
    
    public boolean canUse() {
        if (plant.isTamed() && !plant.isSleeping()) {
            LivingEntity livingentity = plant.getOwner();
            if (livingentity == null) {
                return false;
            } else {
                ownerLastHurt = livingentity.getLastHurtMob();
                int i = livingentity.getLastHurtMobTimestamp();
                return i != timestamp && canAttack(ownerLastHurt, TargetingConditions.DEFAULT) && plant.wantsToAttack(ownerLastHurt, livingentity);
            }
        } else {
            return false;
        }
    }
    
    public void start() {
        mob.setTarget(ownerLastHurt);
        LivingEntity livingentity = plant.getOwner();
        if (livingentity != null) {
            plant.setOrderedToSit(shouldStand);
            timestamp = livingentity.getLastHurtMobTimestamp();
        }

        super.start();
    }
}