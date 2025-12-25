package nokunami.floral_warfare.compat;

import net.minecraftforge.fml.ModList;

public class ModCheck {
    public static boolean JadensNetherExp = ModList.get().isLoaded("netherexp");
    public static boolean SporeFungalInfection = ModList.get().isLoaded("spore");
    public static boolean SculkHorde = ModList.get().isLoaded("sculkhorde");
}
