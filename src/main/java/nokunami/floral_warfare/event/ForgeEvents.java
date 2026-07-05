package nokunami.floral_warfare.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.client.events.RaidBarEvents;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.RaidBossBarEvent;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@SuppressWarnings("rawtypes")
public class ForgeEvents {

    @Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    static class Client {

        @SubscribeEvent
        public static <T extends LivingEntity, M extends EntityModel<T>> void renderEventPre(RenderLivingEvent.Pre<T, M> event) {
            EntityModel<T> model = event.getRenderer().getModel();
            LivingEntity entity = event.getEntity();
            float partialTick = event.getPartialTick();
            model.riding = entity.isPassenger() && (entity.getVehicle() != null && entity.getVehicle().shouldRiderSit());
            float limbSwing = entity.walkAnimation.position(partialTick), limbSwingAmount = entity.walkAnimation.speed(partialTick);
            if (entity.isBaby()) limbSwing *= 3.0F;
            float ageInTicks = getBob(entity, partialTick);

            if (model instanceof FWHierarchicalModel<T> fwModel) {
//                fwModel.resetPosRot(partialTick, (T) entity);
                fwModel.blink((T) entity, partialTick);
                if (entity instanceof AbstractPlant plant) {
                    float leafSwing = plant.customWalkAnim.position(partialTick), leafSwingAmount = plant.customWalkAnim.speed(partialTick);
                    if (entity.isBaby()) leafSwing *= 3;
                    float fall = Mth.lerp(partialTick, plant.fallAnimO, plant.fallAnim);

                    float bodyRot = plant.bodyRotation.position(partialTick);
                    float bodyRotAmount = plant.bodyRotation.speed(partialTick);

//                    fwModel.extraAnim((T) plant, new FWModelProperties()
//                            .setLimbSwings(limbSwing, limbSwingAmount)
//                            .setLeafSwings(leafSwing, leafSwingAmount)
//                            .setBodyRotation(bodyRot, bodyRotAmount)
//                            .setFall(fall)
//                            .ticks(partialTick, ageInTicks));
                    fwModel.extraAnim((T) plant, new FWModelProperties(plant, partialTick, ageInTicks));
                }
                if (entity instanceof AbstractBrainMuncher zombie) {
//                    float fall = Mth.lerp(partialTick, zombie.fallAnimO, zombie.fallAnim);
                    float fall = 0;

//                    float bodyRot = zombie.bodyRotation.position(partialTick);
//                    float bodyRotAmount = zombie.bodyRotation.speed(partialTick);
                    float bodyRot = 0;
                    float bodyRotAmount = 0;

                    fwModel.extraAnim((T) zombie, new FWModelProperties()
                            .setLimbSwings(limbSwing, limbSwingAmount)
                            .ticks(partialTick, ageInTicks));
                }
            }
        }

        @SubscribeEvent
        public static <T extends LivingEntity, M extends EntityModel<T>> void renderEventPost(RenderLivingEvent.Post<T, M> event) {
            EntityModel<T> model = event.getRenderer().getModel();
            LivingEntity entity = event.getEntity();
            float partialTicks = event.getPartialTick();
            model.riding = entity.isPassenger() && (entity.getVehicle() != null && entity.getVehicle().shouldRiderSit());

//            if (entity instanceof BasePlant plant) {
//                if (model instanceof FWHierarchicalModel fwModel) {
//                    float limbSwing = entity.walkAnimation.position(partialTicks);
//                    float limbSwingAmount = entity.walkAnimation.speed(partialTicks);
//                    if (entity.isBaby()) limbSwing *= 3.0F;
//                    float fall = Mth.lerp(partialTicks, plant.fallAnimO, plant.fallAnim);
//                    float ageInTicks = getBob(plant, partialTicks);
//
//                    float bodyRot = plant.bodyRotation.position(partialTicks);
//                    float bodyRotAmount = plant.bodyRotation.speed(partialTicks);
//
//                    fwModel.extraAnim(plant, limbSwing, limbSwingAmount, bodyRot, bodyRotAmount, fall, partialTicks, ageInTicks);
//                }
//                if (model instanceof MultiHeadedModel headed) {
//                    headed.extraHeadAnimations(plant, partialTicks, shouldSit);
//                }
//            }
//            if (entity instanceof IHaveCooldown cooldown) {
//
//                event.getRenderer().addLayer(new CooldownIndicatorLayer<T, M>());
//            }
        }

        protected static float getBob(Entity entity, float pPartialTick) {
            return (float) entity.tickCount + pPartialTick;
        }

        // Credits: goety mod client events (by extension, mowzies mobs ClientEventHandler)
        @SubscribeEvent
        public static void cameraEvent(ViewportEvent.ComputeCameraAngles event) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            float delta = mc.getFrameTime();
            if (player != null) {
                float ticksExistedDelta = player.tickCount + delta;
                if (!mc.isPaused()) {
                    float shakeAmplitude = 0;
                    for (CameraShake cameraShake : player.level().getEntitiesOfClass(CameraShake.class, player.getBoundingBox().inflate(20))) {
                        if (cameraShake.distanceTo(player) < cameraShake.getRadius()) {
                            shakeAmplitude += cameraShake.getShakeAmount(player, delta);
                        }
                    }
                    if (shakeAmplitude > 1) shakeAmplitude = 1;
                    event.setPitch((float) (event.getPitch() + shakeAmplitude * Math.cos(ticksExistedDelta * 3 + 2) * 25));
                    event.setYaw((float) (event.getYaw() + shakeAmplitude * Math.cos(ticksExistedDelta * 5 + 1) * 25));
                    event.setRoll((float) (event.getRoll() + shakeAmplitude * Math.cos(ticksExistedDelta * 4) * 25));
                }
            }
        }
    }

    @SubscribeEvent
    public static void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event){
//        RaidBarEvents
//        RaidBarEvents.renderBossBar(event);
    }

//    @Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
    static class Server {

//        @SubscribeEvent
//        public static void onWorldJoinEvent(EntityJoinLevelEvent event) {
//            if(event.getEntity() instanceof BasePlant plant) {
//                if (ModCheck.SculkHorde) {
//                    plant.goalSelector.removeAllGoals(g -> g instanceof AvoidEntityGoal<?>);
//                }
//            }
//        }
    }
}
