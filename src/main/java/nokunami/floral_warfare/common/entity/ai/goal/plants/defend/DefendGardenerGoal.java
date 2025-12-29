package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.EnumSet;

public class DefendGardenerGoal extends TargetGoal {
    private final BasePlant plant;
    private LivingEntity gardenerLastHurtBy;
    private boolean shouldStand;
    private int timestamp;

    public DefendGardenerGoal(BasePlant abstractPlant) {
        this(abstractPlant, true);
    }

    public DefendGardenerGoal(BasePlant abstractPlant, boolean shouldStand) {
        super(abstractPlant, false);
        plant = abstractPlant;
        this.shouldStand = shouldStand;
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
        mob.setTarget(gardenerLastHurtBy);
        LivingEntity livingentity = plant.getOwner();
        if (livingentity != null) {
            plant.setOrderedToSit(shouldStand);
            timestamp = livingentity.getLastHurtByMobTimestamp();
        }

        super.start();
    }
}