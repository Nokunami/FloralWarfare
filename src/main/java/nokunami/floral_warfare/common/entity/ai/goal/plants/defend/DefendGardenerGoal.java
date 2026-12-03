package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class DefendGardenerGoal extends TargetGoal {
    private final BasePlant plant;
    private LivingEntity gardenerLastHurtBy;
    private final boolean shouldStand;
    private boolean lastShouldStand;
    private int timestamp;

    public DefendGardenerGoal(BasePlant abstractPlant) { this(abstractPlant, false); }

    public DefendGardenerGoal(BasePlant abstractPlant, boolean shouldSitWhenTriggered) {
        super(abstractPlant, false);
        plant = abstractPlant;
        shouldStand = shouldSitWhenTriggered;
        setFlags(EnumSet.of(Flag.TARGET));
    }

    public boolean canUse() {
        if (!plant.isPlantSleeping()) {
            LivingEntity livingentity = plant.getGardener();
            if (livingentity == null) return false;
            else {
                gardenerLastHurtBy = livingentity.getLastHurtByMob();
                int i = livingentity.getLastHurtByMobTimestamp();
                return i != timestamp && canAttack(gardenerLastHurtBy, TargetingConditions.DEFAULT) && plant.wantsToAttack(gardenerLastHurtBy, livingentity);
            }
        } else return false;
    }

    public void start() {
        lastShouldStand = plant.isOrderedToSit();
        mob.setTarget(gardenerLastHurtBy);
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