package nokunami.floral_warfare.data.provider;

import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageType;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWDamageTypesGen {
    public static void bootstrap(BootstapContext<DamageType> context) {
        context.register(FWDamageTypes.FILA, new DamageType(FWID + ".fila_damage", 0.1F));
        context.register(FWDamageTypes.REINFORCE, new DamageType(FWID + ".reinforce_damage", 0.1F));
        context.register(FWDamageTypes.BOMBARD, new DamageType(FWID + ".bombard_damage", 0.1F));
        context.register(FWDamageTypes.ARMA, new DamageType(FWID + ".arma_damage", 0.1F));
        context.register(FWDamageTypes.CONTAIN, new DamageType(FWID + ".contain_damage", 0.1F));
        context.register(FWDamageTypes.SPEAR, new DamageType(FWID + ".spear_damage", 0.1F, DamageEffects.POKING));
        context.register(FWDamageTypes.PEPPER, new DamageType(FWID + ".pepper_damage", 0.1F, DamageEffects.BURNING));
        context.register(FWDamageTypes.ENCHANT, new DamageType(FWID + ".enchant_damage", 0.1F));
        context.register(FWDamageTypes.WINTER, new DamageType(FWID + ".winter_damage", 0.1F, DamageEffects.FREEZING));
        context.register(FWDamageTypes.APPEASE, new DamageType(FWID + ".appease_damage", 0.1F));
        context.register(FWDamageTypes.SPORE, new DamageType(FWID + ".spore_damage", 0.1F));
        context.register(FWDamageTypes.FUME, new DamageType(FWID + ".fume_damage", 0.1F));
        context.register(FWDamageTypes.AIL, new DamageType(FWID + ".ail_damage", 0.1F));
        context.register(FWDamageTypes.ENFORCE, new DamageType(FWID + ".enforce_damage", 0.1F));
        context.register(FWDamageTypes.CONCEAL, new DamageType(FWID + ".conceal_damage", 0.1F));
        context.register(FWDamageTypes.ENLIGHTEN, new DamageType(FWID + ".enlighten_damage", 0.1F));

        context.register(FWDamageTypes.PLANT_NORMAL, new DamageType(FWID + ".plant_normal", 0.1F));
        context.register(FWDamageTypes.PLANT_BLAST, new DamageType(FWID + ".plant_blast", 0.1F));
        context.register(FWDamageTypes.PLANT_SMITE, new DamageType(FWID + ".plant_smite", 0.1F));
        context.register(FWDamageTypes.PLANT_FREEZE, new DamageType(FWID + ".plant_freeze", 0.1F));
        context.register(FWDamageTypes.PLANT_BURN, new DamageType(FWID + ".plant_burn", 0.1F));
        context.register(FWDamageTypes.PLANT_PIERCE, new DamageType(FWID + ".plant_pierce", 0.1F));
        context.register(FWDamageTypes.PLANT_MAGIC, new DamageType(FWID + ".plant_magic", 0.1F));
        context.register(FWDamageTypes.PLANT_FUME, new DamageType(FWID + ".plant_fume", 0.1F));
        context.register(FWDamageTypes.PLANT_ELECTRIC, new DamageType(FWID + ".plant_electric", 0.1F));
//        context.register(FWDamageTypes.PLANT_AILMENT, new DamageType(FWID + ".plant_ailment", 0.1F));
    }
}
