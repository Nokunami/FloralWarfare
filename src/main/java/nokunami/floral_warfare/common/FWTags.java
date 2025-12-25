package nokunami.floral_warfare.common;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWTags {
    public static final TagKey<EntityType<?>> FILA_MINT = FWEntityType("fila_mint_plants");
    public static final TagKey<EntityType<?>> REINFORCE_MINT = FWEntityType("reinforce_mint_plants");
    public static final TagKey<EntityType<?>> BOMBARD_MINT = FWEntityType("bombard_mint_plants");
    public static final TagKey<EntityType<?>> ARMA_MINT = FWEntityType("arma_mint_plants");
    public static final TagKey<EntityType<?>> CONTAIN_MINT = FWEntityType("contain_mint_plants");
    public static final TagKey<EntityType<?>> SPEAR_MINT = FWEntityType("spear_mint_plants");
    public static final TagKey<EntityType<?>> PEPPER_MINT = FWEntityType("pepper_mint_plants");
    public static final TagKey<EntityType<?>> ENCHANT_MINT = FWEntityType("enchant_mint_plants");
    public static final TagKey<EntityType<?>> WINTER_MINT = FWEntityType("winter_mint_plants");
    public static final TagKey<EntityType<?>> APPEASE_MINT = FWEntityType("appease_mint_plants");
    public static final TagKey<EntityType<?>> AIL_MINT = FWEntityType("ail_mint_plants");
    public static final TagKey<EntityType<?>> ENFORCE_MINT = FWEntityType("enforce_mint_plants");
    public static final TagKey<EntityType<?>> CONCEAL_MINT = FWEntityType("conceal_mint_plants");
    public static final TagKey<EntityType<?>> ENLIGHTEN_MINT = FWEntityType("enlighten_mint_plants");

    public static final TagKey<EntityType<?>> THAWING_PLANTS = FWEntityType("thawing_plants");
    public static final TagKey<EntityType<?>> SOLAR_SLEEPER = FWEntityType("solar_sleeper");

    public static final TagKey<EntityType<?>> WALL_NUT_PRIORITY_1 = FWEntityType("wall_nut_priority_1");
    public static final TagKey<EntityType<?>> WALL_NUT_PRIORITY_0 = FWEntityType("wall_nut_priority_0");

    public static final TagKey<EntityType<?>> CAN_PLANT_ON = FWEntityType("can_plant_on");
    public static final TagKey<EntityType<?>> CAN_PLANT_AROUND = FWEntityType("can_plant_around");
    public static final TagKey<EntityType<?>> CANT_PLANT_ON = FWEntityType("cant_plant_on");
    public static final TagKey<EntityType<?>> CANT_PLANT_AROUND = FWEntityType("cant_plant_around");

    public static final TagKey<EntityType<?>> SOLID_ENTITY = FWEntityType("solid_entity");

    public static final TagKey<EntityType<?>> AQUATIC_PLANT = FWEntityType("aquatic_plant");

    public static final TagKey<EntityType<?>> UNCHOMPABLE = FWEntityType("unchompable");

    public static final TagKey<EntityType<?>> IS_NOT_TAMABLE = FWEntityType("is_not_tamable");

    public static final TagKey<EntityType<?>> SLEEPS_AT_DAY = FWEntityType("sleeps_at_day");
    public static final TagKey<EntityType<?>> SLEEPS_AT_NIGHT = FWEntityType("sleeps_at_night");

    public static final TagKey<EntityType<?>> CHEERFUL_BLACKLIST = FWEntityType("personality/cheerful_blacklist");
    public static final TagKey<EntityType<?>> COURAGEOUS_BLACKLIST = FWEntityType("personality/courageous_blacklist");
    public static final TagKey<EntityType<?>> DETERMINED_BLACKLIST = FWEntityType("personality/determined_blacklist");
    public static final TagKey<EntityType<?>> INSECURE_BLACKLIST = FWEntityType("personality/insecure_blacklist");
    public static final TagKey<EntityType<?>> NARCISSISTIC_BLACKLIST = FWEntityType("personality/narcissistic_blacklist");
    public static final TagKey<EntityType<?>> NEUROTIC_BLACKLIST = FWEntityType("personality/neurotic_blacklist");

    public static final TagKey<EntityType<?>> CHEER_UP_OTHERS = FWEntityType("personality/cheer_up_others");

    public static final TagKey<EntityType<?>> FRIENDLY_FIRE_PLAYER_PROTECTION = baseEntityTypeTag("friendlyfire", "player_protection");
    public static final TagKey<EntityType<?>> JNE_PHANTASM_HULL_PROTECTS_BLACKLIST = baseEntityTypeTag("netherexp", "phantasm_hull_protects_blacklist");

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

    public static final TagKey<Block> BLOCK_PLANT_TELEPORT_BLACKLIST = FWBlock("plant_block_teleport_blacklist");
    public static final TagKey<Fluid> FLUID_PLANT_TELEPORT_BLOCKLIST = FWFluid("plant_fluid_teleport_blacklist");

    public static final TagKey<Item> PACKET_CAN_PLANT_ON = FWItem("seed_packet/can_plant_on");
    public static final TagKey<Item> PACKET_CAN_PLANT_AROUND = FWItem("seed_packet/can_plant_around");

    public static final TagKey<Item> WATERING_CANS = FWItem("watering_cans");

    public static final TagKey<Item> CONES = FWItem("zombie/cones");
    public static final TagKey<Item> BUCKETS = FWItem("zombie/buckets");
    public static final TagKey<Item> MAGNETIC_ITEMS = FWItem("magnetic_items");
    public static final TagKey<Item> ALEXS_CAVES_MAGNETIC = baseItemTag("alexscaves", "ferromagnetic_items");

    public static final TagKey<PoiType> GARDEN_POI = FWPoiType("garden");


    public static TagKey<Block> FWBlock(String path) {
        return baseBlockTag(FWID, path);
    }
    public static TagKey<Fluid> FWFluid(String path) {
        return baseFluidTag(FWID, path);
    }
    public static TagKey<Item> FWItem(String path) {
        return baseItemTag(FWID, path);
    }
    public static TagKey<EntityType<?>> FWEntityType(String path) {
        return baseEntityTypeTag(FWID, path);
    }
    public static TagKey<DamageType> FWDamageType(String path) {
        return baseDamageTypeTag(FWID, path);
    }

    public static TagKey<PoiType> FWPoiType(String path) {
        return basePoiTypeTag(FWID, path);
    }

    private static TagKey<Block> baseBlockTag(String id, String path) {
        return TagKey.create(Registries.BLOCK, new ResourceLocation(id, path));
    }
    private static TagKey<Fluid> baseFluidTag(String id, String path) {
        return TagKey.create(Registries.FLUID, new ResourceLocation(id, path));
    }
    private static TagKey<Item> baseItemTag(String id, String path) {
        return TagKey.create(Registries.ITEM, new ResourceLocation(id, path));
    }
    private static TagKey<EntityType<?>> baseEntityTypeTag(String id, String path) {
        return TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(id, path));
    }
    private static TagKey<DamageType> baseDamageTypeTag(String id, String path) {
        return TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(id, path));
    }
    private static TagKey<PoiType> basePoiTypeTag(String id, String path) {
        return TagKey.create(Registries.POINT_OF_INTEREST_TYPE, new ResourceLocation(id, path));
    }
}
