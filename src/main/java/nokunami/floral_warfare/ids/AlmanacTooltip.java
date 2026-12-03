package nokunami.floral_warfare.ids;

public class AlmanacTooltip {
    public static FWId health = FWId.almanacTooltip("health", "%s/%s");
    public static FWId healthDev = FWId.almanacTooltip("health_dev", "%s/%s");
    public static FWId absorption = FWId.almanacTooltip("absorption_amount", "(%s)");
    public static FWId experience = FWId.almanacTooltip("level", "Exp: %s");
    public static FWId maxLevel = FWId.almanacTooltip("level_maxed", "Exp: (MAX)");
    public static FWId actDelay = FWId.almanacTooltip("act_tick", "Action time: %s (%s)");
    public static FWId actionState = FWId.almanacTooltip("action_state", "Action State: %s");

    public static FWId plantTarget = FWId.almanacTooltip("plant_target", "Target: %s");
    public static FWId plantAllyTarget = FWId.almanacTooltip("plant_ally_target", "Ally Target: %s");

    public static FWId solarBank = FWId.almanacTooltip("solar_bank", "Solar Bank: %s");

//    public static String multiHeadTarget = FWId.almanacTt("multi_head_target_");
//    public static String multiHeadTarget1 = FWId.almanacTt("multi_head_target_1");
//    public static String multiHeadTarget2 = FWId.almanacTt("multi_head_target_2");

    public static void init() { }
}
