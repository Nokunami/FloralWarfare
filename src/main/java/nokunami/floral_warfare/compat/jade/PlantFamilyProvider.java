package nokunami.floral_warfare.compat.jade;

import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlantFamilyProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        if (entityAccessor.getEntity() instanceof BasePlant plant) {
            if (!MobUtil.famTLid(plant.getType()).equals("none")) iTooltip.add(MobUtil.plantFam(entityAccessor.getEntity().getType()));
        }
    }

    @Override
    public ResourceLocation getUid() {
        return FWIdentifiers.Jade.FW_PLANT_FAMILY;
    }
}