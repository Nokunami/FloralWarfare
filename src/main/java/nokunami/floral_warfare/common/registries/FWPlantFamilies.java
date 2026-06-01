package nokunami.floral_warfare.common.registries;

import net.minecraft.ChatFormatting;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWPlantFamilies {

    public static final DeferredRegister<PlantFamily> FAMILY = DeferredRegister.create(FWCustomRegistries.PLANT_FAMILY_KEY, FWID);

    public static final RegistryObject<PlantFamily> FILA_MINT = register("fila_mint", ChatFormatting.AQUA, FWEntityTypeTags.FILA_MINT, FWDamageTags.FILA_MINT_WEAK, FWDamageTags.FILA_MINT_RESIST, FWDamageTags.FILA_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> REINFORCE_MINT = register("reinforce_mint", ChatFormatting.GOLD, FWEntityTypeTags.REINFORCE_MINT, FWDamageTags.REINFORCE_MINT_WEAK, FWDamageTags.REINFORCE_MINT_RESIST, FWDamageTags.REINFORCE_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> BOMBARD_MINT = register("bombard_mint", ChatFormatting.GOLD, FWEntityTypeTags.BOMBARD_MINT, FWDamageTags.BOMBARD_MINT_WEAK, FWDamageTags.BOMBARD_MINT_RESIST, FWDamageTags.BOMBARD_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> ARMA_MINT = register("arma_mint", ChatFormatting.DARK_RED, FWEntityTypeTags.ARMA_MINT, FWDamageTags.ARMA_MINT_WEAK, FWDamageTags.ARMA_MINT_RESIST, FWDamageTags.ARMA_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> CONTAIN_MINT = register("contain_mint", ChatFormatting.GRAY, FWEntityTypeTags.CONTAIN_MINT, FWDamageTags.CONTAIN_MINT_WEAK, FWDamageTags.CONTAIN_MINT_RESIST, FWDamageTags.CONTAIN_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> SPEAR_MINT = register("spear_mint", ChatFormatting.DARK_GRAY, FWEntityTypeTags.SPEAR_MINT, FWDamageTags.SPEAR_MINT_WEAK, FWDamageTags.SPEAR_MINT_RESIST, FWDamageTags.SPEAR_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> PEPPER_MINT = register("pepper_mint", ChatFormatting.RED, FWEntityTypeTags.PEPPER_MINT, FWDamageTags.PEPPER_MINT_WEAK, FWDamageTags.PEPPER_MINT_RESIST, FWDamageTags.PEPPER_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> ENCHANT_MINT = register("enchant_mint", ChatFormatting.LIGHT_PURPLE, FWEntityTypeTags.ENCHANT_MINT, FWDamageTags.ENCHANT_MINT_WEAK, FWDamageTags.ENCHANT_MINT_RESIST, FWDamageTags.ENCHANT_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> WINTER_MINT = register("winter_mint", ChatFormatting.BLUE, FWEntityTypeTags.WINTER_MINT, FWDamageTags.WINTER_MINT_WEAK, FWDamageTags.WINTER_MINT_RESIST, FWDamageTags.WINTER_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> APPEASE_MINT = register("appease_mint", ChatFormatting.GREEN, FWEntityTypeTags.APPEASE_MINT, FWDamageTags.APPEASE_MINT_WEAK, FWDamageTags.APPEASE_MINT_RESIST, FWDamageTags.APPEASE_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> AIL_MINT = register("ail_mint", ChatFormatting.DARK_PURPLE, FWEntityTypeTags.AIL_MINT, FWDamageTags.AIL_MINT_WEAK, FWDamageTags.AIL_MINT_RESIST, FWDamageTags.AIL_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> ENFORCE_MINT = register("enforce_mint", ChatFormatting.DARK_GREEN, FWEntityTypeTags.ENFORCE_MINT, FWDamageTags.ENFORCE_MINT_WEAK, FWDamageTags.ENFORCE_MINT_RESIST, FWDamageTags.ENFORCE_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> CONCEAL_MINT = register("conceal_mint", ChatFormatting.DARK_PURPLE, FWEntityTypeTags.CONCEAL_MINT, FWDamageTags.CONCEAL_MINT_WEAK, FWDamageTags.CONCEAL_MINT_RESIST, FWDamageTags.CONCEAL_MINT_IMMUNE);
    public static final RegistryObject<PlantFamily> ENLIGHTEN_MINT = register("enlighten_mint", ChatFormatting.YELLOW, FWEntityTypeTags.ENLIGHTEN_MINT, FWDamageTags.ENLIGHTEN_MINT_WEAK, FWDamageTags.ENLIGHTEN_MINT_RESIST, FWDamageTags.ENLIGHTEN_MINT_IMMUNE);

    public static RegistryObject<PlantFamily> register(String id, ChatFormatting formatting, TagKey<EntityType<?>> tagKey, TagKey<DamageType> weak, TagKey<DamageType> resist, TagKey<DamageType> immune) {
        return register(id, formatting.getColor(), tagKey, weak, resist, immune);
    }
    public static RegistryObject<PlantFamily> register(String id, int textColor, TagKey<EntityType<?>> tagKey, TagKey<DamageType> weak, TagKey<DamageType> resist, TagKey<DamageType> immune) {
        return FAMILY.register(id, () -> new PlantFamily(textColor, tagKey, weak, resist, immune));
    }

    public static void register(IEventBus eventBus) { FAMILY.register(eventBus); }
}
