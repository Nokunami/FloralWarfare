package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWFluidTags {
    public static final TagKey<Fluid> FLUID_PLANT_TELEPORT_BLOCKLIST = FWFluid("plant_fluid_teleport_blacklist");

    public static TagKey<Fluid> FWFluid(String path) {
        return baseFluidTag(FWID, path);
    }

    public static TagKey<Fluid> baseFluidTag(String id, String path) {
        return TagKey.create(Registries.FLUID, new ResourceLocation(id, path));
    }
}
