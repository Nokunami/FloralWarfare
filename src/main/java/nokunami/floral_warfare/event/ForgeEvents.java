package nokunami.floral_warfare.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.PistonEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.capability.infiNutProtection.InfiNutProtection;
import nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData;
import nokunami.floral_warfare.common.capability.temperatureStatus.TemperatureStatus;
import nokunami.floral_warfare.common.command.BuffStatusCommand;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.misc.CameraShake;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
import nokunami.floral_warfare.common.item.WateringCanItem;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.BuffStatusSyncS2CPacket;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.ModCheck;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import nokunami.floral_warfare.compat.sculkHorde.FWSculkHordeCompat;
import nokunami.floral_warfare.data.sprout.SproutPoolLoader;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;
import static nokunami.floral_warfare.common.entity.MoraleEventType.EXTRINSIC;
import static nokunami.floral_warfare.common.entity.MoraleEventType.INTRINSIC;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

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
                    fwModel.extraAnim((T) plant, new FWModelProperties(plant, partialTick, ageInTicks), false);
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
                            .ticks(partialTick, ageInTicks), false);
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
//            event.getCamera().isDetached()
        }
    }

    @Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    static class Common {

        @SubscribeEvent
        public static void plantProjectileHurtEvent(LivingHurtEvent event) {
            LivingEntity target = event.getEntity();
            DamageSource source = event.getSource();
            var amount = event.getAmount();
            var infiNutProt = InfiNutProtection.instance(target);
            var buffStatus = statusData(target);

            if (infiNutProt.getProtectorUUID() != null)
                infiNutProt.divertDamageToProtector(event);

            if (source.getDirectEntity() instanceof AbstractPlantProjectile plantProjectile) {
                plantProjectile.doPostHurtEffects(target);
                if (source.is(FWDamageTypes.WINTER)) if (!target.hasEffect(FWEffects.CHILLED_EFFECT.get())) target.playSound(FWSounds.FROZEN.get());
            }

            if (buffStatus.hasBuff(FWBuffStatuses.SPOOKED) && !(source.getEntity() instanceof GhostPepper)) {
                event.setAmount(amount + (amount * (0.15F * buffUtil(target, FWBuffStatuses.SPOOKED).getAmp())));
            }
        }

        public static void plantInteractMoralEvent(LivingEvent event) {
        }

        @SubscribeEvent
        public static void damageEvents(LivingDamageEvent event) {
            DamageSource source = event.getSource();
            LivingEntity entity = event.getEntity();

            if (source.getEntity() instanceof AbstractPlant abstractPlant) {
                if (abstractPlant.getOwnerUUID() != null) {
                    entity.setLastHurtByPlayer(entity.level().getPlayerByUUID(abstractPlant.getOwnerUUID()));
                }
            }

            if (ModCheck.sculkhorde) FWSculkHordeCompat.damageEvent(event);

            if (source.is(FWDamageTypes.CONCEAL)) {
//            if (entity.level().getLightEmission(entity.blockPosition()) < 7) {
//                event.setAmount(event.getAmount() * 1.25F);
//            }
                int lightSky = entity.level().getBrightness(LightLayer.SKY, entity.blockPosition());
                int lightBlock = entity.level().getBrightness(LightLayer.BLOCK, entity.blockPosition());
                if (lightSky < 7 || lightBlock < 7) {
                    event.setAmount(event.getAmount() * 1.25F);
                }
            }
        }

//        @SubscribeEvent
//        public static void onWorldJoinEvent(EntityJoinLevelEvent event) {
//            if(event.getEntity() instanceof BasePlant plant) {
//                if (ModCheck.SculkHorde) {
//                    plant.goalSelector.removeAllGoals(g -> g instanceof AvoidEntityGoal<?>);
//                }
//            }
//        }

        @SubscribeEvent
        public static void plantHurtMoralEvent(LivingHurtEvent event) {
            LivingEntity entity = event.getEntity();

            if (entity instanceof BasePlant plant)
                if (plant.getHealth() < plant.getMaxHealth() * 0.6 || plant.getMood(IS_HAPPY)) {
                    plant.addMorale(MoraleValue.SADGE.value(), EXTRINSIC);
                }
//        if (entity instanceof Player player) {
//
//        }
        }

        @SubscribeEvent
        public static void plantVictoryMoralEvent(LivingDeathEvent event) {
            Entity source = event.getSource().getEntity();
            float morale;

            if (source instanceof BasePlant plant) {
                boolean veryHap = plant.getKillCredit() instanceof AbstractBrainMuncher || plant.getMood(IS_SAD);
                morale = MoraleValue.HAPPI.value();
                if (veryHap) {
                    morale = MoraleValue.VERY_HAPPI.value();
                }

                plant.addMorale(morale, INTRINSIC);
                for (Entity target : plant.getNearbyPlants(16)) {
                    if (target instanceof BasePlant otherPlant && otherPlant != plant) {
                        morale = MoraleValue.HAPPI.value();
                        if (veryHap) morale = MoraleValue.VERY_HAPPI.value();

                        otherPlant.addMorale(morale, EXTRINSIC);
                    }
                }
            }
        }

        @SubscribeEvent
        public static void plantDeathMoralEvent(LivingDeathEvent event) {
            LivingEntity entity = event.getEntity();
            float morale;

            if (entity instanceof BasePlant plant) {
                for (Entity target : plant.getNearbyPlants(16)) {
                    if (target instanceof BasePlant otherPlant && otherPlant != plant) {
                        if (otherPlant.getMood(IS_VERY_HAPPY))
                            morale = MoraleValue.DEPRESSION.value();
                        else if (otherPlant.getMood(IS_HAPPY))
                            morale = MoraleValue.VERY_SADGE.value();
                        else morale = MoraleValue.SADGE.value();

                        otherPlant.addMorale(morale, EXTRINSIC);
                    }
                }
            }
        }

        @SubscribeEvent
        public static void targetingEvent(LivingChangeTargetEvent event) {
            LivingEntity entity = event.getEntity();
            LivingEntity target = event.getNewTarget();

            if (entity.hasEffect(FWEffects.HYPNOTIZED.get())) {
                if (target != null && (target instanceof Player || target instanceof BasePlant || target.hasEffect(FWEffects.HYPNOTIZED.get())))
                    event.setCanceled(true);
            }
        }

        @SubscribeEvent
        public static void effectsEvent(MobEffectEvent.Applicable event) {
            LivingEntity entity = event.getEntity();

            if (ModCheck.sculkhorde) FWSculkHordeCompat.effectAppliedEvent(event);
            if (ModCheck.sporeFungalInfection) FWSporeCompat.effectAppliedEvent(event);

            if (entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())) {
                if (event.getEffectInstance().getEffect().getCategory() == MobEffectCategory.HARMFUL) event.setResult(Event.Result.DENY);
            }
        }

        @SubscribeEvent
        public static void addedEffectEvent(MobEffectEvent.Added event) {
            LivingEntity entity = event.getEntity();
            if (ModCheck.sculkhorde) FWSculkHordeCompat.effectAddedEvent(event);
        }

        @SubscribeEvent
        public static void onLivingTick(LivingEvent.LivingTickEvent event) {
            var tempStatus = TemperatureStatus.instance(event.getEntity());
//        if (tempStatus != null) {
//            tempStatus.tickTempStatus(event.getEntity().level());
//        }
            BuffStatusData.tick(event);
        }

        @SubscribeEvent
        public static void serverTick(TickEvent.ServerTickEvent event) {
            GardenRaidSavedData raids;
            if (event.side == LogicalSide.SERVER) {
//            GardenRaids.manage(event.getServer());
                MinecraftServer server = event.getServer();

//            raids = server.overworld().getDataStorage().computeIfAbsent(
//                    tag -> GardenRaidSavedData.load(server.overworld(), tag),
//                    () -> new GardenRaidSavedData(server.overworld()),
//                    GardenRaidSavedData.getFileId(server.overworld().dimensionTypeRegistration()));
//            raids = GardenRaidSavedData.manage(server.overworld().getDataStorage(), server.overworld(), server.overworld().dimensionTypeRegistration());
                raids = GRUtil(server.overworld()).get();

                event.getServer().getProfiler().popPush("garden_raid");
                raids.tick();

                raids.setDirty();
            }
        }

        @SubscribeEvent
        public static void registerCommands(RegisterCommandsEvent event) {
            BuffStatusCommand.register(event.getDispatcher(), event.getBuildContext());
        }

        @SubscribeEvent
        public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
            sendFullSync(event.getEntity());
        }

        @SubscribeEvent
        public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
            sendFullSync(event.getEntity());
        }

        @SubscribeEvent
        public static void onStartTracking(PlayerEvent.StartTracking event) {
            if (event.getTarget() instanceof LivingEntity living) {
                sendFullSync(living); // will route to the tracking player via TRACKING_ENTITY_AND_SELF
            }
        }

        private static void sendFullSync(LivingEntity entity) {
            var data = statusData(entity);
            CompoundTag tag = new CompoundTag();
            data.save(tag);
            FWNet.sentToTrackingEntityAndPlayer(entity, new BuffStatusSyncS2CPacket(entity.getId(), tag));
        }

        @SubscribeEvent
        public static void addReloadListeners(AddReloadListenerEvent event) {
            event.addListener(new SproutPoolLoader());
        }

        @SubscribeEvent
        public static void rightClickBlock(PlayerInteractEvent.RightClickBlock event) {
            ItemStack itemStack = event.getItemStack();

            if (event.getUseBlock().isAllowed()) {
                if (itemStack.getItem() instanceof WateringCanItem) {
                    event.setCanceled(true);
                    event.setCancellationResult(InteractionResult.PASS);
                }
            }
        }

        @SubscribeEvent
        public static void rightClickEntity(PlayerInteractEvent.EntityInteract event) {
            ItemStack itemStack = event.getItemStack();

            if (event.getTarget() instanceof AbstractPlant) {
                if (itemStack.getItem() instanceof WateringCanItem) {
                    event.setCanceled(true);
                    event.setCancellationResult(InteractionResult.PASS);
                }
            }
        }

        @SubscribeEvent
        public static void pistonEventPre(PistonEvent.Pre event) {
            var level = event.getLevel();
            if (level == null) return;

            if (event.getPistonMoveType() == PistonEvent.PistonMoveType.EXTEND) {
                PistonStructureResolver resolver = event.getStructureHelper();
                if (resolver == null || !resolver.resolve()) return;

                for (BlockPos pos : resolver.getToPush()) {
                    resetOccupiedIfPot(level, pos);
                }
            } else { // RETRACT
                boolean isSticky = level.getBlockState(event.getPos()).getBlock() == Blocks.STICKY_PISTON;
                if (!isSticky) return;

                BlockPos targetPos = event.getFaceOffsetPos().relative(event.getDirection());
//                boolean canPush = PistonBaseBlock.isPushable(level.getBlockState(targetPos), (Level) level,
//                        event.getFaceOffsetPos(), event.getDirection().getOpposite(), false, event.getDirection());
//                boolean isAir = level.isEmptyBlock(targetPos);
//
//                if (!isAir && canPush) {
//                    resetOccupiedIfPot(level, targetPos);
//                }
                resetOccupiedIfPot(level, targetPos);
            }
        }

        private static void resetOccupiedIfPot(LevelAccessor level, BlockPos pos) {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof AbstractPotBlock && state.hasProperty(BlockStateProperties.OCCUPIED)) {
                level.setBlock(pos, state.setValue(BlockStateProperties.OCCUPIED, false), Block.UPDATE_CLIENTS);
            }
        }

//        @SubscribeEvent
//        public static void pistonEventPost(PistonEvent.Post event) {
//            var level = event.getLevel();
//            if (level != null) {
//                var state = level.getBlockState(event.getFaceOffsetPos());
////                var occupied = state.getValue(BlockStateProperties.OCCUPIED);
//                if (state.getBlock() instanceof AbstractPotBlock && state.hasProperty(BlockStateProperties.OCCUPIED)/* && occupied*/) {
////                    state.getValue(BlockStateProperties.OCCUPIED);
//                    state.setValue(BlockStateProperties.OCCUPIED, Boolean.FALSE);
//                }
//            }
//        }
    }
}