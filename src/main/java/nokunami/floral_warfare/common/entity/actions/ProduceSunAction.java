package nokunami.floral_warfare.common.entity.actions;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.ai.action.AbstractAction;
import nokunami.floral_warfare.api.common.ai.action.ActionInstance;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.api.common.ai.action.ActionProperties.actionProperties;
import static nokunami.floral_warfare.api.util.MobUtil.isRequestingSun;

public class ProduceSunAction<T extends AbstractPlant & ISunProducer> extends AbstractAction<T> {
//    boolean isDoubleSun;
    int sunCount;

    public ProduceSunAction(T actingMob, String id) {
        this(actingMob, 2, id);
    }
    public ProduceSunAction(T actingMob, int i, String id) {
        super(actingMob, id);
        setProperties(actionProperties(400, 20, 20)
//                .setGoalPredicate(DefaultActionPredicates.sunProducingPlant)
                .setUpdatesEveryTick((entity, instance) -> {
                    if (instance != null) return instance.getTick() < getProperties().getPostAnimation();
                    return false;
                })
        );
        sunCount = i;
    }

    @Override
    public void tick(@Nullable ActionInstance instance) {
        int tick = instance != null ? instance.getTick() : 0;
        int preDelay = getProperties().getPreAnimation();
        int postDelay = getProperties().getPostAnimation();

        boolean pre = tick > 0;
        boolean post = tick <= postDelay;
        boolean shouldGlow = !mob().isPlantSleeping() && mob().isAct();
        float f = pre && post && shouldGlow ? 1 : -1;

        mob().setBrightness((float) Mth.clamp(mob().getBrightness() + (f / preDelay) * mob().getActionSpeed(), 0, 1));

//        mob().broadcastSyncedAction(plant -> {
//            boolean pre = tick > 0;
//            boolean post = tick <= postDelay;
//            boolean shouldGlow = !plant.isPlantSleeping();
//
//
//            float f = post && shouldGlow ? 1 : -1;
////            float f = (tick > 0 && tick <= postDelay && !plant.isPlantSleeping()) && plant.isAct() ? 1 : -1;
////            plant.brightnessLayerO = plant.brightnessLayer;
////            plant.brightnessLayer = (float) Mth.clamp(plant.brightnessLayer + (f / preDelay) * plant.getActionSpeed(), 0, 1);
////            plant.updateBrightness((float) Mth.clamp(plant.getBrightnessLayer() + (f / preDelay) * plant.getActionSpeed(), 0, 1));
//            plant.updateBrightness(f);
//        });
//        mob().broadcastSyncedAction(plant -> {
//            plant.updateBrightness(1);
//            plant.blink(5);
//        });
        mob().setAct(mob().getSunTarget() != null && tick < postDelay);
    }

    @Override
    public void onAnimationStart(ActionInstance instance) {
        if (mob().getSunTarget() != null) mob().broadcastAnimEvent(1, false);
        if (mob().getMaxLevel() > 0) {
            boolean chanceToSpawn2 = Mth.randomBetweenInclusive(random(), 0, 50 - (Mth.clamp((mob().getExp() / mob().getMaxLevel()), 0, 1) * 45)) == 0 && mob().getExp() > 0;
//            if (chanceToSpawn2) mob().setDoubleSun(true);
            mob().setDoubleSun(chanceToSpawn2);
        }
        mob().broadcastSyncedAction(plant -> plant.blink(true, getProperties().getPostAnimation()));
        mob().broadcastSyncedActionsEvent();
    }

    @Override
    public ActionInstance onPerformAction(ActionInstance instance) {
        if (level().isNight()) mob().getBank().addSolarBank(-1);
        mob().gainExp(mob().getRandom().nextIntBetweenInclusive(0, 2));
        spawnSun();
        return super.onPerformAction(instance);
    }

    public void spawnSun() {
        int count = sunCount * (mob().isDoubleSun() ? 2 : 1);
        if (level() instanceof ServerLevel serverLevel) {
            boolean normalSun = mob().getSunTarget() instanceof Player && mob().isProducingSun();
            boolean plantSun = mob().getSunTarget() instanceof AbstractPlant;

            if (normalSun) SunOrb.spawnSun(serverLevel, mob(), count);
            else if (plantSun) {
                if (isRequestingSun(mob().getSunTarget())) PlantSunOrb.spawnSun(serverLevel, mob(), mob().position().add(0, mob().getEyeHeight(), 0), mob().getSunTarget(), count);
                else PlantHealingSunOrb.spawnSun(serverLevel, mob(), mob().position().add(0, mob().getEyeHeight(), 0), true, count, count);
            }
            else if (!mob().getBank().capReached()) {
                mob().getBank().addSolarBank(1);
                mob().broadcastSyncedActionsEvent();
            }
        }
    }
}