package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWDamageTypesTagGen extends DamageTypeTagsProvider {
    public FWDamageTypesTagGen(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper helper) {
        super(output, lookupProvider, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(DamageTypeTags.BYPASSES_COOLDOWN)
//                .addOptional(FWDamageTypes.FILA.location())
//                .addOptional(FWDamageTypes.REINFORCE.location())
//                .addOptional(FWDamageTypes.BOMBARD.location())
//                .addOptional(FWDamageTypes.ARMA.location())
//                .addOptional(FWDamageTypes.CONTAIN.location())
//                .addOptional(FWDamageTypes.SPEAR.location())
//                .addOptional(FWDamageTypes.PEPPER.location())
//                .addOptional(FWDamageTypes.ENCHANT.location())
//                .addOptional(FWDamageTypes.WINTER.location())
//                .addOptional(FWDamageTypes.APPEASE.location())
//                .addOptional(FWDamageTypes.SPORE.location())
//                .addOptional(FWDamageTypes.FUME.location())
//                .addOptional(FWDamageTypes.AIL.location())
//                .addOptional(FWDamageTypes.ENFORCE.location())
//                .addOptional(FWDamageTypes.CONCEAL.location())
//                .addOptional(FWDamageTypes.ENLIGHTEN.location())
                .addOptional(FWDamageTypes.PLANT_NORMAL.location())
                .addOptional(FWDamageTypes.PLANT_CHOMP.location())
                .addOptional(FWDamageTypes.PLANT_BLAST.location())
                .addOptional(FWDamageTypes.PLANT_SMITE.location())
                .addOptional(FWDamageTypes.PLANT_FREEZE.location())
                .addOptional(FWDamageTypes.PLANT_BURN.location())
                .addOptional(FWDamageTypes.PLANT_PIERCE.location())
                .addOptional(FWDamageTypes.PLANT_MAGIC.location())
                .addOptional(FWDamageTypes.PLANT_FUME.location())
                .addOptional(FWDamageTypes.PLANT_ELECTRIC.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
                .addOptional(FWDamageTypes.PLANT_SHADOW.location())

                .addOptional(FWDamageTypes.ZOMBIE_EAT.location())
                .addOptional(FWDamageTypes.ZOMBIE_CRASH.location())
                .addOptional(FWDamageTypes.ZOMBIE_SMASH.location())
        ;

        tag(DamageTypeTags.NO_IMPACT)
//                .addOptional(FWDamageTypes.FILA.location())
//                .addOptional(FWDamageTypes.REINFORCE.location())
//                .addOptional(FWDamageTypes.BOMBARD.location())
//                .addOptional(FWDamageTypes.ARMA.location())
//                .addOptional(FWDamageTypes.CONTAIN.location())
//                .addOptional(FWDamageTypes.SPEAR.location())
//                .addOptional(FWDamageTypes.PEPPER.location())
//                .addOptional(FWDamageTypes.ENCHANT.location())
//                .addOptional(FWDamageTypes.WINTER.location())
//                .addOptional(FWDamageTypes.APPEASE.location())
//                .addOptional(FWDamageTypes.SPORE.location())
//                .addOptional(FWDamageTypes.FUME.location())
//                .addOptional(FWDamageTypes.AIL.location())
//                .addOptional(FWDamageTypes.ENFORCE.location())
//                .addOptional(FWDamageTypes.CONCEAL.location())
//                .addOptional(FWDamageTypes.ENLIGHTEN.location())

                .addOptional(FWDamageTypes.PLANT_NORMAL.location())
                .addOptional(FWDamageTypes.PLANT_CHOMP.location())
//                .addOptional(FWDamageTypes.PLANT_BLAST.location())
                .addOptional(FWDamageTypes.PLANT_SMITE.location())
                .addOptional(FWDamageTypes.PLANT_FREEZE.location())
                .addOptional(FWDamageTypes.PLANT_BURN.location())
                .addOptional(FWDamageTypes.PLANT_PIERCE.location())
                .addOptional(FWDamageTypes.PLANT_MAGIC.location())
                .addOptional(FWDamageTypes.PLANT_FUME.location())
                .addOptional(FWDamageTypes.PLANT_ELECTRIC.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
                .addOptional(FWDamageTypes.PLANT_SHADOW.location())
        ;

        tag(DamageTypeTags.BYPASSES_ARMOR)
//                .addOptional(FWDamageTypes.AIL.location())
//                .addOptional(FWDamageTypes.ENCHANT.location())
//                .addOptional(FWDamageTypes.ENLIGHTEN.location())

                .addOptional(FWDamageTypes.PLANT_PIERCE.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
        ;

        tag(DamageTypeTags.BYPASSES_ENCHANTMENTS)
//                .addOptional(FWDamageTypes.AIL.location())
//                .addOptional(FWDamageTypes.ENCHANT.location())
//                .addOptional(FWDamageTypes.ENLIGHTEN.location())

                .addOptional(FWDamageTypes.PLANT_SMITE.location())
                .addOptional(FWDamageTypes.PLANT_MAGIC.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
        ;

        tag(DamageTypeTags.BYPASSES_SHIELD)
//                .addOptional(FWDamageTypes.FUME.location())
//                .addOptional(FWDamageTypes.AIL.location())

                .addOptional(FWDamageTypes.PLANT_FUME.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
        ;

        tag(DamageTypeTags.BYPASSES_RESISTANCE)
//                .addOptional(FWDamageTypes.AIL.location())
//                .addOptional(FWDamageTypes.ENCHANT.location())
//                .addOptional(FWDamageTypes.ENLIGHTEN.location())

                .addOptional(FWDamageTypes.PLANT_MAGIC.location())
                .addOptional(FWDamageTypes.PLANT_POISON.location())
        ;

        tag(FWDamageTags.PLANT_WEAK)
                .addOptionalTag(DamageTypeTags.IS_FIRE.location())
                .addOptional(FWDamageTypes.ZOMBIE_SMASH.location())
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

        tag(DamageTypeTags.IS_FREEZING)
//                .addOptional(FWDamageTypes.WINTER.location())
                .addOptional(FWDamageTypes.PLANT_FREEZE.location())
        ;
        tag(DamageTypeTags.IS_FIRE)
//                .addOptional(FWDamageTypes.PEPPER.location())
                .addOptional(FWDamageTypes.PLANT_BURN.location())
        ;
        tag(DamageTypeTags.IS_EXPLOSION)
//                .addOptional(FWDamageTypes.BOMBARD.location())
                .addOptional(FWDamageTypes.PLANT_BLAST.location())
        ;
    }
}
