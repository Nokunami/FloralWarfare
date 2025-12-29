package nokunami.floral_warfare.compat.jade;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PlantFamilyProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (entityAccessor.getEntity() instanceof BasePlant) {
            plantType(iTooltip, entityAccessor);
        }
    }

    private void plantType(ITooltip iTooltip, EntityAccessor entityAccessor) {
        if (entityAccessor.getEntity().getType().is(FWTags.FILA_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.fila_mint_plants", "Fila-mint").withStyle(ChatFormatting.AQUA));
        if (entityAccessor.getEntity().getType().is(FWTags.REINFORCE_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.reinforce_mint_plants", "Reinforce-mint").withStyle(ChatFormatting.GOLD));
        if (entityAccessor.getEntity().getType().is(FWTags.BOMBARD_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.bombard_mint_plants", "Bombard-mint").withStyle(ChatFormatting.GOLD));
        if (entityAccessor.getEntity().getType().is(FWTags.ARMA_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.arma_mint_plants", "Arma-mint").withStyle(ChatFormatting.DARK_RED));
        if (entityAccessor.getEntity().getType().is(FWTags.CONTAIN_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.contain_mint_plants", "Contain-mint").withStyle(ChatFormatting.GRAY));
        if (entityAccessor.getEntity().getType().is(FWTags.SPEAR_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.spear_mint_plants", "Spear-mint").withStyle(ChatFormatting.DARK_GRAY));
        if (entityAccessor.getEntity().getType().is(FWTags.PEPPER_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.pepper_mint_plants", "Pepper-mint").withStyle(ChatFormatting.RED));
        if (entityAccessor.getEntity().getType().is(FWTags.ENCHANT_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.enchant_mint_plants", "Enchant-mint").withStyle(ChatFormatting.LIGHT_PURPLE));
        if (entityAccessor.getEntity().getType().is(FWTags.WINTER_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.winter_mint_plants", "Winter-mint").withStyle(ChatFormatting.BLUE));
        if (entityAccessor.getEntity().getType().is(FWTags.APPEASE_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.appease_mint_plants", "Appease-mint").withStyle(ChatFormatting.GREEN));
        if (entityAccessor.getEntity().getType().is(FWTags.AIL_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.ail_mint_plants", "Ail-mint").withStyle(ChatFormatting.DARK_PURPLE));
        if (entityAccessor.getEntity().getType().is(FWTags.ENFORCE_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.enforce_mint_plants", "Enforce-mint").withStyle(ChatFormatting.DARK_GREEN));
        if (entityAccessor.getEntity().getType().is(FWTags.CONCEAL_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.conceal_mint_plants", "Conceal-mint").withStyle(ChatFormatting.DARK_PURPLE));
        if (entityAccessor.getEntity().getType().is(FWTags.ENLIGHTEN_MINT))
            iTooltip.add(Component.translatableWithFallback("tag.entity_type.floral_warfare.enlighten_mint_plants", "Enlighten-mint").withStyle(ChatFormatting.YELLOW));
    }

    @Override
    public ResourceLocation getUid() {
        return FWJadeIdentifier.FW_PLANT_FAMILY;
    }
}