package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWEntityTypeTags {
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
    public static final TagKey<EntityType<?>> AQUATIC_TAMED_LAND_PLANT = FWEntityType("aquatic_tamed_land_plant");
    public static final TagKey<EntityType<?>> UNCHOMPABLE = FWEntityType("unchompable");
    public static final TagKey<EntityType<?>> IS_NOT_TAMABLE = FWEntityType("is_not_tamable");
    public static final TagKey<EntityType<?>> SLEEPS_DURING_DAY = FWEntityType("sleeps_during_day");
    public static final TagKey<EntityType<?>> SLEEPS_DURING_NIGHT = FWEntityType("sleeps_during_night");
    public static final TagKey<EntityType<?>> SLEEPS_DURING_CLOUDY_DAY = FWEntityType("sleeps_during_cloudy_day");
    public static final TagKey<EntityType<?>> CHEERFUL_BLACKLIST = FWEntityType("personality/cheerful_blacklist");
    public static final TagKey<EntityType<?>> COURAGEOUS_BLACKLIST = FWEntityType("personality/courageous_blacklist");
    public static final TagKey<EntityType<?>> DETERMINED_BLACKLIST = FWEntityType("personality/determined_blacklist");
    public static final TagKey<EntityType<?>> INSECURE_BLACKLIST = FWEntityType("personality/insecure_blacklist");
    public static final TagKey<EntityType<?>> NARCISSISTIC_BLACKLIST = FWEntityType("personality/narcissistic_blacklist");
    public static final TagKey<EntityType<?>> NEUROTIC_BLACKLIST = FWEntityType("personality/neurotic_blacklist");
    public static final TagKey<EntityType<?>> CHEER_UP_OTHERS = FWEntityType("personality/cheer_up_others");
    public static final TagKey<EntityType<?>> CONCEAL_MINT_EMPOWERER = FWEntityType("conceal_mint_empowerer");

//    public static final TagKey<EntityType<?>> NORMAL_SPROUT_POOL = FWEntityType("sprout_pool/normal_sprout_pool");
//    public static final TagKey<EntityType<?>> PEA_SPROUT_POOL = FWEntityType("sprout_pool/pea_sprout_pool");
//    public static final TagKey<EntityType<?>> SHROOM_SPROUT_POOL = FWEntityType("sprout_pool/shroom_sprout_pool");

    public static final TagKey<EntityType<?>> PLANTS = FWEntityType("plants");

    public static final TagKey<EntityType<?>> UPGRADE_PLANTS = FWEntityType("upgrade_plants");

    public static final TagKey<EntityType<?>> INSTANT_PLANT_DAMAGE_REDUCTION = FWEntityType("instant_plant_damage_reduction");

    public static final TagKey<EntityType<?>> MALLET_BLACKLIST = FWEntityType("mallet_blacklist");

    public static final TagKey<EntityType<?>> MITOSIS_BLACKLIST = FWEntityType("mitosis_blacklist");

    public static final TagKey<EntityType<?>> FRIENDLY_FIRE_PLAYER_PROTECTION = baseEntityTypeTag("friendlyfire", "player_protection");

    public static final TagKey<EntityType<?>> JNE_PHANTASM_HULL_PROTECTS_BLACKLIST = baseEntityTypeTag("netherexp", "phantasm_hull_protects_blacklist");

    public static final TagKey<EntityType<?>> SCHD_SCULK_ENTITIES = baseEntityTypeTag("sculkhorde", "sculk_entity");

    public static TagKey<EntityType<?>> FWEntityType(String path) { return baseEntityTypeTag(FWID, path); }

    public static TagKey<EntityType<?>> baseEntityTypeTag(String id, String path) {
        return TagKey.create(Registries.ENTITY_TYPE, fwId(id, path));
    }
}
