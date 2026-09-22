package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractSnapdragon;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import static nokunami.floral_warfare.api.util.FWEntityGetter.getEntitiesInDegrees;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Snapdragon extends AbstractSnapdragon {

    public Snapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

//    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        var dimension = isPlantBaby() ? EntityDimensions.scalable(0.65F, 1.1F) : super.getDimensions(pose);
//        return dimension.scale(1, isOrderedToSit() ? 0.8F : 1);
//    }

//    @Override protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dim) {
//        return dim.height * 0.75F;
//    }

//    @Override
//    protected void tickDeath() {
//        ++deathTime;
//        if (deathTime >= 40 && !level().isClientSide() && !isRemoved()) {
//            super.tickDeath();
//        }
//    }

    @Override public void tamedAttributes(boolean tamed) { tamedHealthStat(this, 30); }

    @Override
    public void performAction(double damage) {
        for(Entity hitTarget : getEntitiesInDegrees(this, Entity.class, 8, 180, e -> MobUtil.canHitTarget(this, e)))
            if (hitTarget instanceof LivingEntity living)
                MobUtil.customHurt(living, FWDamageTypes.PLANT_BURN, this, (float) damage);
    }

    @Override
    public void syncedActions(int id) {
        if (getActTick() > 8) {
            for (int i = 0; i < 3; i++) particles();
        }
        blink(false, 30);
        super.syncedActions(id);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(true)
                .action(45, 15, 15);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().snapdragon)
                .babyBb(EntityDimensions.scalable(0.65F, 1.1F))
                .sittingHeight(0.8F)
                .deathTicks(40)
                .eyeHeight(0.75)
                ;
    }
}