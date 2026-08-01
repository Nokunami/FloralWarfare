package nokunami.floral_warfare.compat;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class ModCheck {
    public static String jadensNetherExpID = "netherexp";
    public static String sporeFungalInfectionID = "spore";
    public static String sculkhordeID = "sculkhorde";
    public static String alexscavesID = "alexscaves";

    public static boolean jadensNetherExp = ModList.get().isLoaded(jadensNetherExpID);
    public static boolean sporeFungalInfection = ModList.get().isLoaded(sporeFungalInfectionID);
    public static boolean sculkhorde = ModList.get().isLoaded(sculkhordeID);
    public static boolean alexscaves = ModList.get().isLoaded(alexscavesID);

    public static ResourceLocation jadensNetherExpRL(String path) { return fwId(jadensNetherExpID, path); }
    public static ResourceLocation sporeRL(String path) { return fwId(sporeFungalInfectionID, path); }
    public static ResourceLocation sculkHordeRL(String path) { return fwId(sculkhordeID, path); }
    public static ResourceLocation alexsCavesRL(String path) { return fwId(alexscavesID, path); }
}
