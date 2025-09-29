package nokunami.floral_warfare.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.ISolarBank;
import nokunami.floral_warfare.api.ISunProducer;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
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
        if (entityAccessor.getEntity() instanceof AbstractPlant) {
            if (entityAccessor.getEntity() instanceof ISunProducer sun) {
                int sunDelay = (int) (sun.getSunProduceCooldown() / 20);
                if (entityAccessor.getEntity() instanceof ISolarBank bank && shiftKeyDown)
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.solar_bank", "Solar Bank: %s", bank.getSolarBank()));
                if (sun.isAbleToProduceSun()) {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.sun_delay", "Next Sun: %s", sunDelay));
                } else {
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.sun_delay_can_produce_sun", "Next Sun: %s (Paused)", sunDelay));
                }
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return JadeIdentifier.FW_SUN_INFO;
    }
}