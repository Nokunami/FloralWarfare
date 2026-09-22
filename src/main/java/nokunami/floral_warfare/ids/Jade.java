package nokunami.floral_warfare.ids;

import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class Jade {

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

        static String tooltip(String path) {
            return "jade." + FWID + "." + path;
        }
    }

    static ResourceLocation FW(String path) {
        return FloralWarfare.fwId(path);
    }

    static ResourceLocation MC(String path) {
        return ResourceLocation.parse(path);
    }
}
