package nokunami.floral_warfare;

import com.google.common.base.Strings;
import net.minecraft.ResourceLocationException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import nokunami.floral_warfare.api.event.GatherAlmanacTooltipsEvent;
import nokunami.floral_warfare.api.event.GatherSeedPacketTooltipsEvent;
import nokunami.floral_warfare.api.event.entity.PlantProjectileImpactEvent;
import nokunami.floral_warfare.api.event.entity.living.LivingChangeAllyTargetEvent;
import nokunami.floral_warfare.api.event.entity.living.PlantGainExpEvent;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWRegistries;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;

import javax.annotation.Nullable;

public class FWHooks {

    public static LivingChangeAllyTargetEvent onLivingChangeAllyTarget(LivingEntity entity, LivingEntity originalTarget, LivingChangeTargetEvent.ILivingTargetType targetType) {
        LivingChangeAllyTargetEvent event = new LivingChangeAllyTargetEvent(entity, originalTarget, targetType);
        MinecraftForge.EVENT_BUS.post(event);
        return event;
    }

    public static PlantGainExpEvent onPlantExpGain(AbstractPlant plant, int incomingExp) {
        PlantGainExpEvent event = new PlantGainExpEvent(plant, incomingExp);
        MinecraftForge.EVENT_BUS.post(event);
        return event;
    }

    public static void saveBuffStatus(CompoundTag nbt, String key, BuffStatus effect) {
        var registryName = FWRegistries.statusEffects().getKey(effect);
        if (registryName != null) {
            nbt.putString(key, registryName.toString());
        }
    }

    @Nullable
    public static BuffStatus loadMobEffect(CompoundTag nbt, String key, BuffStatus fallback) {
        var registryName = nbt.getString(key);
        if (Strings.isNullOrEmpty(registryName)) {
            return fallback;
        }
        try {
            return FWRegistries.statusEffects().getValue(ResourceLocation.parse(registryName));
        } catch (ResourceLocationException e) {
            return fallback;
        }
    }

    public static GatherAlmanacTooltipsEvent onGatherAlmanacTooltips(Entity entity, Player player, AlmanacTexts texts) {
        var event = new GatherAlmanacTooltipsEvent(entity, player, texts);
        MinecraftForge.EVENT_BUS.post(event);
        return event;
    }

    public static GatherSeedPacketTooltipsEvent onGatherSeedPacketTooltips(Entity entity, Player player, AlmanacTexts texts, ItemStack stack) {
        var event = new GatherSeedPacketTooltipsEvent(entity, player, texts, stack);
        MinecraftForge.EVENT_BUS.post(event);
        return event;
    }

    public static ProjectileImpactEvent.ImpactResult onProjectileImpactResult(Projectile projectile, HitResult ray) {
        var event = new PlantProjectileImpactEvent(projectile, ray);
        MinecraftForge.EVENT_BUS.post(event);
//        // Remove this when the event is no longer cancelable
//        if (MinecraftForge.EVENT_BUS.post(event))
//            return ProjectileImpactEvent.ImpactResult.SKIP_ENTITY;

        return event.getImpactResult();
    }
}
