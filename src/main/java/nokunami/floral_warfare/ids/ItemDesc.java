package nokunami.floral_warfare.ids;

public class ItemDesc {

//    public static String packetSunCost = FWId.item("packet.sun_cost");
//    public static String packetSunCostDiscount = FWId.item("packet.sun_cost");
//    public static String plantCosmetic = FWId.item(".cosmetic_type");
//    public static String sunPouchCount = FWId.item(".sun_pouch.sun_count");
//    public static String sunPouchCount_ = FWId.item(".sun_pouch.sun_count_");
//    public static String sunPouchCount_1 = FWId.item(".sun_pouch.sun_count_1");
//    public static String sunPouchInsert = FWId.item(".sun_pouch.insert_desc");
//    public static String sunPouchTake = FWId.item(".sun_pouch.take_out_desc");
//    public static String wateringCanLevel = FWId.item(".watering_can.level");
//    public static String wateringCanFill = FWId.item(".watering_can.fill");

    public static FWId packetSunCost = FWId.itemDesc("packet.sun_cost", "Sun Cost: %s");
    public static FWId packetSunCostDiscount = FWId.itemDesc("packet.sun_cost_with_discount", "Sun Cost: %s (%s)");
    public static FWId plantCosmetic = FWId.itemDesc(".cosmetic_type", "Cosmetic Type: %s");
    public static FWId sunPouchCount = FWId.itemDesc(".sun_pouch.sun_count", "Sun: %s / %s");
    public static FWId sunPouchInsert = FWId.itemDesc(".sun_pouch.insert_desc", "[Left Click] to insert.");
    public static FWId sunPouchTake = FWId.itemDesc(".sun_pouch.take_out_desc", "[Right Click] to take out.");
    public static FWId wateringCanLevel = FWId.itemDesc(".watering_can.level", "Water Level: %s / %s");
    public static FWId wateringCanFill = FWId.itemDesc(".watering_can.fill", "[Left Click] to fill.");

    public static void init() { }
}