package nokunami.floral_warfare.client.model;

import net.minecraft.resources.ResourceLocation;

import java.util.List;

import static nokunami.floral_warfare.FloralWarfare.id;

public class TextureSwapUtil {

    public ResourceLocation plant(String loc, int value, boolean blink) {
        return textureValue("plants", loc, value, blink);
    }

    public ResourceLocation zombie(String loc, int value, boolean blink) {
        return textureValue("zombies", loc, value, blink);
    }

    public ResourceLocation textureValue(String type, String loc, int value, boolean blink) {
        String baseLoc = "textures/entity/" + type + "/" + loc;
        return id(baseLoc);
    }

    public static ResourceLocation textureValue(List<ResourceLocation> loc, int value, boolean blink) {
        int i = 0;
        return loc.get(i);
    }
}