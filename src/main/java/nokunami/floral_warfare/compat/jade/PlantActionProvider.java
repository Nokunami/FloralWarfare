package nokunami.floral_warfare.compat.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.api.common.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlantActionProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof AbstractPlant plant) {
//            if (plant.getAge() != 0) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.age", "Age: %s", Math.round((float) plant.getAge() / 20)));
            if (plant.getAge() != 0) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.age", "Age: %s", StringUtil.formatTickDuration(plant.getAge())));
            if (plant instanceof BasePlant basePlant) {
//                boolean ranged = basePlant instanceof IRangedAttacker;
//                boolean solarBank = basePlant instanceof ISolarPower;
//                boolean sunProducer = basePlant instanceof ISunProducer;
                boolean support = basePlant instanceof ISupportPlant;
                boolean bombardMint = basePlant instanceof IExplodingPlant;
                if (pressedShiftKey) {
                    if (basePlant.getExp() >= 100) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_exp_maxed", "Exp: MAX", basePlant.getExp()));
                    else if (basePlant.getExp() > 0) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.plant_exp", "Exp: %s", basePlant.getExp()));
                    iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.action_time", "Action Time: %s", basePlant.getActTick() / 20));
                    if (bombardMint) {
                        iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.fuse_time", "Fuse: %s", Math.round(basePlant.getActTick() / 20)));
                        if (((IExplodingPlant) plant).isPrimed() || ((IExplodingPlant) plant).isManuallyActivated()) {
                            iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.primed", "Primed").withStyle(ChatFormatting.RED));
                        }
                    }
                }
                if (support && !((ISupportPlant) plant).getSupportState()) iTooltip.add(Component.translatableWithFallback("jade.floral_warfare.support_state", "Not Supporting (Idle)"));
            }
        }
    }

    @Override
    public ResourceLocation getUid() { return FWIds.Jade.FW_PLANT_INFO; }
}