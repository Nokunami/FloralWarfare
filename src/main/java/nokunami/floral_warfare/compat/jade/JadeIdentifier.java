package nokunami.floral_warfare.compat.jade;

import net.minecraft.resources.ResourceLocation;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class JadeIdentifier {

    public static final ResourceLocation FW_PLANT_MORAL = FW("plant_morale");
    public static final ResourceLocation FW_PLANT_FAMILY = FW("plant_family");
    public static final ResourceLocation FW_SUN_INFO = FW("sun_info");

    public static ResourceLocation FW(String path) {
        return new ResourceLocation(FWID, path);
    }

    private static ResourceLocation MC(String path) {
        return new ResourceLocation(path);
    }
}
