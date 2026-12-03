package nokunami.floral_warfare.event;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.cosmetic.CosmeticOffsetLoader;
import nokunami.floral_warfare.client.render.entity.layers.BuffStatusLayer;

import java.util.stream.Collectors;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class ModEvents {

    @Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class Client {

        @SubscribeEvent
        public static void addLayers(EntityRenderersEvent.AddLayers event) {
            var entityTypes = ImmutableList.copyOf(
                    ForgeRegistries.ENTITY_TYPES.getValues().stream()
                            .filter(DefaultAttributes::hasSupplier)
                            .filter(e -> (e != EntityType.ENDER_DRAGON))
                            .map(entityType -> (EntityType<LivingEntity>) entityType)
                            .collect(Collectors.toList()));
            entityTypes.forEach((entityType -> {
                try {
                    var renderer = event.getRenderer(entityType);
//                    if (renderer != null && renderer.getModel() instanceof HeadedModel)
//                        renderer.addLayer(new BuffStatusLayer<>(renderer, event.getContext()));
                    if (renderer != null) renderer.addLayer(new BuffStatusLayer(renderer, event.getContext()));
                } catch (Exception e) {
                    FloralWarfare.LOGGER.warn("Failed to add buff status layer to entity: {}.", entityType);
                }
            }));
            event.getSkins().forEach(s -> {
                LivingEntityRenderer<? extends Player, ? extends EntityModel<? extends Player>> livingEntityRenderer = event.getPlayerSkin(s);
                if (livingEntityRenderer instanceof PlayerRenderer playerRenderer) {
                    playerRenderer.addLayer(new BuffStatusLayer<>(playerRenderer, event.getContext()));
                }
            });
        }

        @SubscribeEvent
        public static void registerReloadListener(RegisterClientReloadListenersEvent event) {
            event.registerReloadListener(CosmeticOffsetLoader.INST);
        }
    }

    @Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class Common {

//    @SubscribeEvent
//    public static void projectileEvents(ProjectileImpactEvent event) {
//        Projectile projectile = event.getProjectile();
//
//        if (projectile instanceof BasePlantProjectile plantProjectile) {
        ////            if (plantProjectile.getHitTrigger()) event.setImpactResult(ProjectileImpactEvent.ImpactResult.STOP_AT_CURRENT);
//        }
//    }
    }
}