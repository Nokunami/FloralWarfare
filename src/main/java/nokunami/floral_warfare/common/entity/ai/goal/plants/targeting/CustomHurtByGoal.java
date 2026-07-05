package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

public class CustomHurtByGoal extends CustomTargetGoal {
    private final AbstractPlant plant;

    private static final TargetingConditions HURT_BY_TARGETING = TargetingConditions.forCombat().ignoreLineOfSight().ignoreInvisibilityTesting();
    private static final int ALERT_RANGE_Y = 10;
    private boolean alertSameType;
    private int timestamp;
    private final Class<?>[] toIgnoreDamage;
    @Nullable
    private Class<?>[] toIgnoreAlert;

    public CustomHurtByGoal(AbstractPlant abstractPlant, Class<?>... pToIgnoreDamage) {
        super(abstractPlant, true);
        plant = abstractPlant;
        toIgnoreDamage = pToIgnoreDamage;
        setFlags(EnumSet.of(Goal.Flag.TARGET));
    }

    public boolean canUse() {
        int i = mob.getLastHurtByMobTimestamp();
        LivingEntity livingentity = mob.getLastHurtByMob();
        if (i != timestamp && livingentity != null) {
            if (livingentity.getType() == EntityType.PLAYER && plant.level().getGameRules().getBoolean(GameRules.RULE_UNIVERSAL_ANGER)) {
                return false;
            } else {
                for(Class<?> oclass : toIgnoreDamage)
                    if (oclass.isAssignableFrom(livingentity.getClass()))
                        return false;

                return canAttack(livingentity, HURT_BY_TARGETING);
            }
        } else return plant.canPerformActions();
    }

    public CustomHurtByGoal setAlertOthers(Class<?>... pReinforcementTypes) {
        alertSameType = true;
        toIgnoreAlert = pReinforcementTypes;
        return this;
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        plant.setTarget(plant.getLastHurtByMob());
        targetMob = plant.getTarget();
        timestamp = plant.getLastHurtByMobTimestamp();
        unseenMemoryTicks = 300;
        if (alertSameType)
            alertOthers();

        super.start();
    }

    protected void alertOthers() {
        double d0 = getFollowDistance();
        AABB aabb = AABB.unitCubeFromLowerCorner(plant.position()).inflate(d0, ALERT_RANGE_Y, d0);
        List<? extends Mob> list = plant.level().getEntitiesOfClass(plant.getClass(), aabb, EntitySelector.NO_SPECTATORS);
//        Iterator<? extends Mob> iterator = list.iterator();

//        while(true) {
//            Mob mob;
//            while(true) {
//                if (!iterator.hasNext())
//                    return;
//
//                mob = iterator.next();
//                if (plant != mob && mob.getTarget() == null && plant.getLastHurtByMob() != null && !mob.isAlliedTo(plant.getLastHurtByMob())) {
//                    if (this.toIgnoreAlert == null)
//                        break;
//
//                    boolean flag = false;
//
//                    for(Class<?> oclass : this.toIgnoreAlert) {
//                        if (mob.getClass() == oclass) {
//                            flag = true;
//                            break;
//                        }
//                    }
//
//                    if (!flag)
//                        break;
//                }
//            }
//
//            alertOther(mob, plant.getLastHurtByMob());
//        }
        if (list.isEmpty()) return;
        list.forEach(entity -> {
            var lastHurtMob = plant.getLastHurtMob();
            if (plant != entity && entity.getTarget() == null && lastHurtMob != null && !entity.isAlliedTo(lastHurtMob)) {
                if (toIgnoreAlert == null)
                    return;

                boolean flag = false;

                for(Class<?> oclass : toIgnoreAlert) {
                    if (mob.getClass() == oclass) {
                        flag = true;
                        break;
                    }
                }

                if (!flag)
                    return;
            }
            alertOther(entity, lastHurtMob);
        });
    }

    protected void alertOther(Mob mob, LivingEntity target) { mob.setTarget(target); }

    @Override protected double getFollowDistance() { return plant.getFollowRange(); }
}