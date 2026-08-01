package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWDamageTypes {

    public static final ResourceKey<DamageType> FILA = register("fila_damage");
    public static final ResourceKey<DamageType> REINFORCE = register("reinforce_damage");
    public static final ResourceKey<DamageType> BOMBARD = register("bombard_damage");
    public static final ResourceKey<DamageType> ARMA = register("arma_damage");
    public static final ResourceKey<DamageType> CONTAIN = register("contain_damage");
    public static final ResourceKey<DamageType> SPEAR = register("spear_damage");
    public static final ResourceKey<DamageType> PEPPER = register("pepper_damage");
    public static final ResourceKey<DamageType> ENCHANT = register("enchant_damage");
    public static final ResourceKey<DamageType> WINTER = register("winter_damage");
    public static final ResourceKey<DamageType> APPEASE = register("appease_damage");
    public static final ResourceKey<DamageType> SPORE = register("spore");
    public static final ResourceKey<DamageType> FUME = register("fume");
    public static final ResourceKey<DamageType> AIL = register("ail_damage");
    public static final ResourceKey<DamageType> ENFORCE = register("enforce_damage");
    public static final ResourceKey<DamageType> CONCEAL = register("conceal_damage");
    public static final ResourceKey<DamageType> ENLIGHTEN = register("enlighten_damage");
    
    public static final ResourceKey<DamageType> PLANT_NORMAL = register("plant_normal");
    public static final ResourceKey<DamageType> PLANT_BLAST = register("plant_blast");
    public static final ResourceKey<DamageType> PLANT_SMITE = register("plant_smite");
    public static final ResourceKey<DamageType> PLANT_FREEZE = register("plant_freeze");
    public static final ResourceKey<DamageType> PLANT_BURN = register("plant_burn");
    public static final ResourceKey<DamageType> PLANT_PIERCE = register("plant_pierce");
    public static final ResourceKey<DamageType> PLANT_MAGIC = register("plant_magic");
    public static final ResourceKey<DamageType> PLANT_FUME = register("plant_fume");
    public static final ResourceKey<DamageType> PLANT_ELECTRIC = register("plant_electric");
//    public static final ResourceKey<DamageType> PLANT_AILMENT = register("plant_ailment");

    public static final ResourceKey<DamageType> EAT = register("eat");
    public static final ResourceKey<DamageType> CRASH = register("crash");
    public static final ResourceKey<DamageType> SMASH = register("smash");

    private static ResourceKey<DamageType> register(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, FloralWarfare.fwId(name));
    }
}
