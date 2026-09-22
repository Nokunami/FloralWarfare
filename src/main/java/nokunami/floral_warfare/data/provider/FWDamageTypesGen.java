package nokunami.floral_warfare.data.provider;

import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageType;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWDamageTypesGen {
    public static void bootstrap(BootstapContext<DamageType> context) {
//        context.register(FWDamageTypes.FILA, new DamageType(FWID + ".fila_damage", 0.1F));
//        context.register(FWDamageTypes.REINFORCE, new DamageType(FWID + ".reinforce_damage", 0.1F));
//        context.register(FWDamageTypes.BOMBARD, new DamageType(FWID + ".bombard_damage", 0.1F));
//        context.register(FWDamageTypes.ARMA, new DamageType(FWID + ".arma_damage", 0.1F));
//        context.register(FWDamageTypes.CONTAIN, new DamageType(FWID + ".contain_damage", 0.1F));
//        context.register(FWDamageTypes.SPEAR, new DamageType(FWID + ".spear_damage", 0.1F, DamageEffects.POKING));
//        context.register(FWDamageTypes.PEPPER, new DamageType(FWID + ".pepper_damage", 0.1F, DamageEffects.BURNING));
//        context.register(FWDamageTypes.ENCHANT, new DamageType(FWID + ".enchant_damage", 0.1F));
//        context.register(FWDamageTypes.WINTER, new DamageType(FWID + ".winter_damage", 0.1F, DamageEffects.FREEZING));
//        context.register(FWDamageTypes.APPEASE, new DamageType(FWID + ".appease_damage", 0.1F));
//        context.register(FWDamageTypes.SPORE, new DamageType(FWID + ".spore_damage", 0.1F));
//        context.register(FWDamageTypes.FUME, new DamageType(FWID + ".fume_damage", 0.1F));
//        context.register(FWDamageTypes.AIL, new DamageType(FWID + ".ail_damage", 0.1F));
//        context.register(FWDamageTypes.ENFORCE, new DamageType(FWID + ".enforce_damage", 0.1F));
//        context.register(FWDamageTypes.CONCEAL, new DamageType(FWID + ".conceal_damage", 0.1F));
//        context.register(FWDamageTypes.ENLIGHTEN, new DamageType(FWID + ".enlighten_damage", 0.1F));

        type(context, FWDamageTypes.PLANT_NORMAL, 0.1F);
        type(context, FWDamageTypes.PLANT_CHOMP, 0.5F);
        type(context, FWDamageTypes.PLANT_BLAST, 0.1F);
        type(context, FWDamageTypes.PLANT_SMITE, 0.1F);
        type(context, FWDamageTypes.PLANT_FREEZE, 0.1F, DamageEffects.FREEZING);
        type(context, FWDamageTypes.PLANT_BURN, 0.1F, DamageEffects.BURNING);
        type(context, FWDamageTypes.PLANT_PIERCE, 0.1F, DamageEffects.POKING);
        type(context, FWDamageTypes.PLANT_MAGIC, 0.1F);
        type(context, FWDamageTypes.PLANT_FUME, 0.1F);
        type(context, FWDamageTypes.PLANT_ELECTRIC, 0.1F);
        type(context, FWDamageTypes.PLANT_POISON, 0.1F);
        type(context, FWDamageTypes.PLANT_SHADOW, 0.1F, DamageEffects.HURT);

        type(context, FWDamageTypes.ZOMBIE_EAT, 0.25F);
        type(context, FWDamageTypes.ZOMBIE_CRASH, 0.25F);
        type(context, FWDamageTypes.ZOMBIE_SMASH, 0.25F);
    }

    protected static void type(BootstapContext<DamageType> context, ResourceKey<DamageType> type, float exhaustion, DamageEffects effects) {
        context.register(type, new DamageType(FWID + "." + type.location().getPath(), exhaustion, effects));
    }
    protected static void type(BootstapContext<DamageType> context, ResourceKey<DamageType> type, float exhaustion) {
        context.register(type, new DamageType(FWID + "." + type.location().getPath(), exhaustion));
    }
}
