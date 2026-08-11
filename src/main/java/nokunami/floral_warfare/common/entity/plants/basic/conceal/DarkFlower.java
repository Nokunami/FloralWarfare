package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultAttackPlant;

public class DarkFlower extends AbstractSunProducer {
    public int defaultChamberAmount = 1;

    public DarkFlower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
    }

    @Override
    protected void sunGoals() {
//        super.sunGoals();
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(getFollowRange())));
    }

    @Override
    public void targetingGoals() {
        if (isTamed()) {
//            targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this));
            targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlant(this)));
        } else {
            targetSelector.addGoal(4, new HurtByTargetGoal(this, Raider.class) {
                @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
            });
//            targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
//                    .setSelectorPredicate(e -> isAngryAt(e) || e instanceof Player || e instanceof AbstractVillager || e instanceof IronGolem)
//                    )
//            );
            targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlant(this)
                    .setSelectorPredicate(e -> isAngryAt(e) || e instanceof Player || e instanceof AbstractVillager || e instanceof IronGolem)
                    )
            );
        }
    }

    @Override public void tamedAttributes(boolean tamed) { MobUtil.tamedHealthStat(this, 24); }

    @Override
    protected void reassessTameGoals() {
        super.reassessTameGoals();
    }

    @Override
    public PlantInfo plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.darkFlower, PacketCooldown.darkFlower);
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
                .action(80, 10, 20)
                .actionPredicate((mob,goal) -> (canPerformActions() || getTarget() != null) && !isPlantBaby())
                ;
    }
}
