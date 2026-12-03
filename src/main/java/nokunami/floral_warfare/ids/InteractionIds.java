package nokunami.floral_warfare.ids;

public class InteractionIds {
    // Block
    public static FWId occupiedPot = FWId.block("pot.occupied", "Pot is occupied");

    public static FWId zenBeaconFailedHealth = FWId.block("zen_beacon.failed_activation_health", "This Beacon needs to be repaired!");
    public static FWId zenBeaconDeactivated = FWId.block("zen_beacon.raid_deactivation", "This Beacon is in a active raid!");
    public static FWId zenBeaconActivated = FWId.block("zen_beacon.failed_activation", "Theres a active Beacon nearby!");

    // EntityInteractIds
    public static FWId plantSit = FWId.entity("plant_sit_desc", "Waiting");
    public static FWId plantUnSit = FWId.entity("plant_unsit_desc", "Following");
    public static FWId plantSleepInteract = FWId.entity("plant_sleep_interact", "%s is asleep.");

    public static FWId plantAggroTrue = FWId.entity("plant_aggro_true_desc", "Aggressive.");
    public static FWId plantAggroFalse = FWId.entity("plant_aggro_false_desc", "Neutral");

    public static FWId plantSwooned = FWId.entity("plant_fallen", "%s has Fallen (%s)");
    public static FWId bombardMintCooldown = FWId.entity("bombard_mint_cooldown", "%s is on cooldown.");

    public static FWId upgradePlant = FWId.entity("upgrade_plant_mismatch", "%s needs to be planted on %s");
    public static FWId cobCannonFailedUpgrade = FWId.entity("cob_cannon_upgrade_failed", "%s needs to be planted on 2 %s");
    public static FWId upgradeFailedLevel = FWId.entity("insufficeint_exp_upgrade_failed", "%s does not have enough experience to upgrade to %s");

    public static FWId shoveledDeadPlant = FWId.entity("dead_shovel_failed", "Plant needs to be revived first!");
    public static FWId shoveledNotOwnedPlant = FWId.entity("entity.not_owned_shovel_failed", "You do not own this plant!");
    public static FWId mitosisAlreadyStarted = FWId.entity("interact_mitosis_already_started", "%s is currently under going mitosis.");
    public static FWId mitosisCooldown = FWId.entity("interact_mitosis_cooldown", "%s's mitosis is on cooldown for %s.");
    public static FWId mitosisNotPotted = FWId.entity("interact_mitosis_not_potted", "%s needs to be on a compatible pot to perform mitosis.");
    public static FWId mitosisNotAllowed = FWId.entity("interact_mitosis_not_allowed", "%s cannot perform mitosis.");

    public static FWId planternInteractFailed = FWId.entity("plantern_interact_failed", "Requires %s for Radiant Sun.");

    public static void init() { }
}