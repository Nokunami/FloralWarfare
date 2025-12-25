package nokunami.floral_warfare.compat.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.api.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Curendula;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum SunInfoProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean shiftKeyDown = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof BasePlant) {
            if (entityAccessor.getEntity() instanceof ISolarPower power) {
                if (shiftKeyDown) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.solar_bank", "Solar Bank: %s / %s", power.getSolarBank(), power.getMaxSolarBank()));
            }
            if (entityAccessor.getEntity() instanceof ISunProducer sun) {
                int sunDelay = sun.getSunDelay() / 20;
                if (sun.isProducingSun()) {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.sun_delay", "Next Sun: %s", sunDelay));
                } else {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.sun_delay_can_produce_sun", "Next Sun: %s (Paused)", sunDelay));
                }
            }
            if (entityAccessor.getEntity() instanceof Curendula sunflower) {
                iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.mending_sunflower_heal_delay", "Heal Cooldown: %s",  (int) (sunflower.getActTick() / 20)));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return JadeIdentifier.FW_SUN_INFO;
    }
}