package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWDamageTags {
    public static final TagKey<DamageType> PLANT_WEAK = FWDamageType("damage/weak/general_weak");
    public static final TagKey<DamageType> FILA_MINT_WEAK = FWDamageType("damage/weak/fila_mint_weak");
    public static final TagKey<DamageType> REINFORCE_MINT_WEAK = FWDamageType("damage/weak/reinforce_mint_weak");
    public static final TagKey<DamageType> BOMBARD_MINT_WEAK = FWDamageType("damage/weak/bombard_mint_weak");
    public static final TagKey<DamageType> ARMA_MINT_WEAK = FWDamageType("damage/weak/arma_mint_weak");
    public static final TagKey<DamageType> CONTAIN_MINT_WEAK = FWDamageType("damage/weak/contain_mint_weak");
    public static final TagKey<DamageType> SPEAR_MINT_WEAK = FWDamageType("damage/weak/spear_mint_weak");
    public static final TagKey<DamageType> PEPPER_MINT_WEAK = FWDamageType("damage/weak/pepper_mint_weak");
    public static final TagKey<DamageType> ENCHANT_MINT_WEAK = FWDamageType("damage/weak/enchant_mint_weak");
    public static final TagKey<DamageType> WINTER_MINT_WEAK = FWDamageType("damage/weak/winter_mint_weak");
    public static final TagKey<DamageType> APPEASE_MINT_WEAK = FWDamageType("damage/weak/appease_mint_weak");
    public static final TagKey<DamageType> AIL_MINT_WEAK = FWDamageType("damage/weak/ail_mint_weak");
    public static final TagKey<DamageType> ENFORCE_MINT_WEAK = FWDamageType("damage/weak/enforce_mint_weak");
    public static final TagKey<DamageType> CONCEAL_MINT_WEAK = FWDamageType("damage/weak/conceal_mint_weak");
    public static final TagKey<DamageType> ENLIGHTEN_MINT_WEAK = FWDamageType("damage/weak/enlighten_mint_weak");
    public static final TagKey<DamageType> PLANT_RESIST = FWDamageType("damage/resist/general_resist");
    public static final TagKey<DamageType> FILA_MINT_RESIST = FWDamageType("damage/resist/fila_mint_resist");
    public static final TagKey<DamageType> REINFORCE_MINT_RESIST = FWDamageType("damage/resist/reinforce_mint_resist");
    public static final TagKey<DamageType> BOMBARD_MINT_RESIST = FWDamageType("damage/resist/bombard_mint_resist");
    public static final TagKey<DamageType> ARMA_MINT_RESIST = FWDamageType("damage/resist/arma_mint_resist");
    public static final TagKey<DamageType> CONTAIN_MINT_RESIST = FWDamageType("damage/resist/contain_mint_resist");
    public static final TagKey<DamageType> SPEAR_MINT_RESIST = FWDamageType("damage/resist/spear_mint_resist");
    public static final TagKey<DamageType> PEPPER_MINT_RESIST = FWDamageType("damage/resist/pepper_mint_resist");
    public static final TagKey<DamageType> ENCHANT_MINT_RESIST = FWDamageType("damage/resist/enchant_mint_resist");
    public static final TagKey<DamageType> WINTER_MINT_RESIST = FWDamageType("damage/resist/winter_mint_resist");
    public static final TagKey<DamageType> APPEASE_MINT_RESIST = FWDamageType("damage/resist/appease_mint_resist");
    public static final TagKey<DamageType> AIL_MINT_RESIST = FWDamageType("damage/resist/ail_mint_resist");
    public static final TagKey<DamageType> ENFORCE_MINT_RESIST = FWDamageType("damage/resist/enforce_mint_resist");
    public static final TagKey<DamageType> CONCEAL_MINT_RESIST = FWDamageType("damage/resist/conceal_mint_resist");
    public static final TagKey<DamageType> ENLIGHTEN_MINT_RESIST = FWDamageType("damage/resist/enlighten_mint_resist");
    public static final TagKey<DamageType> PLANT_IMMUNE = FWDamageType("damage/immune/general_immune");
    public static final TagKey<DamageType> FILA_MINT_IMMUNE = FWDamageType("damage/immune/fila_mint_immune");
    public static final TagKey<DamageType> REINFORCE_MINT_IMMUNE = FWDamageType("damage/immune/reinforce_mint_immune");
    public static final TagKey<DamageType> BOMBARD_MINT_IMMUNE = FWDamageType("damage/immune/bombard_mint_immune");
    public static final TagKey<DamageType> ARMA_MINT_IMMUNE = FWDamageType("damage/immune/arma_mint_immune");
    public static final TagKey<DamageType> CONTAIN_MINT_IMMUNE = FWDamageType("damage/immune/contain_mint_immune");
    public static final TagKey<DamageType> SPEAR_MINT_IMMUNE = FWDamageType("damage/immune/spear_mint_immune");
    public static final TagKey<DamageType> PEPPER_MINT_IMMUNE = FWDamageType("damage/immune/pepper_mint_immune");
    public static final TagKey<DamageType> ENCHANT_MINT_IMMUNE = FWDamageType("damage/immune/enchant_mint_immune");
    public static final TagKey<DamageType> WINTER_MINT_IMMUNE = FWDamageType("damage/immune/winter_mint_immune");
    public static final TagKey<DamageType> APPEASE_MINT_IMMUNE = FWDamageType("damage/immune/appease_mint_immune");
    public static final TagKey<DamageType> AIL_MINT_IMMUNE = FWDamageType("damage/immune/ail_mint_immune");
    public static final TagKey<DamageType> ENFORCE_MINT_IMMUNE = FWDamageType("damage/immune/enforce_mint_immune");
    public static final TagKey<DamageType> CONCEAL_MINT_IMMUNE = FWDamageType("damage/immune/conceal_mint_immune");
    public static final TagKey<DamageType> ENLIGHTEN_MINT_IMMUNE = FWDamageType("damage/immune/enlighten_mint_immune");
    public static final TagKey<DamageType> APPEASE_DAMAGE = FWDamageType("appease_damage");

    public static final TagKey<DamageType> BYPASS_ZOMBIE_ARMOR = FWDamageType("bypass_zombie_armor");

    public static TagKey<DamageType> FWDamageType(String path) {
        return baseDamageTypeTag(FWID, path);
    }

    public static TagKey<DamageType> baseDamageTypeTag(String id, String path) {
        return TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(id, path));
    }
}
