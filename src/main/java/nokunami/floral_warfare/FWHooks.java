package nokunami.floral_warfare;

import com.google.common.base.Strings;
import net.minecraft.ResourceLocationException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import nokunami.floral_warfare.api.event.entity.living.PlantGainExpEvent;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWRegistries;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;

import javax.annotation.Nullable;

public class FWHooks {

//    public static LivingChangeSunTargetEvent onLivingChangeTarget(LivingEntity entity, LivingEntity originalTarget, LivingChangeTargetEvent.ILivingTargetType targetType)
//    {
//        LivingChangeSunTargetEvent event = new LivingChangeSunTargetEvent(entity, originalTarget, targetType);
//        FloralWarfare.FW_EVENT_BUS.post(event);
//
//        return event;
//    }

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
}
