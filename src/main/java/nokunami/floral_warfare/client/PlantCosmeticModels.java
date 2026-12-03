package nokunami.floral_warfare.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class PlantCosmeticModels implements IClientItemExtensions {
    private static boolean init;
//    public static

    public static void initializedModels() {
        init = true;
        EntityModelSet bake = Minecraft.getInstance().getEntityModels();
    }
}