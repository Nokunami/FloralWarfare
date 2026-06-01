package nokunami.floral_warfare.compat.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWItems;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElement;
import snownee.jade.api.ui.IElementHelper;

import static nokunami.floral_warfare.common.entity.MobUtil.AttributeUtil.attributeUtil;

public enum SunProducerProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof AbstractPlant plant) {
            if (plant instanceof ISolarPower solarPower) {
                var serverData = entityAccessor.getServerData();

                IElementHelper elements = iTooltip.getElementHelper();
                IElement sun = elements.item(new ItemStack(FWItems.SUN.get()), 0.5f).size(new Vec2(10, 10)).translate(new Vec2(0, -1));
                iTooltip.add(sun);
//                iTooltip.append(Component.translatableWithFallback(FWIdentifiers.Jade.Tooltip.solarBank, "Solar Bank: %s / %s", serverData.getInt("SolarBank"), attributeUtil(plant, FWAttributes.SOLAR_BANK).intValue()));
                iTooltip.append(Component.translatableWithFallback(FWIdentifiers.Jade.Tooltip.solarBank, "Solar Bank: %s / %s", serverData.getInt("SolarBank"), serverData.getInt("MaxSolarBank")));
                if (pressedShiftKey) {
                    IElement clock = elements.item(new ItemStack(Items.CLOCK), 0.5f).size(new Vec2(10, 10)).translate(new Vec2(0, -1));
                    iTooltip.append(clock);
                    iTooltip.append(Component.translatableWithFallback(FWIdentifiers.Jade.Tooltip.accumulationTime, ": %s / %s", serverData.getInt("AccumulationTime"), attributeUtil(plant, FWAttributes.ACCUMULATION_TIME).intValue()));
//                    iTooltip.append(Component.translatableWithFallback(FWIdentifiers.Jade.Tooltip.accumulationTime, ": %s / %s", serverData.getInt("AccumulationTime"), serverData.getInt("AccumulateTick")));
                }
                if (plant instanceof ISunProducer sunProd && !sunProd.isProducingSun())
                    iTooltip.add(Component.translatableWithFallback(FWIdentifiers.Jade.Tooltip.sunProductionPaused, "Sun Production Paused"));
            }
        }
    }

    @Override
    public void appendServerData(CompoundTag compoundTag, EntityAccessor entityAccessor) {
        CompoundTag tag = entityAccessor.getServerData();
        Object target = entityAccessor.getTarget();
        ServerPlayer player = (ServerPlayer)entityAccessor.getPlayer();
        boolean showDetails = entityAccessor.showDetails();

        if (entityAccessor.getEntity() instanceof ISolarPower power) {
            compoundTag.putInt("SolarBank", power.getBank().getSolarBank());
            compoundTag.putInt("MaxSolarBank", attributeUtil(entityAccessor.getEntity(), FWAttributes.SOLAR_BANK).intValue());
            compoundTag.putInt("AccumulationTime", power.getBank().getAccumulateTick());
        }
    }

    @Override public ResourceLocation getUid() { return FWIdentifiers.Jade.FW_SUN_PRODUCER_INFO; }
}