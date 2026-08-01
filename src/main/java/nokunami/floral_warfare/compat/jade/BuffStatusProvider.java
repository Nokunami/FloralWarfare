package nokunami.floral_warfare.compat.jade;

import net.minecraft.client.resources.language.I18n;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.theme.IThemeHelper;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElementHelper;

import java.util.Collection;

import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public enum BuffStatusProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
    INSTANCE;

    public static Component getEffectName(BuffStatusInstance instance) {
        MutableComponent mutableComponent = instance.getBuff().getDisplayName().copy();
        if (instance.getAmplifier() >= 1 && instance.getAmplifier() <= 9) {
            MutableComponent var10000 = mutableComponent.append(CommonComponents.SPACE);
            int var10001 = instance.getAmplifier();
            var10000.append(Component.translatable("enchantment.level." + (var10001 + 1)));
        }

        return mutableComponent;
    }

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        if (entityAccessor.getServerData().contains("Statuses")) {
            IElementHelper helper = IElementHelper.get();
            ITooltip box = helper.tooltip();
            ListTag list = entityAccessor.getServerData().getList("Statuses", 10);
            Component[] lines = new Component[list.size()];

            for(int i = 0; i < lines.length; ++i) {
                CompoundTag compound = list.getCompound(i);
                MutableComponent name = Component.Serializer.fromJsonLenient(compound.getString("Name"));
                if (name != null) {
                    String duration;
                    if (compound.getBoolean("Infinite")) {
                        duration = I18n.get("effect.duration.infinite");
                    } else {
                        duration = StringUtil.formatTickDuration(compound.getInt("Duration"));
                    }

                    MutableComponent s = Component.translatable("jade.potion", name, duration);
                    IThemeHelper t = IThemeHelper.get();
                    box.add(compound.getBoolean("Bad") ? t.danger(s) : t.success(s));
                }
            }

            iTooltip.add(helper.box(box, BoxStyle.DEFAULT));
        }
    }

    @Override
    public void appendServerData(CompoundTag compoundTag, EntityAccessor entityAccessor) {
        LivingEntity living = (LivingEntity) entityAccessor.getEntity();
        Collection<BuffStatusInstance> effects = statusData(living).getActiveEffects();
        if (!effects.isEmpty()) {
            ListTag list = new ListTag();

            for(BuffStatusInstance effect : effects) {
                CompoundTag compound = new CompoundTag();
                compound.putString("Name", Component.Serializer.toJson(getEffectName(effect)));
                if (effect.isInfiniteDuration()) {
                    compound.putBoolean("Infinite", true);
                } else {
                    compound.putInt("Duration", effect.getDuration());
                }

                compound.putBoolean("Bad", effect.getBuff().getCategory() == MobEffectCategory.HARMFUL);
                list.add(compound);
            }

            compoundTag.put("Statuses", list);
        }
    }

    @Override public ResourceLocation getUid() { return FWIds.Jade.FW_STATUS_BUFFS; }
}
