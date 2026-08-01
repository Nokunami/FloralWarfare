package nokunami.floral_warfare;

import net.minecraft.resources.ResourceLocation;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWIds {

    public static class Jade {

        public static final ResourceLocation FW_PLANT_MORAL = FW("plant_morale");
        public static final ResourceLocation FW_PLANT_FAMILY = FW("plant_family");
        public static final ResourceLocation FW_PLANT_INFO = FW("plant_info");
        public static final ResourceLocation FW_SUN_PRODUCER_INFO = FW("sun_producer");
        public static final ResourceLocation FW_PLANT_GARDENER = FW("plant_gardener");
        public static final ResourceLocation FW_PLANT_PERSONALITY_DEBUG = FW("plant_personality_debug_info");
        public static final ResourceLocation FW_STATUS_BUFFS = FW("status");

        public static class Tooltip {
            public static final String morale = tooltip("morale");
            public static final String moraleTemp = tooltip("temp_morale");

            public static final String age = tooltip("age");

            public static final String exp = tooltip("plant_exp");
            public static final String expMaxed = tooltip("plant_exp_maxed");

            public static final String gardenerName = tooltip("gardenr");

            public static final String solarBank = tooltip("solar_bank");
            public static final String accumulationTime = tooltip("accumulation_time");
            public static final String sunProductionPaused = tooltip("sun_production_paused");

            static String tooltip(String path) { return "jade." + FWID + "." + path; }
        }

        static ResourceLocation FW(String path) { return FloralWarfare.fwId(path); }
        static ResourceLocation MC(String path) { return ResourceLocation.parse(path); }
    }

    public static class Interaction {
        public static String occupiedPot = block("pot.occupied");
        public static String upgradePlant = entity("upgrade_plant_mismatch");
        public static String cobCannonFailedUpgrade = entity("cob_cannon_upgrade_failed");
        public static String upgradeFailedLevel = entity("insufficeint_exp_upgrade_failed");

        public static String zenBeaconFailedHealth = block("zen_beacon.failed_activation_health");
        public static String zenBeaconDeactivated = block("zen_beacon.raid_deactivation");
        public static String zenBeaconActivated = block("zen_beacon.failed_activation");

        public static String shoveledDeadPlant = block("entity.dead_shovel_failed");
        public static String shoveledNotOwnedPlant = block("entity.not_owned_shovel_failed");
    }

    public static class Event {
        public static String gardenRaid = "event.floral_warfare.garden_raid.zombies_remaining";
    }

    public static class Tab {
        public static String plantItemsID = "floral_warfare_plant_items_tab";
        public static String plantItemsLang = tab("plant_items");

        public static String plantsID = "floral_warfare_plants_tab";
        public static String plantsLang = tab("plants");

        public static String zombieItemsID = "floral_warfare_zombie_items_tab";
        public static String zombieItemsLang = tab("zombie_items");

        public static String zombiesID = "floral_warfare_zombies_tab";
        public static String zombiesLang = tab("zombies");
    }

    public static class ItemDescriptions {
        public static String sunCost = item("packet.sun_cost");
        public static String plantCosmetic = item(".cosmetic_type");
        public static String sunPouchCount = item(".sun_pouch.sun_count");
        public static String sunPouchCount_ = item(".sun_pouch.sun_count_");
        public static String sunPouchCount_1 = item(".sun_pouch.sun_count_1");
        public static String sunPouchInsert = item(".sun_pouch.insert_desc");
        public static String sunPouchTake = item(".sun_pouch.take_out_desc");
        public static String wateringCanLevel = item(".watering_can.level");
    }

    public static class Entity {
        public static String plantSit = entity("plant_sit_desc");
        public static String plantUnSit = entity("plant_unsit_desc");
        public static String plantSleepInteract = entity("plant_sleep_interact");

        public static String plantSwooned = entity("plant_fallen");
        public static String bombardMintCooldown = entity("bombard_mint_cooldown");
    }

    public static class AlmanacTooltip {
        public static String health = almanacTt("health");
        public static String healthDev = almanacTt("health_dev");
        public static String absorption = almanacTt("absorption_amount");
        public static String experience = almanacTt("level");
        public static String maxLevel = almanacTt("level_maxed");
        public static String actDelay = almanacTt("act_tick");

        public static String plantTarget = almanacTt("plant_target_");

        public static String multiHeadTarget = almanacTt("multi_head_target_");
        public static String multiHeadTarget1 = almanacTt("multi_head_target_1");
        public static String multiHeadTarget2 = almanacTt("multi_head_target_2");
    }

    public static class Inventory {
        public static String zenBeacon = menu("zen_beacon");
    }

    static String entity(String path) { return "entity." + FWID + "." + path; }
    static String tab(String path) { return "itemGroup." + FWID + "." + path; }
    static String item(String path) { return "item." + FWID + "." + path; }
    static String block(String path) { return "block." + FWID + "." + path; }
    static String menu(String path) { return "menu." + FWID + "." + path; }
    static String almanacTt(String path) { return "almanac_tooltip." + FWID + "." + path; }
}
