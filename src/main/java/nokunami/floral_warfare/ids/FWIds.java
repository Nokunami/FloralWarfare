package nokunami.floral_warfare.ids;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWIds {

    public static String entity(String path) { return "entity." + FWID + "." + path; }
    public static String tab(String path) { return "itemGroup." + FWID + "." + path; }
    public static String item(String path) { return "item." + FWID + "." + path; }
    public static String block(String path) { return "block." + FWID + "." + path; }
    public static String menu(String path) { return "menu." + FWID + "." + path; }
    public static String almanacTt(String path) { return "almanac_tooltip." + FWID + "." + path; }
}
