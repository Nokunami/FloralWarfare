package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWDamageTypesTagGen extends DamageTypeTagsProvider {
    public FWDamageTypesTagGen(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper helper) {
        super(output, lookupProvider, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(DamageTypeTags.BYPASSES_COOLDOWN)
                .addOptionalTag(FWDamageTypes.FILA.location())
                .addOptionalTag(FWDamageTypes.REINFORCE.location())
                .addOptionalTag(FWDamageTypes.BOMBARD.location())
                .addOptionalTag(FWDamageTypes.ARMA.location())
                .addOptionalTag(FWDamageTypes.CONTAIN.location())
                .addOptionalTag(FWDamageTypes.SPEAR.location())
                .addOptionalTag(FWDamageTypes.PEPPER.location())
                .addOptionalTag(FWDamageTypes.ENCHANT.location())
                .addOptionalTag(FWDamageTypes.WINTER.location())
                .addOptionalTag(FWDamageTypes.APPEASE.location())
                .addOptionalTag(FWDamageTypes.SPORE.location())
                .addOptionalTag(FWDamageTypes.FUME.location())
                .addOptionalTag(FWDamageTypes.AIL.location())
                .addOptionalTag(FWDamageTypes.ENFORCE.location())
                .addOptionalTag(FWDamageTypes.CONCEAL.location())
                .addOptionalTag(FWDamageTypes.ENLIGHTEN.location())

                .addOptionalTag(FWDamageTypes.PLANT_NORMAL.location())
                .addOptionalTag(FWDamageTypes.PLANT_BLAST.location())
                .addOptionalTag(FWDamageTypes.PLANT_SMITE.location())
                .addOptionalTag(FWDamageTypes.PLANT_FREEZE.location())
                .addOptionalTag(FWDamageTypes.PLANT_BURN.location())
                .addOptionalTag(FWDamageTypes.PLANT_PIERCE.location())
                .addOptionalTag(FWDamageTypes.PLANT_MAGIC.location())
                .addOptionalTag(FWDamageTypes.PLANT_FUME.location())
        ;

        tag(DamageTypeTags.NO_IMPACT)
                .addOptionalTag(FWDamageTypes.FILA.location())
                .addOptionalTag(FWDamageTypes.REINFORCE.location())
                .addOptionalTag(FWDamageTypes.BOMBARD.location())
                .addOptionalTag(FWDamageTypes.ARMA.location())
                .addOptionalTag(FWDamageTypes.CONTAIN.location())
                .addOptionalTag(FWDamageTypes.SPEAR.location())
                .addOptionalTag(FWDamageTypes.PEPPER.location())
                .addOptionalTag(FWDamageTypes.ENCHANT.location())
                .addOptionalTag(FWDamageTypes.WINTER.location())
                .addOptionalTag(FWDamageTypes.APPEASE.location())
                .addOptionalTag(FWDamageTypes.SPORE.location())
                .addOptionalTag(FWDamageTypes.FUME.location())
                .addOptionalTag(FWDamageTypes.AIL.location())
                .addOptionalTag(FWDamageTypes.ENFORCE.location())
                .addOptionalTag(FWDamageTypes.CONCEAL.location())
                .addOptionalTag(FWDamageTypes.ENLIGHTEN.location())

                .addOptionalTag(FWDamageTypes.PLANT_NORMAL.location())
                .addOptionalTag(FWDamageTypes.PLANT_BLAST.location())
                .addOptionalTag(FWDamageTypes.PLANT_SMITE.location())
                .addOptionalTag(FWDamageTypes.PLANT_FREEZE.location())
                .addOptionalTag(FWDamageTypes.PLANT_BURN.location())
                .addOptionalTag(FWDamageTypes.PLANT_PIERCE.location())
                .addOptionalTag(FWDamageTypes.PLANT_MAGIC.location())
                .addOptionalTag(FWDamageTypes.PLANT_FUME.location())
        ;

        tag(DamageTypeTags.BYPASSES_ARMOR)
                .addOptionalTag(FWDamageTypes.AIL.location())
                .addOptionalTag(FWDamageTypes.ENCHANT.location())
                .addOptionalTag(FWDamageTypes.ENLIGHTEN.location())

                .addOptionalTag(FWDamageTypes.PLANT_PIERCE.location())
        ;

        tag(DamageTypeTags.BYPASSES_ENCHANTMENTS)
                .addOptionalTag(FWDamageTypes.AIL.location())
                .addOptionalTag(FWDamageTypes.ENCHANT.location())
                .addOptionalTag(FWDamageTypes.ENLIGHTEN.location())

                .addOptionalTag(FWDamageTypes.PLANT_SMITE.location())
        ;

        tag(DamageTypeTags.BYPASSES_SHIELD)
                .addOptionalTag(FWDamageTypes.FUME.location())
                .addOptionalTag(FWDamageTypes.AIL.location())

                .addOptionalTag(FWDamageTypes.PLANT_FUME.location())
        ;

        tag(DamageTypeTags.BYPASSES_RESISTANCE)
                .addOptionalTag(FWDamageTypes.AIL.location())
                .addOptionalTag(FWDamageTypes.ENCHANT.location())
                .addOptionalTag(FWDamageTypes.ENLIGHTEN.location())

                .addOptionalTag(FWDamageTypes.PLANT_MAGIC.location())
        ;

        tag(FWDamageTags.PLANT_WEAK)
                .addOptionalTag(DamageTypeTags.IS_FIRE.location())
                .addOptionalTag(FWDamageTypes.SMASH.location())
        ;

        tag(FWDamageTags.BOMBARD_MINT_RESIST)
                .addOptionalTag(DamageTypeTags.IS_EXPLOSION.location());
        tag(FWDamageTags.ENCHANT_MINT_RESIST)
                .addOptionalTag(DamageTypeTags.WITCH_RESISTANT_TO.location());

        tag(FWDamageTags.PEPPER_MINT_IMMUNE)
                .addOptionalTag(DamageTypeTags.IS_LIGHTNING.location());
        tag(FWDamageTags.PEPPER_MINT_IMMUNE)
                .addOptionalTag(DamageTypeTags.IS_FIRE.location());
        tag(FWDamageTags.WINTER_MINT_IMMUNE)
                .addOptionalTag(DamageTypeTags.IS_FREEZING);

        tag(DamageTypeTags.IS_FREEZING).addOptional(FWDamageTypes.WINTER.location());
        tag(DamageTypeTags.IS_FIRE).addOptional(FWDamageTypes.PEPPER.location());
        tag(DamageTypeTags.IS_EXPLOSION).addOptional(FWDamageTypes.BOMBARD.location());
    }
}
