package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.api.util.FWEntityGetter;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class GloomShroom extends AbstractRangedShroom implements IUpgradePlant {

    public GloomShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                ;
    }

    @Override public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(6, getFollowRange())));
    }

    @Override public EntityType<?> getPreUpgradePlant() { return FWEntityTypes.Plants.FUME_SHROOM.get(); }
    @Override public EntityType<?> getUpgradedPlant() { return FWEntityTypes.Plants.GLOOM_SHROOM.get(); }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.FUME_SHOOT.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().gloomShroom)
                .modifyMoveGoalProperties(pmgp -> pmgp.setGoalProperties(defaultPlant(5)))
                ;
    }

    @Override
    public void syncedActions(int id) {
        super.syncedActions(id);
        blink(15);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(50, 15, 15)
//                .repeat(2, false)
                ;
    }

    @Override
    public void performAction(double damage) {
        for(Entity hitTarget : FWEntityGetter.getEntitiesInSphere(this, Entity.class, 7, e -> MobUtil.canHitTarget(this, e)))
            if (hitTarget instanceof LivingEntity living)
                MobUtil.customHurt(living, FWDamageTypes.PLANT_FUME, this, (float) damage);
        broadcastSyncedActionsEvent();
    }

    @Override
    public void postActionTick() {
        particles();
    }

    public void particles() {
        for (int i = 0; i < 8; i++) {
            Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(0, getViewYRot(1) + (45 * i)).scale(0.55));
            Vec3 viewVector = calculateViewVector(0, getViewYRot(1) + (45 * i));
//            Vec3 viewVector = getViewVector(1);
            Vec3 targetPosition = eyePosition.add(viewVector);
            Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();

            // Apply random spreadHeight
            double spreadHeight = 1; // Adjust spreadHeight intensity
            double spreadWidth = 0.5;
            RandomSource random = getRandom();
            double strength = 0.5;
            double spreadX = (random.nextDouble() - strength) * spreadWidth;
            double spreadY = (random.nextDouble() - strength) * spreadHeight;
            double spreadZ = (random.nextDouble() - strength) * spreadWidth;

            Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
            var randomStartPos = eyePosition.add(spreadVector.scale(0.25));
            correctedDirection = correctedDirection.add(spreadVector).normalize();

            particleUtil(level(), FWParticles.SPORE.get(), randomStartPos).sendParticle(correctedDirection);
        }
    }
}
