package nokunami.floral_warfare.ids;

public class InteractionIds {
    // Block
    public static String occupiedPot = FWIds.block("pot.occupied");

    public static String zenBeaconFailedHealth = FWIds.block("zen_beacon.failed_activation_health");
    public static String zenBeaconDeactivated = FWIds.block("zen_beacon.raid_deactivation");
    public static String zenBeaconActivated = FWIds.block("zen_beacon.failed_activation");

    // Entity
    public static String upgradePlant = FWIds.entity("upgrade_plant_mismatch");
    public static String cobCannonFailedUpgrade = FWIds.entity("cob_cannon_upgrade_failed");
    public static String upgradeFailedLevel = FWIds.entity("insufficeint_exp_upgrade_failed");

    public static String shoveledDeadPlant = FWIds.entity("dead_shovel_failed");
    public static String shoveledNotOwnedPlant = FWIds.entity("entity.not_owned_shovel_failed");
    public static String mitosisAlreadyStarted = FWIds.entity("interact_mitosis_already_started");
    public static String mitosisCooldown = FWIds.entity("interact_mitosis_cooldown");
    public static String mitosisNotPotted = FWIds.entity("interact_mitosis_not_potted");
    public static String mitosisNotAllowed = FWIds.entity("interact_mitosis_not_allowed");
}
