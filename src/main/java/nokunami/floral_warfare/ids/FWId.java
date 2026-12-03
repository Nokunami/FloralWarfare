package nokunami.floral_warfare.ids;

import net.minecraftforge.common.data.LanguageProvider;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWId {
    public static final List<FWId> FWIDS = new ArrayList<>();
    private final String translationString;
    private final String fallbackString;

    public FWId(String translation, String fallback) {
        translationString = translation;
        fallbackString = fallback;
        if (!FWIDS.contains(this))
            FWIDS.add(this);
    }

    protected static FWId entity(String translation, String fallback) {
        return new FWId("entity." + FWID + "." + translation, fallback);
    }
    protected static FWId tab(String translation, String fallback) {
        return new FWId("itemGroup." + FWID + "." + translation, fallback);
    }
    protected static FWId itemDesc(String translation, String fallback) {
        return new FWId("item." + FWID + "." + translation, fallback);
    }
    protected static FWId block(String translation, String fallback) {
        return new FWId("block." + FWID + "." + translation, fallback);
    }
    protected static FWId menu(String translation, String fallback) {
        return new FWId("menu." + FWID + "." + translation, fallback);
    }
    protected static FWId almanacTooltip(String translation, String fallback) {
        return new FWId("almanac_tooltip." + FWID + "." + translation, fallback);
    }

    public String id() { return translationString; }
    public String fallbackString() { return fallbackString; }

//    public static String entity(String path) { return "entity." + FWID + "." + path; }
//    public static String tab(String path) { return "itemGroup." + FWID + "." + path; }
//    public static String item(String path) { return "item." + FWID + "." + path; }
//    public static String block(String path) { return "block." + FWID + "." + path; }
//    public static String menu(String path) { return "menu." + FWID + "." + path; }
//    public static String almanacTt(String path) { return "almanac_tooltip." + FWID + "." + path; }

    public static void langGen(LanguageProvider provider) {
        AlmanacTooltip.init();
        InteractionIds.init();
        InventoryIds.init();
        ItemDesc.init();
        TabIds.init();
        FWIDS.forEach(fwId -> provider.add(fwId.id(), fwId.fallbackString()));
    }
}
